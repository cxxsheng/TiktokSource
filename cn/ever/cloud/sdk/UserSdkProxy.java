package cn.ever.cloud.sdk;

import cn.ever.cloud.android.component.DaggerSdkComponent;
import cn.ever.cloud.android.component.SdkComponent;
import cn.ever.cloud.android.config.EventDepend;
import cn.ever.cloud.android.config.NetworkConfig;
import cn.ever.cloud.android.config.NetworkDomain;
import cn.ever.cloud.android.coroutine.SdkScope;
import cn.ever.cloud.android.coroutine.SdkScopeKt;
import cn.ever.cloud.android.monitor.SdkMonitor;
import cn.ever.cloud.android.persistence.SdkDatabase;
import cn.ever.cloud.android.runtime.DigestHasher;
import cn.ever.cloud.android.runtime.RuntimeExtManager;
import cn.ever.cloud.android.runtime.SandboxManager;
import cn.ever.cloud.android.services.CheckStateService;
import cn.ever.cloud.android.services.download.DownloadService;
import cn.ever.cloud.android.services.task.TaskService;
import cn.ever.cloud.android.services.task.entity.Context;
import cn.ever.cloud.android.services.task.entity.Resource;
import cn.ever.cloud.android.services.upload.UploadService;
import cn.ever.cloud.network.api.ApiBundle;
import cn.ever.cloud.network.auth.SessionTokenProvider;
import cn.ever.cloud.network.auth.UserId;
import cn.ever.cloud.network.auth.UserInconsistentEvent;
import cn.ever.cloud.sdk.api.AlbumApi;
import cn.ever.cloud.sdk.api.AssetApi;
import cn.ever.cloud.sdk.api.DownloadApi;
import cn.ever.cloud.sdk.api.SyncApi;
import cn.ever.cloud.sdk.api.UploadApi;
import cn.ever.cloud.sdk.api.UserApi;
import cn.ever.cloud.sdk.depend.EventDelegate;
import cn.ever.cloud.sdk.depend.LoggerDelegate;
import cn.ever.cloud.sdk.mapper.MapperKt;
import cn.ever.cloud.utils.CtxUtil;
import cn.ever.cloud.utils.LogHelper;
import cn.ever.cloud.utils.base.AppInfo;
import cn.ever.cloud.utils.error.EpError;
import cn.ever.cloud.utils.error.ErrorCode;
import cn.ever.cloud.utils.monitor.MonitorKit;
import com.bytedance.frameworks.baselib.network.http.retrofit.converter.gson.GsonConverterFactory;
import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.retrofit2.CallAdapter;
import com.bytedance.retrofit2.Retrofit;
import com.bytedance.retrofit2.SsResponse;
import com.bytedance.retrofit2.client.Client;
import com.bytedance.retrofit2.client.Header;
import com.bytedance.retrofit2.client.Request;
import com.bytedance.retrofit2.intercept.Interceptor;
import com.bytedance.ttnet.utils.RetrofitUtils;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CancellationException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.JobKt;
import kotlinx.coroutines.SupervisorKt;
import kotlinx.coroutines.channels.BufferOverflow;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableSharedFlow;
import kotlinx.coroutines.flow.SharedFlow;
import kotlinx.coroutines.flow.SharedFlowKt;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public final class UserSdkProxy implements UserApiDelegate {
    public static final Companion Companion = new Companion();
    public final AlbumApi albumApi;
    public final AssetApi assetApi;
    public CommonConfig commonConfig;
    public DependConfig dependConfig;
    public final DownloadApi downloadApi;
    public final SdkScope independentScope;
    public SdkComponent sdkComponent;
    public StrategyConfig strategyConfig;
    public final SyncApi syncApi;
    public final UploadApi uploadApi;
    public final UserApi userApi;
    public final SharedFlow<UserInconsistentEvent> userInconsistentEvent;
    public final MutableSharedFlow<UserInconsistentEvent> userInconsistentFlow;
    public Job userInconsistentJob;

    public static final class Companion {
    }

    public final AlbumApi getAlbumApi$sdk_douyin_release() {
        return this.albumApi;
    }

    public final AssetApi getAssetApi$sdk_douyin_release() {
        return this.assetApi;
    }

    public final DownloadApi getDownloadApi$sdk_douyin_release() {
        return this.downloadApi;
    }

    public final SyncApi getSyncApi$sdk_douyin_release() {
        return this.syncApi;
    }

    public final UploadApi getUploadApi$sdk_douyin_release() {
        return this.uploadApi;
    }

    public final UserApi getUserApi$sdk_douyin_release() {
        return this.userApi;
    }

    @Override // cn.ever.cloud.sdk.UserApiDelegate
    public Flow<UserInconsistentEvent> userInconsistent() {
        return this.userInconsistentEvent;
    }

    private final void clearDb() {
        SdkDatabase.Companion.clear(this.sdkComponent.database());
    }

    public final void teardown() {
        Job job = this.userInconsistentJob;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        this.sdkComponent.sdkScope().tearDown();
        MonitorKit.INSTANCE.clearMonitorDelegate();
    }

    private final synchronized void updateApi() {
        this.assetApi.setComponent$sdk_douyin_release(this.sdkComponent);
        this.uploadApi.setComponent$sdk_douyin_release(this.sdkComponent);
        this.syncApi.setComponent$sdk_douyin_release(this.sdkComponent);
        this.albumApi.setComponent$sdk_douyin_release(this.sdkComponent);
        this.downloadApi.setComponent$sdk_douyin_release(this.sdkComponent);
        this.userApi.setComponent$sdk_douyin_release(this.sdkComponent);
    }

    private final synchronized void setup() {
        int iIntValue;
        Integer uploadConcurrent = this.strategyConfig.getUploadConcurrent();
        int iIntValue2 = 3;
        if (uploadConcurrent != null) {
            iIntValue = uploadConcurrent.intValue();
        } else {
            iIntValue = 3;
        }
        Integer downloadConcurrent = this.strategyConfig.getDownloadConcurrent();
        if (downloadConcurrent != null) {
            iIntValue2 = downloadConcurrent.intValue();
        }
        this.sdkComponent.taskService().startCommandLoop(new Context(Resource.Companion.io(iIntValue, iIntValue2)));
        SdkScope sdkScope = this.sdkComponent.sdkScope();
        AnonymousClass1 anonymousClass1 = new AnonymousClass1(null);
        CoroutineContext coroutineContext = sdkScope.coroutineContext;
        sdkScope.launch(coroutineContext.plus(SupervisorKt.SupervisorJob(JobKt.getJob(coroutineContext))), anonymousClass1);
        SdkScope sdkScope2 = this.sdkComponent.sdkScope();
        AnonymousClass2 anonymousClass2 = new AnonymousClass2(null);
        CoroutineContext coroutineContext2 = sdkScope2.coroutineContext;
        sdkScope2.launch(coroutineContext2.plus(SupervisorKt.SupervisorJob(JobKt.getJob(coroutineContext2))), anonymousClass2);
        SdkScope sdkScope3 = this.independentScope;
        AnonymousClass3 anonymousClass3 = new AnonymousClass3(null);
        CoroutineContext coroutineContext3 = sdkScope3.coroutineContext;
        this.userInconsistentJob = sdkScope3.launch(coroutineContext3.plus(SupervisorKt.SupervisorJob(JobKt.getJob(coroutineContext3))), anonymousClass3);
    }

    private final synchronized SdkComponent buildSdkComponent() {
        NetworkConfig networkConfig;
        int iIntValue;
        SdkComponent.Builder builder;
        AppInfo.INSTANCE.setup(this.commonConfig.getEpUid(), String.valueOf(this.commonConfig.getDeviceId()), "5.0.0", String.valueOf(this.commonConfig.getISF().getSourceFrom().getIntVal()));
        final LoggerDelegate loggerDelegate = this.dependConfig.getLoggerDelegate();
        if (loggerDelegate != null) {
            LogHelper.INSTANCE.setLogger(new LogHelper.ILogger() { // from class: cn.ever.cloud.sdk.UserSdkProxy$buildSdkComponent$1$1
                @Override // cn.ever.cloud.utils.LogHelper.ILogger
                public void print(int i, String tag, String msg) {
                    Intrinsics.checkNotNullParameter(tag, "tag");
                    Intrinsics.checkNotNullParameter(msg, "msg");
                    loggerDelegate.print(i, tag, msg);
                }
            });
        }
        LogHelper logHelper = LogHelper.INSTANCE;
        logHelper.setLogLevel(this.commonConfig.getLogLevel());
        logHelper.i("EverCloudSdk", "init EverCloudSdk");
        EcNetworkConfig networkConfig2 = this.commonConfig.getNetworkConfig();
        if (networkConfig2 != null && (networkConfig = MapperKt.toNetworkConfig(networkConfig2)) != null) {
            EventDepend eventDepend = new EventDepend() { // from class: cn.ever.cloud.sdk.UserSdkProxy$buildSdkComponent$eventDepend$1
                @Override // cn.ever.cloud.android.config.EventDepend
                public void onAppLopEventV3(String eventName, JSONObject jsonObject) {
                    Intrinsics.checkNotNullParameter(eventName, "eventName");
                    Intrinsics.checkNotNullParameter(jsonObject, "jsonObject");
                    EventDelegate eventDelegate = this.this$0.dependConfig.getEventDelegate();
                    if (eventDelegate != null) {
                        eventDelegate.onAppLogEventV3(eventName, jsonObject);
                    }
                }
            };
            CtxUtil ctxUtil = CtxUtil.INSTANCE;
            android.content.Context contextAppContext = ctxUtil.appContext();
            Intrinsics.checkNotNull(contextAppContext);
            SdkMonitor sdkMonitor = new SdkMonitor(contextAppContext, eventDepend);
            MonitorKit monitorKit = MonitorKit.INSTANCE;
            monitorKit.clearMonitorDelegate();
            monitorKit.addMonitorDelegate(sdkMonitor);
            RuntimeExtManager runtimeExtManager = new RuntimeExtManager(new UserSdkProxy$buildSdkComponent$extDepend$1(this));
            NetworkDomain networkDomainDomain = networkConfig.domain();
            if (networkDomainDomain != null) {
                ApiBundle apiBundle = new ApiBundle(networkDomainDomain.getHost(), networkDomainDomain.isHttps(), String.valueOf(this.commonConfig.getISF().getSourceFrom().getIntVal()));
                Retrofit retrofit = RetrofitUtils.createRetrofit(apiBundle.getBaseUrl(), (List<Interceptor>) CollectionsKt__CollectionsJVMKt.listOf(new Interceptor() { // from class: cn.ever.cloud.sdk.UserSdkProxy$buildSdkComponent$interceptor$1
                    @Override // com.bytedance.retrofit2.intercept.Interceptor
                    public final SsResponse<Object> intercept(Interceptor.Chain chain) {
                        Request request;
                        if (chain != null && (request = chain.request()) != null) {
                            List<Header> originalHeaders = request.getHeaders();
                            Set<Map.Entry<String, String>> setEntrySet = this.this$0.sdkComponent.tokenProvider().getTokenMap().entrySet();
                            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(setEntrySet, 10));
                            Iterator<T> it = setEntrySet.iterator();
                            while (it.hasNext()) {
                                Map.Entry entry = (Map.Entry) it.next();
                                arrayList.add(new Header((String) entry.getKey(), (String) entry.getValue()));
                            }
                            Request.Builder builderNewBuilder = chain.request().newBuilder();
                            Intrinsics.checkNotNullExpressionValue(originalHeaders, "originalHeaders");
                            builderNewBuilder.headers(CollectionsKt___CollectionsKt.plus((Collection) originalHeaders, (Iterable) arrayList));
                            return chain.proceed(builderNewBuilder.build());
                        }
                        throw new IllegalArgumentException("chain cannot be null");
                    }
                }), GsonConverterFactory.create(), (CallAdapter.Factory) null, (Client.Provider) null);
                Integer commonThreadPoolNThread = this.commonConfig.getCommonThreadPoolNThread();
                if (commonThreadPoolNThread != null) {
                    iIntValue = commonThreadPoolNThread.intValue();
                } else {
                    iIntValue = 20;
                }
                SdkScope sdkScope = new SdkScope(iIntValue, null, SdkScopeKt.getSdkCoroutineExceptionHandler());
                SessionTokenProvider sessionTokenProvider = new SessionTokenProvider(new UserId(this.commonConfig.getBizUid(), this.commonConfig.getBizSecUid(), this.commonConfig.getEpUid()), new UserSdkProxy$buildSdkComponent$tokenProvider$1(this), sdkScope.newScope(), this.commonConfig.getToken());
                android.content.Context contextAppContext2 = ctxUtil.appContext();
                Intrinsics.checkNotNull(contextAppContext2);
                DigestHasher digestHasher = new DigestHasher(contextAppContext2);
                builder = DaggerSdkComponent.builder();
                Intrinsics.checkNotNullExpressionValue(retrofit, "retrofit");
                builder.retrofit(retrofit);
                builder.digestHasher(digestHasher);
                android.content.Context contextAppContext3 = ctxUtil.appContext();
                Intrinsics.checkNotNull(contextAppContext3);
                builder.sandboxManager(new SandboxManager(contextAppContext3, this.commonConfig.getCacheFolderPath(), digestHasher));
                builder.sdkScope(sdkScope);
                builder.tokenProvider(sessionTokenProvider);
                builder.apiBundle(apiBundle);
                builder.runtimeExtManager(runtimeExtManager);
            } else {
                throw new NullPointerException("domain is required");
            }
        } else {
            throw new NullPointerException("network config is required");
        }
        return builder.build();
    }

    @DebugMetadata(c = "cn.ever.cloud.sdk.UserSdkProxy$setup$2", f = "UserSdkProxy.kt", i = {}, l = {241, 242}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: cn.ever.cloud.sdk.UserSdkProxy$setup$2, reason: invalid class name */
    /* loaded from: classes5.dex */
    public static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public int label;

        public AnonymousClass2(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> completion) {
            Intrinsics.checkNotNullParameter(completion, "completion");
            return UserSdkProxy.this.new AnonymousClass2(completion);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i != 0) {
                if (i != 1) {
                    if (i == 2) {
                        ResultKt.throwOnFailure(obj);
                        return Unit.INSTANCE;
                    }
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            } else {
                ResultKt.throwOnFailure(obj);
                this.label = 1;
                if (DelayKt.delay(ImSdkSlowDbOpCostLimitSettings.DEFAULT, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            CheckStateService checkStateService = UserSdkProxy.this.sdkComponent.checkStateService();
            this.label = 2;
            if (checkStateService.checkTranscodeState(this) == coroutine_suspended) {
                return coroutine_suspended;
            }
            return Unit.INSTANCE;
        }
    }

    @DebugMetadata(c = "cn.ever.cloud.sdk.UserSdkProxy$setup$3", f = "UserSdkProxy.kt", i = {}, l = {333}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: cn.ever.cloud.sdk.UserSdkProxy$setup$3, reason: invalid class name */
    /* loaded from: classes5.dex */
    public static final class AnonymousClass3 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public int label;

        public AnonymousClass3(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> completion) {
            Intrinsics.checkNotNullParameter(completion, "completion");
            return UserSdkProxy.this.new AnonymousClass3(completion);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i != 0) {
                if (i == 1) {
                    ResultKt.throwOnFailure(obj);
                } else {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            } else {
                ResultKt.throwOnFailure(obj);
                Flow<UserInconsistentEvent> flowUserInconsistent = UserSdkProxy.this.sdkComponent.userApi().userInconsistent();
                FlowCollector<UserInconsistentEvent> flowCollector = new FlowCollector<UserInconsistentEvent>() { // from class: cn.ever.cloud.sdk.UserSdkProxy$setup$3$invokeSuspend$$inlined$collect$1
                    @Override // kotlinx.coroutines.flow.FlowCollector
                    public Object emit(UserInconsistentEvent userInconsistentEvent, Continuation continuation) {
                        UserInconsistentEvent userInconsistentEvent2 = userInconsistentEvent;
                        LogHelper logHelper = LogHelper.INSTANCE;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("userInconsistent ---> ");
                        sb.append(userInconsistentEvent2);
                        logHelper.i("UserSdkProxy", StringBuilderCache.release(sb));
                        EpError error = userInconsistentEvent2.getError();
                        if (error != null && error.getCode() == ErrorCode.CLIENT_AUTH_EP_UID_MISMATCH.getCode()) {
                            UserSdkProxy.this.clearOldDbAndUpdateSdkConfig(userInconsistentEvent2.getNewUser());
                        }
                        Object objEmit = UserSdkProxy.this.userInconsistentFlow.emit(userInconsistentEvent2, continuation);
                        if (objEmit == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                            return objEmit;
                        }
                        return Unit.INSTANCE;
                    }
                };
                this.label = 1;
                if (flowUserInconsistent.collect(flowCollector, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return Unit.INSTANCE;
        }
    }

    @DebugMetadata(c = "cn.ever.cloud.sdk.UserSdkProxy$setup$1", f = "UserSdkProxy.kt", i = {}, l = {237, 238}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: cn.ever.cloud.sdk.UserSdkProxy$setup$1, reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public int label;

        public AnonymousClass1(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> completion) {
            Intrinsics.checkNotNullParameter(completion, "completion");
            return UserSdkProxy.this.new AnonymousClass1(completion);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i != 0) {
                if (i != 1) {
                    if (i == 2) {
                        ResultKt.throwOnFailure(obj);
                        return Unit.INSTANCE;
                    }
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            } else {
                ResultKt.throwOnFailure(obj);
                TaskService taskService = UserSdkProxy.this.sdkComponent.taskService();
                UploadService uploadService = UserSdkProxy.this.sdkComponent.uploadService();
                this.label = 1;
                if (taskService.register(uploadService, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            TaskService taskService2 = UserSdkProxy.this.sdkComponent.taskService();
            DownloadService downloadService = UserSdkProxy.this.sdkComponent.downloadService();
            this.label = 2;
            if (taskService2.register(downloadService, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
            return Unit.INSTANCE;
        }
    }

    public final void clearOldDbAndUpdateSdkConfig(UserId userId) {
        LogHelper logHelper = LogHelper.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("rebuild sdk, ");
        sb.append(userId);
        logHelper.i("UserSdkProxy", StringBuilderCache.release(sb));
        clearDb();
        teardown();
        CommonConfig commonConfig = this.commonConfig;
        updateConfig(commonConfig.copy(commonConfig.context, userId.getThirdPartyUid(), userId.getThirdPartySecUid(), userId.getEpUid(), commonConfig.token, commonConfig.ISF, commonConfig.deviceId, commonConfig.installId, commonConfig.logLevel, commonConfig.dataFolderPath, commonConfig.cacheFolderPath, commonConfig.networkConfig, commonConfig.commonThreadPoolNThread), this.strategyConfig, this.dependConfig);
    }

    private final void updateConfig(CommonConfig commonConfig, StrategyConfig strategyConfig, DependConfig dependConfig) {
        this.commonConfig = commonConfig;
        this.strategyConfig = strategyConfig;
        this.dependConfig = dependConfig;
        this.sdkComponent = buildSdkComponent();
        updateApi();
        setup();
    }

    public UserSdkProxy(CommonConfig commonConfig, StrategyConfig strategyConfig, DependConfig dependConfig) {
        Intrinsics.checkNotNullParameter(commonConfig, "commonConfig");
        Intrinsics.checkNotNullParameter(strategyConfig, "strategyConfig");
        Intrinsics.checkNotNullParameter(dependConfig, "dependConfig");
        this.commonConfig = commonConfig;
        this.strategyConfig = strategyConfig;
        this.dependConfig = dependConfig;
        this.independentScope = new SdkScope(1, null, SdkScopeKt.getSdkCoroutineExceptionHandler());
        MutableSharedFlow<UserInconsistentEvent> MutableSharedFlow = SharedFlowKt.MutableSharedFlow(0, 1, BufferOverflow.DROP_OLDEST);
        this.userInconsistentFlow = MutableSharedFlow;
        this.userInconsistentEvent = FlowKt.asSharedFlow(MutableSharedFlow);
        CtxUtil.INSTANCE.setAppContext(this.commonConfig.getContext());
        SdkComponent sdkComponentBuildSdkComponent = buildSdkComponent();
        this.sdkComponent = sdkComponentBuildSdkComponent;
        this.assetApi = new AssetApi(sdkComponentBuildSdkComponent);
        this.uploadApi = new UploadApi(this.sdkComponent);
        this.syncApi = new SyncApi(this.sdkComponent);
        this.albumApi = new AlbumApi(this.sdkComponent);
        this.downloadApi = new DownloadApi(this.sdkComponent);
        this.userApi = new UserApi(this.sdkComponent, this);
        setup();
        LogHelper logHelper = LogHelper.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("init UserSdkProxy: epUid = ");
        sb.append(this.commonConfig.getEpUid());
        sb.append(", bizUid = ");
        sb.append(this.commonConfig.getBizUid());
        sb.append(", bizSec = ");
        sb.append(this.commonConfig.getBizSecUid());
        logHelper.i("UserSdkProxy", StringBuilderCache.release(sb));
    }
}
