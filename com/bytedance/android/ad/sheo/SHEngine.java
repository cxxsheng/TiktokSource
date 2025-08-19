package com.bytedance.android.ad.sheo;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.ad.sdk.utils.ExtensionsKt;
import com.bytedance.android.ad.sheo.SHEngine;
import com.bytedance.android.ad.sheo.api.ISHEngine;
import com.bytedance.android.ad.sheo.behavior.SHBehavior;
import com.bytedance.android.ad.sheo.dev.qrscan.SheoQRScanHelper;
import com.bytedance.android.ad.sheo.model.ExtraParams;
import com.bytedance.android.ad.sheo.p003native.SheoNative;
import com.bytedance.android.ad.sheo.resource.ResourceLoadCallback;
import com.bytedance.android.ad.sheo.resource.ResourceResult;
import com.bytedance.android.ad.sheo.resource.SHDefaultResourceLoader;
import com.bytedance.android.ad.sheo.utils.CoroutineExtendKt;
import com.bytedance.android.ad.sheo.utils.CoroutineJobManager;
import com.bytedance.android.ad.sheo.utils.SHUtils;
import com.bytedance.android.ad.sheo.utils.VersionUtil;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.forest.utils.LoaderUtils;
import com.bytedance.forest.utils.ThreadUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS329S0000000_31;
import kotlin.jvm.internal.AFLambdaS337S0000000_39;
import kotlin.jvm.internal.ALambdaS896S0100000_12;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CancellableContinuationImpl;
import kotlinx.coroutines.CoroutineScope;
import org.json.JSONObject;

/* loaded from: classes40.dex */
public final class SHEngine extends CoroutineJobManager implements ISHEngine {
    public JSONObject componentDataJson;
    public final Context context;
    public CustomViewProvider customViewProvider;
    public SHCreateDSLViewCallback dslViewCallback;
    public ExtraParams extraConfig;
    public float height;
    public int heightMode;
    public volatile boolean isDestroyed;
    public volatile boolean isLoadingTemplateInIO;
    public JSBHandler jsbHandler;
    public SheoLifecycle lifecycleListener;
    public boolean loadGeckoInIOThread;
    public boolean nativeInited;
    public SHRootLayout rootLayout;
    public SheoNative sheoNative;
    public boolean shouldRelease;
    public float width;
    public int widthMode;
    public String globalProps = "";
    public boolean enableIOThread = true;
    public Map<String, ? extends Object> commonMonitorParams = new LinkedHashMap();
    public String componentDataStr = "";
    public Map<Integer, Class<? extends SHBehavior<? extends View>>> behaviorConstructors = new LinkedHashMap();
    public SHMonitor monitor = new SHMonitor();
    public final List<EventDelegate> mEventInterceptors = new ArrayList();
    public final Lazy isDebug$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS337S0000000_39.get$arr$(6));
    public final Lazy isLocalTest$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS329S0000000_31.get$arr$(12));

    @DebugMetadata(c = "com.bytedance.android.ad.sheo.SHEngine", f = "SHEngine.kt", i = {0}, l = {259}, m = "renderTemplate", n = {"this"}, s = {"L$0"})
    /* renamed from: com.bytedance.android.ad.sheo.SHEngine$renderTemplate$1, reason: invalid class name and case insensitive filesystem */
    public static final class C2427671 extends ContinuationImpl {
        public Object L$0;
        public int label;
        public /* synthetic */ Object result;

        public C2427671(Continuation<? super C2427671> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return SHEngine.this.renderTemplate(null, this);
        }
    }

    public static final class Builder {
        public final SHEngineBuilder builder;
        public final Context context;

        public final Context getContext() {
            return this.context;
        }

        public final SHEngine build() {
            SHEngine sHEngine = new SHEngine(this.context);
            sHEngine.globalProps = this.builder.getGlobalProps();
            sHEngine.enableIOThread = this.builder.getEnableIOParseTemplate();
            sHEngine.loadGeckoInIOThread = this.builder.getLoadGeckoInIOThread();
            sHEngine.lifecycleListener = this.builder.getLifecycleListener();
            sHEngine.jsbHandler = this.builder.getJsbHandler();
            sHEngine.commonMonitorParams = this.builder.getCommonMonitorParams();
            sHEngine.componentDataStr = this.builder.getComponentData();
            sHEngine.width = this.builder.getWidth();
            sHEngine.height = this.builder.getHeight();
            sHEngine.setWidthMode$sheo_core_release(this.builder.getWidthMode());
            sHEngine.setHeightMode$sheo_core_release(this.builder.getHeightMode());
            sHEngine.behaviorConstructors = this.builder.getBehaviorConstructors();
            sHEngine.setExtraConfig$sheo_core_release(this.builder.getExtraConfig());
            sHEngine.setCustomViewProvider$sheo_core_release(this.builder.getCustomViewProvider());
            sHEngine.init();
            return sHEngine;
        }

        public Builder(Context context, SHEngineBuilder builder) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(builder, "builder");
            this.context = context;
            this.builder = builder;
        }
    }

    public final Map<Integer, Class<? extends SHBehavior<? extends View>>> getBehaviors$sheo_core_release() {
        return this.behaviorConstructors;
    }

    public final JSONObject getComponentData$sheo_core_release() {
        return this.componentDataJson;
    }

    public final CustomViewProvider getCustomViewProvider$sheo_core_release() {
        return this.customViewProvider;
    }

    public final ExtraParams getExtraConfig$sheo_core_release() {
        return this.extraConfig;
    }

    public final int getHeightMode$sheo_core_release() {
        return this.heightMode;
    }

    public final SHRootLayout getRootLayout$sheo_core_release() {
        return this.rootLayout;
    }

    public final int getWidthMode$sheo_core_release() {
        return this.widthMode;
    }

    @Override // com.bytedance.android.ad.sheo.api.ISHEngine
    public boolean isDestroyed() {
        return this.isDestroyed;
    }

    private final ResourceLoadCallback getResourceLoadCallback() {
        return new ResourceLoadCallback() { // from class: com.bytedance.android.ad.sheo.SHEngine.getResourceLoadCallback.1
            @Override // com.bytedance.android.ad.sheo.resource.ResourceLoadCallback
            public void onFailGetFromGeckoThenTryCdn() {
            }

            @Override // com.bytedance.android.ad.sheo.resource.ResourceLoadCallback
            public void onFailGetResultFromCdn(String str) {
            }

            @Override // com.bytedance.android.ad.sheo.resource.ResourceLoadCallback
            public void onFailGetResultFromGecko(String str) {
            }

            @Override // com.bytedance.android.ad.sheo.resource.ResourceLoadCallback
            public void onStartGetResultFromCdn() {
            }

            @Override // com.bytedance.android.ad.sheo.resource.ResourceLoadCallback
            public void onStartGetResultFromGecko() {
            }

            @Override // com.bytedance.android.ad.sheo.resource.ResourceLoadCallback
            public void onSuccessGetResultFromCdn() {
                SHLogger.INSTANCE.alogI("onSuccessGetResultFromCdn");
                SHEngine.this.monitor.setLoadFromCdn();
            }

            @Override // com.bytedance.android.ad.sheo.resource.ResourceLoadCallback
            public void onSuccessGetResultFromGecko() {
                SHLogger.INSTANCE.alogI("onSuccessGetResultFromGecko");
                SHEngine.this.monitor.setLoadFromGecko();
            }

            @Override // com.bytedance.android.ad.sheo.resource.ResourceLoadCallback
            public void onResult(ResourceResult result) {
                Intrinsics.checkNotNullParameter(result, "result");
                SHEngine.this.parseResource(result);
            }
        };
    }

    private final boolean isDebug() {
        return ((Boolean) this.isDebug$delegate.getValue()).booleanValue();
    }

    private final boolean isLocalTest() {
        return ((Boolean) this.isLocalTest$delegate.getValue()).booleanValue();
    }

    public final JSBHandler getJSBHandler$sheo_core_release() {
        SheoNative sheoNative = this.sheoNative;
        if (sheoNative == null) {
            Intrinsics.throwUninitializedPropertyAccessException("sheoNative");
            sheoNative = null;
        }
        return sheoNative.getJSBHandler();
    }

    public final void init() {
        SheoNative sheoNative = new SheoNative(this.context, this.monitor, this);
        this.sheoNative = sheoNative;
        sheoNative.setJSBHandler(this.jsbHandler);
        this.monitor.setCommonMap(this.commonMonitorParams);
        this.componentDataJson = new JSONObject(this.componentDataStr);
    }

    @Override // com.bytedance.android.ad.sheo.api.ISHEngine
    public void release() {
        if (this.isLoadingTemplateInIO) {
            this.shouldRelease = true;
            return;
        }
        SHLogger.INSTANCE.alogD("SHEngine release");
        SheoNative sheoNative = this.sheoNative;
        if (sheoNative == null) {
            Intrinsics.throwUninitializedPropertyAccessException("sheoNative");
            sheoNative = null;
        }
        sheoNative.release();
        SHRootLayout sHRootLayout = this.rootLayout;
        if (sHRootLayout != null) {
            sHRootLayout.release();
        }
        cancelAllJob();
        this.rootLayout = null;
        this.isDestroyed = true;
        this.nativeInited = false;
    }

    private final View createComponentTree() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        this.monitor.createComponentTreeStart();
        SheoNative sheoNative = this.sheoNative;
        if (sheoNative == null) {
            Intrinsics.throwUninitializedPropertyAccessException("sheoNative");
            sheoNative = null;
        }
        SheoNative sheoNative2 = this.sheoNative;
        if (sheoNative2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("sheoNative");
            sheoNative2 = null;
        }
        SHComponent<View> sHComponentCreateComponentTree = sheoNative.createComponentTree(sheoNative2.getId());
        if (sHComponentCreateComponentTree == null) {
            return null;
        }
        this.rootLayout = new SHRootLayout(this.context, sHComponentCreateComponentTree, this);
        View view = sHComponentCreateComponentTree.getView();
        SHRootLayout sHRootLayout = this.rootLayout;
        if (sHRootLayout != null) {
            sHRootLayout.addView(view, new FrameLayout.LayoutParams(-2, -2));
        }
        SheoLifecycle sheoLifecycle = this.lifecycleListener;
        if (sheoLifecycle != null) {
            sheoLifecycle.onRenderFirstScreen();
        }
        this.monitor.firstScreenFinish();
        SHLogger sHLogger = SHLogger.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("创建、渲染组件耗时：");
        sb.append(System.currentTimeMillis() - jCurrentTimeMillis);
        sHLogger.alogD(StringBuilderCache.release(sb));
        return this.rootLayout;
    }

    public final void setCustomViewProvider$sheo_core_release(CustomViewProvider customViewProvider) {
        this.customViewProvider = customViewProvider;
    }

    public final void setExtraConfig$sheo_core_release(ExtraParams extraParams) {
        this.extraConfig = extraParams;
    }

    public final void setHeightMode$sheo_core_release(int i) {
        this.heightMode = i;
    }

    public final void setWidthMode$sheo_core_release(int i) {
        this.widthMode = i;
    }

    public static final void parseResource$lambda$5(SHEngine this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        SHCreateDSLViewCallback sHCreateDSLViewCallback = this$0.dslViewCallback;
        if (sHCreateDSLViewCallback != null) {
            sHCreateDSLViewCallback.onFailed("sheo resource stream is NULL");
        }
    }

    public final void addEventDelegate$sheo_core_release(EventDelegate delegate) {
        Intrinsics.checkNotNullParameter(delegate, "delegate");
        this.mEventInterceptors.add(delegate);
    }

    public final Class<? extends SHBehavior<? extends View>> getBehaviorConstructor$sheo_core_release(int i) {
        return this.behaviorConstructors.get(Integer.valueOf(i));
    }

    @DebugMetadata(c = "com.bytedance.android.ad.sheo.SHEngine$createDSLViewWithTemplateData$1", f = "SHEngine.kt", i = {}, l = {130}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.bytedance.android.ad.sheo.SHEngine$createDSLViewWithTemplateData$1, reason: invalid class name */
    /* loaded from: classes5.dex */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ String $template;
        public int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(String str, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$template = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return SHEngine.this.new AnonymousClass1(this.$template, continuation);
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
                SHEngine sHEngine = SHEngine.this;
                String str = this.$template;
                this.label = 1;
                if (sHEngine.innerCreateDSLView(str, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return Unit.INSTANCE;
        }
    }

    private final void innerLoadTemplateResource(String str) {
        if (isLocalTest()) {
            LoaderUtils loaderUtils = LoaderUtils.INSTANCE;
            SheoQRScanHelper sheoQRScanHelper = SheoQRScanHelper.INSTANCE;
            if (loaderUtils.isNotNullOrEmpty(sheoQRScanHelper.getScanTemplateUrl())) {
                sheoQRScanHelper.loadScanTemplateUrl(new ALambdaS896S0100000_12(this, 9));
                return;
            }
        }
        new SHDefaultResourceLoader().loadResource(str, getResourceLoadCallback());
    }

    public static final void renderTemplate$lambda$3(SHEngine this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        if (this$0.isDestroyed) {
            return;
        }
        SheoNative sheoNative = this$0.sheoNative;
        SheoNative sheoNative2 = null;
        if (sheoNative == null) {
            Intrinsics.throwUninitializedPropertyAccessException("sheoNative");
            sheoNative = null;
        }
        SheoNative sheoNative3 = this$0.sheoNative;
        if (sheoNative3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("sheoNative");
        } else {
            sheoNative2 = sheoNative3;
        }
        sheoNative.sendEvent(sheoNative2.getId(), "onViewCreated", "");
        this$0.monitor.report(1L);
    }

    @DebugMetadata(c = "com.bytedance.android.ad.sheo.SHEngine$renderTemplate$2", f = "SHEngine.kt", i = {}, l = {420}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.bytedance.android.ad.sheo.SHEngine$renderTemplate$2, reason: invalid class name */
    public static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ String $template;
        public Object L$0;
        public Object L$1;
        public int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(String str, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$template = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return SHEngine.this.new AnonymousClass2(this.$template, continuation);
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
                SHEngine sHEngine = SHEngine.this;
                String str = this.$template;
                this.L$0 = sHEngine;
                this.L$1 = str;
                this.label = 1;
                CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(IntrinsicsKt__IntrinsicsJvmKt.intercepted(this), 1);
                cancellableContinuationImpl.initCancellability();
                if (sHEngine.isDestroyed) {
                    SHCreateDSLViewCallback sHCreateDSLViewCallback = sHEngine.dslViewCallback;
                    if (sHCreateDSLViewCallback != null) {
                        sHCreateDSLViewCallback.onFailed("render canceled");
                    }
                } else {
                    SheoNative sheoNative = sHEngine.sheoNative;
                    SheoNative sheoNative2 = null;
                    if (sheoNative == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("sheoNative");
                        sheoNative = null;
                    }
                    SheoNative sheoNative3 = sHEngine.sheoNative;
                    if (sheoNative3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("sheoNative");
                    } else {
                        sheoNative2 = sheoNative3;
                    }
                    sheoNative.updateEnv(sheoNative2.getId());
                    sHEngine.parseTemplateAndLayout(str);
                    sHEngine.isLoadingTemplateInIO = false;
                    Unit unit = Unit.INSTANCE;
                    Result.m1866constructorimpl(unit);
                    cancellableContinuationImpl.resumeWith(unit);
                }
                Object result = cancellableContinuationImpl.getResult();
                if (result == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                    DebugProbesKt.probeCoroutineSuspended(this);
                }
                if (result == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return Unit.INSTANCE;
        }
    }

    public SHEngine(Context context) {
        this.context = context;
    }

    /* JADX WARN: Not initialized variable reg: 9, insn: 0x0067: IGET (r2 I:com.bytedance.android.ad.sheo.SHMonitor) = (r9 I:com.bytedance.android.ad.sheo.SHEngine) (LINE:17104999) com.bytedance.android.ad.sheo.SHEngine.monitor com.bytedance.android.ad.sheo.SHMonitor, block:B:24:0x0064 */
    /* JADX WARN: Type inference failed for: r9v0, types: [com.bytedance.android.ad.sheo.SHEngine] */
    public final void parseResource(ResourceResult resourceResult) {
        final ?? r9;
        try {
            InputStream inputStream = resourceResult.getInputStream();
            if (inputStream != null) {
                try {
                    byte[] bArr = new byte[inputStream.available()];
                    inputStream.read(bArr);
                    String str = new String(bArr, Charsets.UTF_8);
                    try {
                        BuildersKt__Builders_commonKt.launch$default(CoroutineExtendKt.MainImmediateScope(this), null, null, new SHEngine$parseResource$1$1(ThreadUtils.LIZ(), this, System.currentTimeMillis(), str, null), 3, null);
                        CloseableKt.closeFinally(inputStream, null);
                    } catch (Throwable th) {
                        th = th;
                        try {
                            CatcherTrace.reportThrowable(th, "c.b.a.ad.sheo.SHEngine", "parseResource", "java/lang/Throwable", ProfileManager.VERSION);
                            try {
                                throw th;
                            } catch (Throwable th2) {
                                th = th2;
                                CloseableKt.closeFinally(inputStream, th);
                                throw th;
                            }
                        } catch (Throwable th3) {
                            th = th3;
                            th = null;
                        }
                    }
                } catch (Throwable th4) {
                    th = th4;
                }
            } else {
                this.monitor.report(2L);
                SHUtils.INSTANCE.runOnUIThread(new Runnable() { // from class: X.18m1
                    @Override // java.lang.Runnable
                    public final void run() {
                        SHEngine.parseResource$lambda$5(this.a);
                    }
                });
            }
        } catch (Throwable th5) {
            CatcherTrace.reportThrowable(th5, "c.b.a.ad.sheo.SHEngine", "parseResource", "java/lang/Throwable", ProfileManager.VERSION);
            r9.monitor.report(2L);
            SHUtils.INSTANCE.runOnUIThread(new Runnable() { // from class: X.18m0
                @Override // java.lang.Runnable
                public final void run() {
                    SHEngine.parseResource$lambda$6(this.a, th5);
                }
            });
        }
    }

    public final void parseTemplateAndLayout(String str) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        SheoNative sheoNative = this.sheoNative;
        SheoNative sheoNative2 = null;
        if (sheoNative == null) {
            Intrinsics.throwUninitializedPropertyAccessException("sheoNative");
            sheoNative = null;
        }
        SheoNative sheoNative3 = this.sheoNative;
        if (sheoNative3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("sheoNative");
            sheoNative3 = null;
        }
        sheoNative.loadTemplate(sheoNative3.getId(), str);
        SheoLifecycle sheoLifecycle = this.lifecycleListener;
        if (sheoLifecycle != null) {
            sheoLifecycle.onTemplateParseFinish();
        }
        this.monitor.initNodeStart();
        SheoNative sheoNative4 = this.sheoNative;
        if (sheoNative4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("sheoNative");
            sheoNative4 = null;
        }
        SheoNative sheoNative5 = this.sheoNative;
        if (sheoNative5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("sheoNative");
            sheoNative5 = null;
        }
        sheoNative4.triggerInitEvent(sheoNative5.getId());
        SheoNative sheoNative6 = this.sheoNative;
        if (sheoNative6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("sheoNative");
            sheoNative6 = null;
        }
        SheoNative sheoNative7 = this.sheoNative;
        if (sheoNative7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("sheoNative");
            sheoNative7 = null;
        }
        sheoNative6.initContainerSize(sheoNative7.getId(), this.width, this.height, this.widthMode, this.heightMode);
        SheoNative sheoNative8 = this.sheoNative;
        if (sheoNative8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("sheoNative");
            sheoNative8 = null;
        }
        SheoNative sheoNative9 = this.sheoNative;
        if (sheoNative9 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("sheoNative");
            sheoNative9 = null;
        }
        sheoNative8.initNode(sheoNative9.getId());
        SheoLifecycle sheoLifecycle2 = this.lifecycleListener;
        if (sheoLifecycle2 != null) {
            sheoLifecycle2.onNodeTreeFinish();
        }
        SheoNative sheoNative10 = this.sheoNative;
        if (sheoNative10 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("sheoNative");
            sheoNative10 = null;
        }
        SheoNative sheoNative11 = this.sheoNative;
        if (sheoNative11 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("sheoNative");
        } else {
            sheoNative2 = sheoNative11;
        }
        sheoNative10.applyLayout(sheoNative2.getId());
        SheoLifecycle sheoLifecycle3 = this.lifecycleListener;
        if (sheoLifecycle3 != null) {
            sheoLifecycle3.onLayoutFinish();
        }
        this.monitor.initNodeFinish();
        SHLogger sHLogger = SHLogger.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("解析、节点树、布局耗时：");
        sb.append(System.currentTimeMillis() - jCurrentTimeMillis);
        sHLogger.alogD(StringBuilderCache.release(sb));
        this.nativeInited = true;
    }

    public static final void createDSLViewWithTemplateUrl$lambda$0(SHEngine this$0, String str) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.innerLoadTemplateResource(str);
    }

    @Override // com.bytedance.android.ad.sheo.api.ISHEngine
    public void createDSLViewWithTemplateUrl(final String str, SHCreateDSLViewCallback sHCreateDSLViewCallback) {
        this.monitor.loadTemplateStart();
        this.dslViewCallback = sHCreateDSLViewCallback;
        if (!this.loadGeckoInIOThread) {
            innerLoadTemplateResource(str);
        } else {
            SHUtils.INSTANCE.executeInIOThread(new Runnable() { // from class: X.18m3
                @Override // java.lang.Runnable
                public final void run() {
                    SHEngine.createDSLViewWithTemplateUrl$lambda$0(this.a, str);
                }
            });
        }
    }

    @Override // com.bytedance.android.ad.sheo.api.ISHEngine
    public void sendEvent(final String name, final JSONObject jSONObject) {
        Intrinsics.checkNotNullParameter(name, "name");
        if (!this.isDestroyed && this.nativeInited) {
            if (ThreadUtils.LIZ()) {
                sendEventInner(name, jSONObject);
            } else {
                ExtensionsKt.runOnUiThread(new Runnable() { // from class: X.18lz
                    @Override // java.lang.Runnable
                    public final void run() {
                        SHEngine.sendEvent$lambda$1(this.a, name, jSONObject);
                    }
                });
            }
        }
    }

    public static final void parseResource$lambda$6(SHEngine this$0, Throwable e) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(e, "$e");
        SHCreateDSLViewCallback sHCreateDSLViewCallback = this$0.dslViewCallback;
        if (sHCreateDSLViewCallback != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("sheo resource transform error: ");
            sb.append(e.getMessage());
            sHCreateDSLViewCallback.onFailed(StringBuilderCache.release(sb));
        }
    }

    public final Object innerCreateDSLView(String str, Continuation<? super Unit> continuation) {
        SHLogger sHLogger = SHLogger.INSTANCE;
        sHLogger.alogI("innerCreateDSLView");
        if (!VersionUtil.INSTANCE.checkVersion(str)) {
            this.monitor.report(4L);
            sHLogger.alogW("template version not match");
            SHCreateDSLViewCallback sHCreateDSLViewCallback = this.dslViewCallback;
            if (sHCreateDSLViewCallback != null) {
                sHCreateDSLViewCallback.onFailed("template version not match");
            }
            return Unit.INSTANCE;
        }
        Object objRenderTemplate = renderTemplate(str, continuation);
        if (objRenderTemplate == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            return objRenderTemplate;
        }
        return Unit.INSTANCE;
    }

    private final void sendEventInner(String str, JSONObject jSONObject) {
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
        boolean z = false;
        for (EventDelegate eventDelegate : this.mEventInterceptors) {
            if (eventDelegate.canHandle(str)) {
                eventDelegate.handleEvent(str, jSONObject);
                z = true;
            }
        }
        if (z) {
            return;
        }
        SheoNative sheoNative = this.sheoNative;
        SheoNative sheoNative2 = null;
        if (sheoNative == null) {
            Intrinsics.throwUninitializedPropertyAccessException("sheoNative");
            sheoNative = null;
        }
        SheoNative sheoNative3 = this.sheoNative;
        if (sheoNative3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("sheoNative");
        } else {
            sheoNative2 = sheoNative3;
        }
        int id = sheoNative2.getId();
        if (jSONObject == null || (strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject)) == null) {
            strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = "";
        }
        sheoNative.sendEvent(id, str, strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
    }

    @Override // com.bytedance.android.ad.sheo.api.ISHEngine
    public void createDSLViewWithTemplateData(String template, SHCreateDSLViewCallback sHCreateDSLViewCallback) {
        Intrinsics.checkNotNullParameter(template, "template");
        SHLogger sHLogger = SHLogger.INSTANCE;
        sHLogger.alogI("createDSLViewWithTemplateData");
        if (isLocalTest()) {
            LoaderUtils loaderUtils = LoaderUtils.INSTANCE;
            SheoQRScanHelper sheoQRScanHelper = SheoQRScanHelper.INSTANCE;
            if (loaderUtils.isNotNullOrEmpty(sheoQRScanHelper.getScanTemplateUrl())) {
                sHLogger.alogI("扫码生效中，使用扫码模板");
                createDSLViewWithTemplateUrl(sheoQRScanHelper.getScanTemplateUrl(), sHCreateDSLViewCallback);
                return;
            }
        }
        if (template.length() == 0) {
            this.monitor.report(7L);
            sHLogger.alogI("template is empty");
            if (sHCreateDSLViewCallback != null) {
                sHCreateDSLViewCallback.onFailed("template is empty");
                return;
            }
            return;
        }
        this.dslViewCallback = sHCreateDSLViewCallback;
        BuildersKt__Builders_commonKt.launch$default(CoroutineExtendKt.MainImmediateScope(this), null, null, new AnonymousClass1(template, null), 3, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:46:0x00c9  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object renderTemplate(java.lang.String r10, kotlin.coroutines.Continuation<? super kotlin.Unit> r11) {
        /*
            Method dump skipped, instructions count: 288
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.ad.sheo.SHEngine.renderTemplate(java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public static final void sendEvent$lambda$1(SHEngine this$0, String name, JSONObject jSONObject) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(name, "$name");
        this$0.sendEventInner(name, jSONObject);
    }

    @Override // com.bytedance.android.ad.sheo.api.ISHEngine
    public void updateLayout(float f, float f2, int i, int i2) {
        if (!this.isDestroyed && this.nativeInited) {
            SheoNative sheoNative = this.sheoNative;
            SheoNative sheoNative2 = null;
            if (sheoNative == null) {
                Intrinsics.throwUninitializedPropertyAccessException("sheoNative");
                sheoNative = null;
            }
            SheoNative sheoNative3 = this.sheoNative;
            if (sheoNative3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("sheoNative");
            } else {
                sheoNative2 = sheoNative3;
            }
            sheoNative.updateLayout(sheoNative2.getId(), f, f2, i, i2);
        }
    }
}
