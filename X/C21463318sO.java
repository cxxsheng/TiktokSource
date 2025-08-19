package X;

import Y.ARunnableS380S0100000_44;
import Y.ARunnableS47S0101000_44;
import android.app.Activity;
import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.bytedance.android.ad.rewarded.api.ILynxComponentContainerDelegate;
import com.bytedance.android.ad.rewarded.api.ILynxViewLoadListener;
import com.bytedance.android.ad.rewarded.api.OnJsEventListener;
import com.bytedance.android.ad.rewarded.context.AdSdkContextProvider;
import com.bytedance.android.ad.rewarded.lynx.AdLynxConfig;
import com.bytedance.android.ad.rewarded.lynx.AdLynxContainerType;
import com.bytedance.android.ad.rewarded.lynx.AdLynxRenderMode;
import com.bytedance.android.ad.rewarded.lynx.LynxTemplateLoadData;
import com.bytedance.android.ad.rewarded.settings.BDARSettingsManager;
import com.bytedance.android.ad.rewarded.settings.BDARSettingsModel;
import com.bytedance.android.ad.rewarded.spi.BDAServiceManager;
import com.bytedance.android.ad.rewarded.utils.BDARExecutors;
import com.bytedance.android.ad.sdk.spi.BDASdkServiceManager;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ad.lynx.api.ILynxEventListener;
import com.ss.android.ad.lynx.api.ILynxVideoInitService;
import com.ss.android.ad.lynx.api.ILynxVideoInitServiceCreator;
import com.ss.android.ad.lynx.api.ILynxViewCreateStatusListener;
import com.ss.android.ad.lynx.api.ILynxViewCreator;
import com.ss.android.ad.lynx.api.model.AdJs2NativeModel;
import com.ss.android.ad.lynx.api.model.AdJs2NativeParams;
import com.ss.android.ad.lynx.api.model.ComponentInfo;
import com.ss.android.ad.lynx.api.model.LynxRootViewModel;
import com.ss.android.ad.lynx.api.model.TemplateDataInfo;
import com.ss.android.ad.lynx.api.model.ViewCreateStatusCode;
import com.ss.android.excitingvideo.IDownloadListener;
import com.ss.android.excitingvideo.dynamicad.bridge.AdJs2NativeImpl;
import com.ss.android.excitingvideo.dynamicad.bridge.AdNative2JsModule;
import com.ss.android.excitingvideo.dynamicad.video.LynxVideoController;
import com.ss.android.excitingvideo.dynamicad.video.LynxVideoInitService;
import com.ss.android.excitingvideo.model.AdMeta;
import com.ss.android.excitingvideo.model.VideoAd;
import com.ss.android.excitingvideo.model.VideoCacheModel;
import com.ss.android.excitingvideo.monitor.ExcitingSdkMonitorUtils;
import com.ss.android.excitingvideo.utils.AdDataToLynxHelper;
import com.ss.android.excitingvideo.utils.GsonUtilKt;
import com.ss.android.excitingvideo.utils.IFloatingListener;
import com.ss.android.excitingvideo.utils.RewardLogUtils;
import com.ss.android.excitingvideo.utils.extensions.ExtensionsKt;
import com.ss.android.excitingvideo.video.AbsAdVideoAgent;
import com.ss.android.excitingvideo.video.VideoBusinessContext;
import com.ss.android.excitingvideo.video.VideoPlayerEvent;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import defpackage.v2;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.18sO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21463318sO extends FrameLayout implements InterfaceC21560819Jj, ByteXGenericLifecycleObserver {
    public final C0LU0 a;
    public final C21465418sj b;
    public final LifecycleOwner c;
    public final VideoAd d;
    public final boolean e;
    public VideoCacheModel f;
    public ILynxViewLoadListener g;
    public boolean h;
    public final AtomicBoolean i;
    public final AtomicBoolean j;
    public ILynxEventListener k;
    public AdNative2JsModule.DynamicAdDownloadStatus l;

    /* renamed from: m, reason: collision with root package name */
    public LynxVideoController f4483m;
    public final List<Pair<String, JSONObject>> n;
    public boolean o;
    public final OnJsEventListener p;
    public boolean q;
    public C21464818sd r;
    public LifecycleOwner s;

    /* renamed from: t, reason: collision with root package name */
    public final AdSdkContextProvider f4484t;

    @Override // X.InterfaceC21560819Jj
    public View getView() {
        return this;
    }

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) throws JSONException {
        if (event == Lifecycle.Event.ON_DESTROY) {
            onDestroy();
        } else if (event == Lifecycle.Event.ON_RESUME) {
            onResume();
        } else if (event == Lifecycle.Event.ON_PAUSE) {
            onPause();
        }
    }

    public final VideoAd getAd() {
        return this.d;
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    public final void onDestroy() throws JSONException {
        release();
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_PAUSE)
    public final void onPause() {
        if (this.q) {
            LJI("showOver", null);
            LJII();
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_RESUME)
    public final void onResume() {
        if (this.q) {
            LJI("show", null);
            LIZIZ();
        }
    }

    private final boolean getMLynxEnvReady() {
        if (this.i.get() && this.j.get()) {
            return true;
        }
        return false;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        LifecycleOwner lifecycleOwner;
        Lifecycle lifecycle;
        super.onAttachedToWindow();
        if (!this.e) {
            Object context = getContext();
            if ((context instanceof LifecycleOwner) && (lifecycleOwner = (LifecycleOwner) context) != null && (lifecycle = lifecycleOwner.getLifecycle()) != null) {
                lifecycle.addObserver(this);
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        LifecycleOwner lifecycleOwner;
        Lifecycle lifecycle;
        super.onDetachedFromWindow();
        if (!this.e) {
            Object context = getContext();
            if ((context instanceof LifecycleOwner) && (lifecycleOwner = (LifecycleOwner) context) != null && (lifecycle = lifecycleOwner.getLifecycle()) != null) {
                lifecycle.removeObserver(this);
            }
        }
    }

    @Override // X.InterfaceC21560819Jj
    public final void onDismiss() {
        this.q = false;
        LJI("showOver", null);
        LJI("onAdShowOver", null);
        LJII();
    }

    @Override // X.InterfaceC21560819Jj
    public final void onShow() {
        this.q = true;
        LJI("show", null);
        LJI("onAdShow", null);
        LIZIZ();
    }

    public final void LIZIZ() {
        if (this.d.isDownload() && !this.o && this.l != null) {
            this.o = true;
            IDownloadListener iDownloadListener = (IDownloadListener) BDAServiceManager.getService(IDownloadListener.class, null);
            if (iDownloadListener != null) {
                Context context = getContext();
                Intrinsics.checkNotNull(context, "null cannot be cast to non-null type android.app.Activity");
                iDownloadListener.bind((Activity) context, this.d.getId(), this.d.getDownloadUrl(), this.l, this.d);
            }
        }
    }

    public final void LIZJ() {
        if (!getMLynxEnvReady()) {
            return;
        }
        List<Pair> listCopy = ExtensionsKt.copy(this.n);
        ((ArrayList) this.n).clear();
        for (Pair pair : listCopy) {
            LJI((String) pair.getFirst(), (JSONObject) pair.getSecond());
        }
    }

    public final void LJII() {
        if (this.d.isDownload() && this.o && this.l != null) {
            this.o = false;
            IDownloadListener iDownloadListener = (IDownloadListener) BDAServiceManager.getService(IDownloadListener.class, null);
            if (iDownloadListener != null) {
                Context context = getContext();
                Intrinsics.checkNotNull(context, "null cannot be cast to non-null type android.app.Activity");
                iDownloadListener.unbind((Activity) context, this.d.getDownloadUrl(), this.d);
            }
        }
    }

    @Override // X.InterfaceC21560819Jj
    public final void release() throws JSONException {
        C21464118sW c21464118sW;
        if (this.e) {
            this.c.getLifecycle().removeObserver(this);
            LifecycleOwner lifecycleOwner = this.s;
            if ((lifecycleOwner instanceof C21464118sW) && (c21464118sW = (C21464118sW) lifecycleOwner) != null && c21464118sW.c.compareAndSet(false, true)) {
                c21464118sW.a.getLifecycle().removeObserver(c21464118sW.d);
                c21464118sW.b.setCurrentState(Lifecycle.State.DESTROYED);
            }
        }
        LynxVideoController lynxVideoController = this.f4483m;
        if (lynxVideoController != null) {
            lynxVideoController.release();
        }
        this.r = null;
        this.d.releaseTemplateReadTask();
        ExcitingSdkMonitorUtils.monitorAdLifecycleTimestamp(this.d);
    }

    public final void LIZLLL() {
        JSONObject jSONObject;
        JSONObject jSONObjectLIZJ;
        if (!com.bytedance.android.ad.sdk.utils.ExtensionsKt.isMainThread()) {
            BDARExecutors.INSTANCE.main().execute(new ARunnableS380S0100000_44(this, 22));
            return;
        }
        this.d.getMonitorParams().setLynxStatus(1);
        this.j.set(false);
        this.i.set(false);
        this.d.getMonitorParams().setDynamicRenderBeginCurTime(System.currentTimeMillis());
        Map<String, ComponentInfo> components = null;
        ILynxViewCreator iLynxViewCreator = (ILynxViewCreator) BDAServiceManager.getService(ILynxViewCreator.class, null);
        if (iLynxViewCreator == null) {
            LJ("lynxViewCreator is null", false, true);
            return;
        }
        TemplateDataInfo templateDataInfo = this.a.LIZIZ;
        if (templateDataInfo == null) {
            LJ("templateDataInfo is null", false, true);
        }
        AdJs2NativeImpl adJs2NativeImpl = new AdJs2NativeImpl(5);
        VideoCacheModel videoCacheModel = this.f;
        if (videoCacheModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mVideoCacheModel");
            videoCacheModel = null;
        }
        adJs2NativeImpl.setVideoCacheModel(videoCacheModel);
        AdJs2NativeModel.Builder builder = new AdJs2NativeModel.Builder();
        VideoCacheModel videoCacheModel2 = this.f;
        if (videoCacheModel2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mVideoCacheModel");
            videoCacheModel2 = null;
        }
        builder.setAdObject(videoCacheModel2);
        builder.setJs2NativeListener(adJs2NativeImpl);
        builder.setOnJsEventListener(new OnJsEventListener() { // from class: X.18sk
            @Override // com.bytedance.android.ad.rewarded.api.OnJsEventListener
            public void onEvent(String event, JSONObject jSONObject2) {
                Intrinsics.checkNotNullParameter(event, "event");
                OnJsEventListener onJsEventListener = this.LIZ.p;
                if (onJsEventListener != null) {
                    onJsEventListener.onEvent(event, jSONObject2);
                }
            }
        });
        AdJs2NativeModel adJs2NativeModelBuild = builder.build();
        Context context = getContext();
        VideoAd videoAd = this.d;
        JSONObject adDataToLynx = AdDataToLynxHelper.getAdDataToLynx(videoAd, null, new LynxTemplateLoadData(AdLynxContainerType.AD_ITEM_CONTAINER, String.valueOf(videoAd.getAdIndex()), AdLynxRenderMode.SINGLE, 0));
        if (adDataToLynx != null) {
            C21465418sj c21465418sj = this.b;
            if (c21465418sj != null) {
                jSONObject = new JSONObject();
                Map<String, String> map = c21465418sj.LIZIZ;
                if (map != null) {
                    jSONObjectLIZJ = GsonUtilKt.LIZJ(map);
                } else {
                    jSONObjectLIZJ = null;
                }
                ExtensionsKt.safePut(jSONObject, "color_theme", jSONObjectLIZJ);
                ExtensionsKt.safePut(jSONObject, "host_extra", c21465418sj.LIZJ);
            } else {
                jSONObject = null;
            }
            ExtensionsKt.safePut(adDataToLynx, "feed_ad_config", jSONObject);
        } else {
            adDataToLynx = null;
        }
        AdJs2NativeParams adJs2NativeParams = new AdJs2NativeParams(adJs2NativeModelBuild, null);
        ILynxViewCreateStatusListener iLynxViewCreateStatusListener = new ILynxViewCreateStatusListener() { // from class: X.18sL
            @Override // com.ss.android.ad.lynx.api.ILynxViewCreateStatusListener
            public final void onRuntimeReady() {
                this.LIZ.j.set(true);
                this.LIZ.LIZJ();
            }

            @Override // com.ss.android.ad.lynx.api.ILynxViewCreateStatusListener
            public final void onSuccess(LynxRootViewModel rootViewModel) {
                Intrinsics.checkNotNullParameter(rootViewModel, "rootViewModel");
                FrameLayout rootView = rootViewModel.getRootView();
                if (rootView == null) {
                    this.LIZ.LJ("lynx root view is null", false, true);
                    return;
                }
                this.LIZ.f4484t.registerService(ILynxComponentContainerDelegate.class, new C21474818uF(rootView));
                IFloatingListener iFloatingListener = (IFloatingListener) BDAServiceManager.getService(IFloatingListener.class, null);
                if (iFloatingListener != null) {
                    iFloatingListener.openLynxDebugTool(rootView);
                }
                this.LIZ.getAd().getMonitorParams().setLynxStatus(4);
                C21463318sO c21463318sO = this.LIZ;
                FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
                layoutParams.gravity = 17;
                c21463318sO.addView(rootView, layoutParams);
                ILynxEventListener lynxEventListener = rootViewModel.getLynxEventListener();
                if (lynxEventListener != null) {
                    C21463318sO c21463318sO2 = this.LIZ;
                    c21463318sO2.k = lynxEventListener;
                    new AdNative2JsModule(lynxEventListener);
                    c21463318sO2.l = new AdNative2JsModule.DynamicAdDownloadStatus(lynxEventListener);
                }
                this.LIZ.i.set(true);
                this.LIZ.LIZJ();
                this.LIZ.LIZIZ();
                this.LIZ.getAd().getMonitorParams().setDynamicRenderSuccessCurTime(System.currentTimeMillis());
                this.LIZ.LJ(null, true, true);
                BDARExecutors.INSTANCE.background().execute(new ARunnableS47S0101000_44(this.LIZ.getAd(), 5, 5));
                RewardLogUtils.aLogInfo("InterstitialAdViewNG load lynx success");
            }

            @Override // com.ss.android.ad.lynx.api.ILynxViewCreateStatusListener
            public final void onReceivedError(int i, String str) throws JSONException {
                VideoAd ad = this.LIZ.getAd();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("errorCode = ");
                sb.append(i);
                sb.append(", msg = ");
                sb.append(str);
                ExcitingSdkMonitorUtils.monitorLynxRenderError(ad, i, StringBuilderCache.release(sb), 5);
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("InterstitialAdViewNG load lynx onReceivedError(), errorCode = ");
                sb2.append(i);
                sb2.append(", info = ");
                sb2.append(str);
                RewardLogUtils.aLogInfo(StringBuilderCache.release(sb2));
            }

            @Override // com.ss.android.ad.lynx.api.ILynxViewCreateStatusListener
            public final void onFail(ViewCreateStatusCode code, String str) throws JSONException {
                Intrinsics.checkNotNullParameter(code, "code");
                VideoAd ad = this.LIZ.getAd();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("viewCreateStatusCode = ");
                sb.append(code);
                sb.append(", msg = ");
                sb.append(str);
                ExcitingSdkMonitorUtils.monitorLynxRenderError(ad, 0, StringBuilderCache.release(sb), 5);
                C21463318sO c21463318sO = this.LIZ;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("lynx view create failed: viewCreateStatusCode = ");
                sb2.append(code);
                sb2.append(", msg = ");
                sb2.append(str);
                c21463318sO.LJ(StringBuilderCache.release(sb2), false, true);
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("InterstitialAdViewNG load lynx fail, errorMsg = ");
                sb3.append(str);
                RewardLogUtils.aLogInfo(StringBuilderCache.release(sb3));
            }
        };
        ILynxVideoInitServiceCreator iLynxVideoInitServiceCreator = new ILynxVideoInitServiceCreator() { // from class: X.18sV
            @Override // com.ss.android.ad.lynx.api.ILynxVideoInitServiceCreator
            public final AbsAdVideoAgent getAgent() {
                return this.LIZ.r;
            }

            @Override // com.ss.android.ad.lynx.api.ILynxVideoInitServiceCreator
            public final ILynxVideoInitService create() {
                Context context2 = this.LIZ.getContext();
                Intrinsics.checkNotNull(context2, "null cannot be cast to non-null type android.app.Activity");
                VideoCacheModel videoCacheModel3 = this.LIZ.f;
                if (videoCacheModel3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mVideoCacheModel");
                    videoCacheModel3 = null;
                }
                LynxVideoInitService lynxVideoInitService = new LynxVideoInitService(context2, videoCacheModel3, 5, new C21466018sp(this.LIZ.getAd(), true));
                this.LIZ.f4483m = lynxVideoInitService.getVideoController();
                return lynxVideoInitService;
            }
        };
        AdMeta adMeta = this.d.getAdMeta();
        if (adMeta != null) {
            components = adMeta.getComponents();
        }
        iLynxViewCreator.createView(context, templateDataInfo, adDataToLynx, adJs2NativeParams, iLynxViewCreateStatusListener, iLynxVideoInitServiceCreator, null, components, AdLynxConfig.Companion.create(getContext(), this.d), this.s, this.f4484t);
    }

    @Override // X.InterfaceC21560819Jj
    public final void LIZ(Map<String, String> colorTheme) {
        Intrinsics.checkNotNullParameter(colorTheme, "colorTheme");
        LJI("onThemeChange", GsonUtilKt.LIZJ(colorTheme));
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.exc.f.FeedAdNGView", "com_ss_android_excitingvideo_feed_FeedAdNGView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void LJI(String str, JSONObject jSONObject) {
        if (!getMLynxEnvReady()) {
            ((ArrayList) this.n).add(TuplesKt.to(str, jSONObject));
        } else {
            ILynxEventListener iLynxEventListener = this.k;
            if (iLynxEventListener != null) {
                iLynxEventListener.sendGlobalEvent(str, jSONObject);
            }
        }
    }

    public final void LJ(String str, boolean z, boolean z2) {
        if (this.h) {
            return;
        }
        this.h = true;
        if (z) {
            ILynxViewLoadListener iLynxViewLoadListener = this.g;
            if (iLynxViewLoadListener != null) {
                iLynxViewLoadListener.onSuccess();
            }
        } else {
            ILynxViewLoadListener iLynxViewLoadListener2 = this.g;
            if (iLynxViewLoadListener2 != null) {
                iLynxViewLoadListener2.onError(-1, str);
            }
        }
        if (z2) {
            ExcitingSdkMonitorUtils.monitorDynamicFallback(this.d, z, 0, str, 5);
        }
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) throws JSONException {
        super.onSizeChanged(i, i2, i3, i4);
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("width", UIUtils.px2dip(getContext(), i));
        jSONObject.put("height", UIUtils.px2dip(getContext(), i2));
        LJI("onContainerSizeChange", jSONObject);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v2, types: [X.18sd] */
    public C21463318sO(Context context, C0LU0 adModel, C21465418sj c21465418sj, LifecycleOwner originalLifeCycleOwner) {
        boolean zLJJIJL;
        OnJsEventListener onJsEventListener;
        LifecycleOwner c21464118sW;
        InterfaceC21431518nG interfaceC21431518nG;
        final C21479818v3 c21479818v3LIZ;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(adModel, "adModel");
        Intrinsics.checkNotNullParameter(originalLifeCycleOwner, "originalLifeCycleOwner");
        new LinkedHashMap();
        super(context);
        this.a = adModel;
        this.b = c21465418sj;
        this.c = originalLifeCycleOwner;
        final VideoAd videoAd = adModel.LIZ;
        this.d = videoAd;
        BDARSettingsModel settings = BDARSettingsManager.INSTANCE.getSettings();
        if (settings != null) {
            zLJJIJL = settings.LJJIJL();
        } else {
            zLJJIJL = false;
        }
        this.e = zLJJIJL;
        this.i = new AtomicBoolean();
        this.j = new AtomicBoolean();
        this.n = new ArrayList();
        C21464818sd c21464818sd = null;
        c21464818sd = null;
        c21464818sd = null;
        if (c21465418sj != null) {
            onJsEventListener = c21465418sj.LIZ;
        } else {
            onJsEventListener = null;
        }
        this.p = onJsEventListener;
        BDASdkServiceManager.Companion companion = BDASdkServiceManager.Companion;
        if (companion.getService(InterfaceC21431518nG.class, null) != null && (interfaceC21431518nG = (InterfaceC21431518nG) companion.getService(InterfaceC21431518nG.class, null)) != null && (c21479818v3LIZ = interfaceC21431518nG.LIZ()) != null) {
            c21464818sd = new AbsAdVideoAgent(videoAd, c21479818v3LIZ) { // from class: X.18sd
                @Override // com.ss.android.excitingvideo.video.AbsAdVideoAgent
                public final VideoPlayerEvent LIZLLL() {
                    return new VideoPlayerEvent(getAd(), "detail_ad", true, 5);
                }

                @Override // com.ss.android.excitingvideo.video.AbsAdVideoAgent
                public final VideoBusinessContext LJ() {
                    return new VideoBusinessContext("feed_lynx", true, 5);
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(videoAd, c21479818v3LIZ, "feed_ad");
                    Intrinsics.checkNotNullParameter(videoAd, "ad");
                    Intrinsics.checkNotNullParameter(c21479818v3LIZ, "adVideoAgent");
                }
            };
        }
        this.r = c21464818sd;
        if (zLJJIJL) {
            c21464118sW = new C21464118sW(this.c);
        } else {
            c21464118sW = originalLifeCycleOwner;
        }
        this.s = c21464118sW;
        AdSdkContextProvider adSdkContextProvider = new AdSdkContextProvider();
        adSdkContextProvider.observeLifecycle(this.s);
        this.f4484t = adSdkContextProvider;
        if (zLJJIJL) {
            originalLifeCycleOwner.getLifecycle().addObserver(this);
        }
    }
}
