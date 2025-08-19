package com.bytedance.android.ad.rewarded.lynx;

import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleOwnerKt;
import com.GlobalProxyLancet;
import com.bytedance.android.ad.rewarded.api.ITemplateReadCallback;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.forest.model.RequestOperation;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ad.lynx.api.model.TemplateDataInfo;
import com.ss.android.excitingvideo.model.BaseAd;
import com.ss.android.excitingvideo.model.StyleInfo;
import com.ss.android.excitingvideo.utils.RewardLogUtils;
import java.util.concurrent.CancellationException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.BuildersKt__BuildersKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CompletableDeferred;
import kotlinx.coroutines.CompletableDeferredKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.GlobalScope;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.sync.Mutex;
import kotlinx.coroutines.sync.MutexKt;

/* loaded from: classes40.dex */
public final class ForestTemplateReadTask implements ITemplateReadTask {
    public final BaseAd LIZ;
    public final StyleInfo LIZIZ;
    public final boolean LIZJ;
    public final CompletableDeferred<TemplateDataInfo> LIZLLL;
    public final Mutex LJ;
    public RequestOperation LJFF;

    @Override // com.bytedance.android.ad.rewarded.lynx.ITemplateReadTask
    public final TemplateDataInfo LIZ() {
        return (TemplateDataInfo) BuildersKt__BuildersKt.runBlocking$default(null, new ForestTemplateReadTask$executeSync$1(this, null), 1, null);
    }

    @Override // com.bytedance.android.ad.rewarded.lynx.ITemplateReadTask
    public final void cancel() {
        Job.DefaultImpls.cancel$default((Job) this.LIZLLL, (CancellationException) null, 1, (Object) null);
        RequestOperation requestOperation = this.LJFF;
        if (requestOperation != null) {
            requestOperation.LIZ();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x00bd  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.ss.android.ad.lynx.api.model.TemplateDataInfo LIZJ() {
        /*
            r13 = this;
            java.lang.String r0 = "ForestLoader: loadTemplateSync called"
            com.ss.android.excitingvideo.utils.RewardLogUtils.debug(r0)
            com.ss.android.excitingvideo.model.StyleInfo r0 = r13.LIZIZ
            java.lang.String r0 = r0.getTemplateData()
            boolean r0 = com.ss.android.excitingvideo.utils.extensions.ExtensionsKt.isNotNullOrEmpty(r0)
            r2 = 4
            if (r0 == 0) goto L2d
            java.lang.String r0 = "ForestLoader: Using cached template data from styleInfo."
            com.ss.android.excitingvideo.utils.RewardLogUtils.debug(r0)
            com.ss.android.ad.lynx.api.model.TemplateDataInfo r3 = new com.ss.android.ad.lynx.api.model.TemplateDataInfo
            com.ss.android.excitingvideo.model.StyleInfo r0 = r13.LIZIZ
            java.lang.String r0 = r0.getTemplateData()
            byte[] r1 = com.bytedance.android.ad.rewarded.lynx.RealtimeTemplateParser.parse(r0)
            com.ss.android.excitingvideo.model.StyleInfo r0 = r13.LIZIZ
            java.lang.String r0 = r0.getTemplateUrl()
            r3.<init>(r1, r0, r2, r2)
            return r3
        L2d:
            com.ss.android.excitingvideo.model.StyleInfo r0 = r13.LIZIZ
            java.lang.String r8 = r0.getTemplateUrl()
            r5 = 1
            if (r8 == 0) goto Lbf
            int r0 = r8.length()
            if (r0 == 0) goto Lbf
            r0 = 0
        L3d:
            r4 = 2
            r6 = 0
            if (r0 == 0) goto L4c
            java.lang.String r0 = "ForestLoader: Template URL is null or empty, cannot generate request operation."
            com.ss.android.excitingvideo.utils.RewardLogUtils.debug(r0)
        L46:
            java.lang.String r0 = "ForestLoader: No valid template data or request operation found."
            com.ss.android.excitingvideo.utils.RewardLogUtils.debug(r0)
            return r6
        L4c:
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "ForestLoader: Generating request operation for URL: "
            r1.append(r0)
            r1.append(r8)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            com.ss.android.excitingvideo.utils.RewardLogUtils.debug(r0)
            com.bytedance.android.ad.sdk.spi.BDASdkServiceManager$Companion r1 = com.bytedance.android.ad.sdk.spi.BDASdkServiceManager.Companion
            java.lang.Class<com.bytedance.android.ad.sdk.api.forest.IAdForestDepend> r0 = com.bytedance.android.ad.sdk.api.forest.IAdForestDepend.class
            java.lang.Object r1 = r1.getService(r0, r6)
            com.bytedance.android.ad.sdk.api.forest.IAdForestDepend r1 = (com.bytedance.android.ad.sdk.api.forest.IAdForestDepend) r1
            if (r1 == 0) goto L46
            com.bytedance.android.ad.sdk.api.forest.AdForestRequestParams r7 = new com.bytedance.android.ad.sdk.api.forest.AdForestRequestParams
            com.bytedance.forest.model.Scene r9 = com.bytedance.forest.model.Scene.LYNX_TEMPLATE
            com.ss.android.ad.lynx.geckox.RewardAdGeckoUtils r0 = com.ss.android.ad.lynx.geckox.RewardAdGeckoUtils.INSTANCE
            java.lang.String r10 = r0.getChannel()
            java.lang.String r11 = r0.getBundleFromUrl(r8)
            boolean r0 = r13.LIZJ
            r12 = r0 ^ 1
            r7.<init>(r8, r9, r10, r11, r12)
            com.bytedance.forest.model.RequestOperation r1 = r1.LIZ(r7)
            if (r1 == 0) goto L46
            java.lang.String r0 = "ForestLoader: Generated request operation."
            com.ss.android.excitingvideo.utils.RewardLogUtils.debug(r0)
            r13.LJFF = r1
            com.bytedance.forest.model.Response r3 = r1.execute()
            if (r3 == 0) goto Lba
            com.bytedance.forest.model.ResourceFrom r0 = r3.getFrom()
            if (r0 == 0) goto Lbd
            int[] r1 = X.C1528370plY.LIZ
            int r0 = r0.ordinal()
            r1 = r1[r0]
            r0 = 3
            if (r1 == r5) goto Lbb
            if (r1 == r4) goto Lab
            if (r1 == r0) goto Lab
            if (r1 != r2) goto Lbd
            r2 = 1
        Lab:
            com.ss.android.ad.lynx.api.model.TemplateDataInfo r6 = new com.ss.android.ad.lynx.api.model.TemplateDataInfo
            byte[] r1 = r3.provideBytes()
            com.ss.android.excitingvideo.model.StyleInfo r0 = r13.LIZIZ
            java.lang.String r0 = r0.getTemplateUrl()
            r6.<init>(r1, r0, r2, r2)
        Lba:
            return r6
        Lbb:
            r2 = 3
            goto Lab
        Lbd:
            r2 = 0
            goto Lab
        Lbf:
            r0 = 1
            goto L3d
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.ad.rewarded.lynx.ForestTemplateReadTask.LIZJ():com.ss.android.ad.lynx.api.model.TemplateDataInfo");
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x001c  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x002e A[PHI: r3
      0x002e: PHI (r3v1 boolean) = (r3v0 boolean), (r3v4 boolean) binds: [B:16:0x002b, B:8:0x0010] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0012 A[PHI: r3 r5
      0x0012: PHI (r3v3 boolean) = (r3v1 boolean), (r3v4 boolean) binds: [B:19:0x002f, B:8:0x0010] A[DONT_GENERATE, DONT_INLINE]
      0x0012: PHI (r5v3 boolean) = (r5v1 boolean), (r5v0 boolean) binds: [B:19:0x002f, B:8:0x0010] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZLLL(com.ss.android.ad.lynx.api.model.TemplateDataInfo r7) throws org.json.JSONException {
        /*
            r6 = this;
            r5 = 1
            r4 = 0
            if (r7 == 0) goto L2a
            boolean r0 = r7.isSuccess()
            if (r0 != r5) goto L2a
            r3 = 1
        Lb:
            int r1 = r7.getSource()
            r0 = 3
            if (r1 != r0) goto L2e
        L12:
            int r0 = r7.getSource()
        L16:
            int r2 = com.ss.android.excitingvideo.monitor.ExcitingSdkMonitorUtils.mapTempDataSourceToEnterFrom(r0)
            if (r7 == 0) goto L20
            int r4 = r7.getSource()
        L20:
            int r1 = com.ss.android.excitingvideo.monitor.ExcitingSdkMonitorUtils.mapTempDataSourceToCacheSource(r4)
            com.ss.android.excitingvideo.model.BaseAd r0 = r6.LIZ
            com.ss.android.excitingvideo.monitor.ExcitingSdkMonitorUtils.monitorFetchTemplateData(r0, r3, r2, r1, r5)
            return
        L2a:
            r3 = 0
            if (r7 == 0) goto L2e
            goto Lb
        L2e:
            r5 = 0
            if (r7 != 0) goto L12
            r0 = 0
            goto L16
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.ad.rewarded.lynx.ForestTemplateReadTask.LIZLLL(com.ss.android.ad.lynx.api.model.TemplateDataInfo):void");
    }

    @DebugMetadata(c = "com.bytedance.android.ad.rewarded.lynx.ForestTemplateReadTask$executeAsync$1", f = "ForestTemplateReadTask.kt", i = {}, l = {60}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.bytedance.android.ad.rewarded.lynx.ForestTemplateReadTask$executeAsync$1, reason: invalid class name */
    /* loaded from: classes6.dex */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ ITemplateReadCallback $callback;
        public int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(ITemplateReadCallback iTemplateReadCallback, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$callback = iTemplateReadCallback;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ForestTemplateReadTask.this.new AnonymousClass1(this.$callback, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            try {
                if (i != 0) {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                } else {
                    ResultKt.throwOnFailure(obj);
                    CoroutineDispatcher coroutineDispatcherCom_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO();
                    ForestTemplateReadTask$executeAsync$1$loadedTemplateData$1 forestTemplateReadTask$executeAsync$1$loadedTemplateData$1 = new ForestTemplateReadTask$executeAsync$1$loadedTemplateData$1(ForestTemplateReadTask.this, null);
                    this.label = 1;
                    obj = BuildersKt.withContext(coroutineDispatcherCom_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO, forestTemplateReadTask$executeAsync$1$loadedTemplateData$1, this);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
                TemplateDataInfo templateDataInfo = (TemplateDataInfo) obj;
                ForestTemplateReadTask forestTemplateReadTask = ForestTemplateReadTask.this;
                ITemplateReadCallback iTemplateReadCallback = this.$callback;
                if (!forestTemplateReadTask.LIZLLL.isCancelled()) {
                    if (templateDataInfo != null && templateDataInfo.isSuccess()) {
                        iTemplateReadCallback.onSuccess(templateDataInfo);
                    } else {
                        iTemplateReadCallback.onFail();
                    }
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.ad.rewarded.ly.ForestTemplateReadTask$executeAsync$1", "invokeSuspend", "java/lang/Exception", ProfileManager.VERSION);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("ForestLoader: Error occurred during async template loading: ");
                sb.append(e.getMessage());
                RewardLogUtils.debug(StringBuilderCache.release(sb));
                ForestTemplateReadTask forestTemplateReadTask2 = ForestTemplateReadTask.this;
                ITemplateReadCallback iTemplateReadCallback2 = this.$callback;
                if (!forestTemplateReadTask2.LIZLLL.isCancelled()) {
                    iTemplateReadCallback2.onFail();
                }
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0106 A[Catch: all -> 0x0162, TRY_LEAVE, TryCatch #0 {all -> 0x0162, blocks: (B:28:0x0080, B:30:0x008d, B:32:0x00a6, B:37:0x00b0, B:39:0x00d0, B:38:0x00c7, B:42:0x0106, B:41:0x00da), top: B:59:0x0080, inners: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0121 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:60:0x008d A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LIZIZ(kotlin.coroutines.Continuation<? super com.ss.android.ad.lynx.api.model.TemplateDataInfo> r16) {
        /*
            Method dump skipped, instructions count: 359
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.ad.rewarded.lynx.ForestTemplateReadTask.LIZIZ(kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // com.bytedance.android.ad.rewarded.lynx.ITemplateReadTask
    public final void executeAsync(ITemplateReadCallback callback, LifecycleOwner lifecycleOwner) {
        CoroutineScope lifecycleScope;
        Intrinsics.checkNotNullParameter(callback, "callback");
        RewardLogUtils.debug("ForestLoader: executeAsync called with callback");
        if (lifecycleOwner == null || (lifecycleScope = LifecycleOwnerKt.getLifecycleScope(lifecycleOwner)) == null) {
            lifecycleScope = GlobalScope.INSTANCE;
        }
        BuildersKt__Builders_commonKt.launch$default(lifecycleScope, null, null, new AnonymousClass1(callback, null), 3, null);
    }

    public ForestTemplateReadTask(BaseAd baseAd, StyleInfo styleInfo, boolean z) {
        Intrinsics.checkNotNullParameter(baseAd, "baseAd");
        Intrinsics.checkNotNullParameter(styleInfo, "styleInfo");
        this.LIZ = baseAd;
        this.LIZIZ = styleInfo;
        this.LIZJ = z;
        this.LIZLLL = CompletableDeferredKt.CompletableDeferred$default(null, 1, null);
        this.LJ = MutexKt.Mutex$default(false, 1, null);
    }
}
