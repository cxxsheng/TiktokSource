package X;

import Y.ACListenerS81S0100000_44;
import Y.ARunnableS175S0200000_44;
import Y.ARunnableS47S0101000_44;
import android.app.Activity;
import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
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
import com.bytedance.android.ad.rewarded.spi.BDAServiceManager;
import com.bytedance.android.ad.rewarded.utils.BDARExecutors;
import com.bytedance.android.ad.rewarded.utils.ViewLifecycleOwner;
import com.bytedance.android.ad.sdk.spi.BDASdkServiceManager;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ad.lynx.api.ICloseListener;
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

/* renamed from: X.18sN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21463218sN extends RelativeLayout implements ByteXGenericLifecycleObserver {
    public final VideoAd a;
    public final ILynxComponentContainerDelegate b;
    public final JSONObject c;
    public View.OnClickListener d;
    public VideoCacheModel e;
    public ILynxViewLoadListener f;
    public int g;
    public boolean h;
    public final AtomicBoolean i;
    public final AtomicBoolean j;
    public ILynxEventListener k;
    public AdNative2JsModule.DynamicAdDownloadStatus l;

    /* renamed from: m, reason: collision with root package name */
    public LynxVideoController f4482m;
    public final List<Pair<String, JSONObject>> n;
    public boolean o;
    public boolean p;
    public C21464918se q;
    public LifecycleOwner r;
    public final AdSdkContextProvider s;

    public final View getView() {
        return this;
    }

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        if (event == Lifecycle.Event.ON_RESUME) {
            onResume();
        } else if (event == Lifecycle.Event.ON_PAUSE) {
            onPause();
        }
    }

    public final VideoAd getAd() {
        return this.a;
    }

    public final ILynxComponentContainerDelegate getComponentContainerDelegate() {
        return this.b;
    }

    public final JSONObject getMiniAppConfig() {
        return this.c;
    }

    public final View.OnClickListener getOnCloseListener() {
        return this.d;
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_PAUSE)
    public final void onPause() {
        if (this.p) {
            LJFF("showOver", null);
            LJI();
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_RESUME)
    public final void onResume() {
        if (this.p) {
            LJFF("show", null);
            LIZ();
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
        Object context = getContext();
        if ((context instanceof LifecycleOwner) && (lifecycleOwner = (LifecycleOwner) context) != null && (lifecycle = lifecycleOwner.getLifecycle()) != null) {
            lifecycle.addObserver(this);
        }
    }

    public final void LIZ() {
        if (this.a.isDownload() && !this.o && this.l != null) {
            this.o = true;
            IDownloadListener iDownloadListener = (IDownloadListener) BDAServiceManager.getService(IDownloadListener.class, null);
            if (iDownloadListener != null) {
                Context context = getContext();
                Intrinsics.checkNotNull(context, "null cannot be cast to non-null type android.app.Activity");
                iDownloadListener.bind((Activity) context, this.a.getId(), this.a.getDownloadUrl(), this.l, this.a);
            }
        }
    }

    public final void LIZIZ() {
        if (!getMLynxEnvReady()) {
            return;
        }
        List<Pair> listCopy = ExtensionsKt.copy(this.n);
        ((ArrayList) this.n).clear();
        for (Pair pair : listCopy) {
            LJFF((String) pair.getFirst(), (JSONObject) pair.getSecond());
        }
    }

    public final void LJI() {
        if (this.a.isDownload() && this.o && this.l != null) {
            this.o = false;
            IDownloadListener iDownloadListener = (IDownloadListener) BDAServiceManager.getService(IDownloadListener.class, null);
            if (iDownloadListener != null) {
                Context context = getContext();
                Intrinsics.checkNotNull(context, "null cannot be cast to non-null type android.app.Activity");
                iDownloadListener.unbind((Activity) context, this.a.getDownloadUrl(), this.a);
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() throws JSONException {
        LifecycleOwner lifecycleOwner;
        Lifecycle lifecycle;
        super.onDetachedFromWindow();
        LynxVideoController lynxVideoController = this.f4482m;
        if (lynxVideoController != null) {
            lynxVideoController.release();
        }
        this.q = null;
        this.a.releaseTemplateReadTask();
        ExcitingSdkMonitorUtils.monitorAdLifecycleTimestamp(this.a);
        Object context = getContext();
        if ((context instanceof LifecycleOwner) && (lifecycleOwner = (LifecycleOwner) context) != null && (lifecycle = lifecycleOwner.getLifecycle()) != null) {
            lifecycle.removeObserver(this);
        }
    }

    public final void setOnCloseListener(View.OnClickListener onClickListener) {
        this.d = onClickListener;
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
                CatcherTrace.reportThrowable(e, "c.s.a.exc.InterstitialAdViewNG", "com_ss_android_excitingvideo_InterstitialAdViewNG_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void LIZJ(TemplateDataInfo templateDataInfo) {
        Map<String, ComponentInfo> components;
        if (!com.bytedance.android.ad.sdk.utils.ExtensionsKt.isMainThread()) {
            BDARExecutors.INSTANCE.main().execute(new ARunnableS175S0200000_44(this, templateDataInfo, 19));
            return;
        }
        this.j.set(false);
        this.i.set(false);
        this.a.getMonitorParams().setDynamicRenderBeginCurTime(System.currentTimeMillis());
        ILynxViewCreator iLynxViewCreator = (ILynxViewCreator) BDAServiceManager.getService(ILynxViewCreator.class, null);
        if (iLynxViewCreator == null) {
            LIZLLL("lynxViewCreator is null", false, true);
            return;
        }
        AdJs2NativeImpl adJs2NativeImpl = new AdJs2NativeImpl(4);
        VideoCacheModel videoCacheModel = this.e;
        if (videoCacheModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mVideoCacheModel");
            videoCacheModel = null;
        }
        adJs2NativeImpl.setVideoCacheModel(videoCacheModel);
        AdJs2NativeModel.Builder builder = new AdJs2NativeModel.Builder();
        VideoCacheModel videoCacheModel2 = this.e;
        if (videoCacheModel2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mVideoCacheModel");
            videoCacheModel2 = null;
        }
        builder.setAdObject(videoCacheModel2);
        builder.setJs2NativeListener(adJs2NativeImpl);
        builder.setCloseListener(new ICloseListener() { // from class: X.18sl
            @Override // com.ss.android.ad.lynx.api.ICloseListener
            public final void close() {
                C21463218sN this$0 = this.a;
                Intrinsics.checkNotNullParameter(this$0, "this$0");
                View.OnClickListener onClickListener = this$0.d;
                if (onClickListener != null) {
                    onClickListener.onClick(this$0);
                }
            }
        });
        builder.setOnJsEventListener(new OnJsEventListener() { // from class: X.18so
            @Override // com.bytedance.android.ad.rewarded.api.OnJsEventListener
            public void onEvent(String event, JSONObject jSONObject) {
                Intrinsics.checkNotNullParameter(event, "event");
                this.LIZ.getClass();
            }
        });
        AdJs2NativeModel adJs2NativeModelBuild = builder.build();
        Context context = getContext();
        VideoAd videoAd = this.a;
        JSONObject adDataToLynx = AdDataToLynxHelper.getAdDataToLynx(videoAd, null, new LynxTemplateLoadData(AdLynxContainerType.AD_ITEM_CONTAINER, String.valueOf(videoAd.getAdIndex()), AdLynxRenderMode.SINGLE, 0));
        if (adDataToLynx != null) {
            adDataToLynx.putOpt("miniapp_config", this.c);
        } else {
            adDataToLynx = null;
        }
        AdJs2NativeParams adJs2NativeParams = new AdJs2NativeParams(adJs2NativeModelBuild, null);
        ILynxViewCreateStatusListener iLynxViewCreateStatusListener = new ILynxViewCreateStatusListener() { // from class: X.18sM
            @Override // com.ss.android.ad.lynx.api.ILynxViewCreateStatusListener
            public final void onRuntimeReady() {
                this.LIZ.j.set(true);
                this.LIZ.LIZIZ();
            }

            @Override // com.ss.android.ad.lynx.api.ILynxViewCreateStatusListener
            public final void onSuccess(LynxRootViewModel rootViewModel) {
                Intrinsics.checkNotNullParameter(rootViewModel, "rootViewModel");
                FrameLayout rootView = rootViewModel.getRootView();
                if (rootView == null) {
                    this.LIZ.LIZLLL("lynx root view is null", false, true);
                    return;
                }
                final C21463218sN c21463218sN = this.LIZ;
                rootView.addOnAttachStateChangeListener(new View.OnAttachStateChangeListener() { // from class: X.0VjD
                    @Override // android.view.View.OnAttachStateChangeListener
                    public final void onViewAttachedToWindow(View view) {
                        C21463218sN c21463218sN2 = c21463218sN;
                        c21463218sN2.p = true;
                        c21463218sN2.LJFF("show", null);
                        c21463218sN2.LJFF("onAdShow", null);
                        c21463218sN2.LIZ();
                    }

                    @Override // android.view.View.OnAttachStateChangeListener
                    public final void onViewDetachedFromWindow(View view) {
                        C21463218sN c21463218sN2 = c21463218sN;
                        c21463218sN2.p = false;
                        c21463218sN2.LJFF("showOver", null);
                        c21463218sN2.LJFF("onAdShowOver", null);
                        c21463218sN2.LJI();
                    }
                });
                IFloatingListener iFloatingListener = (IFloatingListener) BDAServiceManager.getService(IFloatingListener.class, null);
                if (iFloatingListener != null) {
                    iFloatingListener.openLynxDebugTool(rootView);
                }
                this.LIZ.getAd().getMonitorParams().setLynxStatus(4);
                this.LIZ.addView(rootView, -1, -1);
                ILynxEventListener lynxEventListener = rootViewModel.getLynxEventListener();
                if (lynxEventListener != null) {
                    C21463218sN c21463218sN2 = this.LIZ;
                    c21463218sN2.k = lynxEventListener;
                    new AdNative2JsModule(lynxEventListener);
                    c21463218sN2.l = new AdNative2JsModule.DynamicAdDownloadStatus(lynxEventListener);
                }
                this.LIZ.i.set(true);
                this.LIZ.LIZIZ();
                this.LIZ.LIZ();
                this.LIZ.getAd().getMonitorParams().setDynamicRenderSuccessCurTime(System.currentTimeMillis());
                this.LIZ.LIZLLL(null, true, true);
                BDARExecutors.INSTANCE.background().execute(new ARunnableS47S0101000_44(this.LIZ.getAd(), 4, 5));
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
                ExcitingSdkMonitorUtils.monitorLynxRenderError(ad, i, StringBuilderCache.release(sb), 4);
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
                ExcitingSdkMonitorUtils.monitorLynxRenderError(ad, 0, StringBuilderCache.release(sb), 4);
                C21463218sN c21463218sN = this.LIZ;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("lynx view create failed: viewCreateStatusCode = ");
                sb2.append(code);
                sb2.append(", msg = ");
                sb2.append(str);
                c21463218sN.LIZLLL(StringBuilderCache.release(sb2), false, true);
                VideoAd ad2 = this.LIZ.getAd();
                int i = this.LIZ.g;
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("viewCreateStatusCode = ");
                sb3.append(code);
                sb3.append(", msg = ");
                sb3.append(str);
                ExcitingSdkMonitorUtils.monitorLoadTemplateError(ad2, i, 0, StringBuilderCache.release(sb3), 4);
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append("InterstitialAdViewNG load lynx fail, errorMsg = ");
                sb4.append(str);
                RewardLogUtils.aLogInfo(StringBuilderCache.release(sb4));
            }
        };
        ILynxVideoInitServiceCreator iLynxVideoInitServiceCreator = new ILynxVideoInitServiceCreator() { // from class: X.18sU
            @Override // com.ss.android.ad.lynx.api.ILynxVideoInitServiceCreator
            public final AbsAdVideoAgent getAgent() {
                return this.LIZ.q;
            }

            @Override // com.ss.android.ad.lynx.api.ILynxVideoInitServiceCreator
            public final ILynxVideoInitService create() {
                Context context2 = this.LIZ.getContext();
                Intrinsics.checkNotNull(context2, "null cannot be cast to non-null type android.app.Activity");
                VideoCacheModel videoCacheModel3 = this.LIZ.e;
                if (videoCacheModel3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mVideoCacheModel");
                    videoCacheModel3 = null;
                }
                LynxVideoInitService lynxVideoInitService = new LynxVideoInitService(context2, videoCacheModel3, 4, new C21466018sp(this.LIZ.getAd(), true));
                this.LIZ.f4482m = lynxVideoInitService.getVideoController();
                return lynxVideoInitService;
            }
        };
        AdMeta adMeta = this.a.getAdMeta();
        if (adMeta != null) {
            components = adMeta.getComponents();
        } else {
            components = null;
        }
        iLynxViewCreator.createView(context, templateDataInfo, adDataToLynx, adJs2NativeParams, iLynxViewCreateStatusListener, iLynxVideoInitServiceCreator, null, components, AdLynxConfig.Companion.create(getContext(), this.a), this.r, this.s);
    }

    public final void LJFF(String name, JSONObject jSONObject) {
        Intrinsics.checkNotNullParameter(name, "name");
        if (!getMLynxEnvReady()) {
            ((ArrayList) this.n).add(TuplesKt.to(name, jSONObject));
        } else {
            ILynxEventListener iLynxEventListener = this.k;
            if (iLynxEventListener != null) {
                iLynxEventListener.sendGlobalEvent(name, jSONObject);
            }
        }
    }

    public final void LIZLLL(String str, boolean z, boolean z2) {
        if (this.h) {
            return;
        }
        this.h = true;
        if (z) {
            ILynxViewLoadListener iLynxViewLoadListener = this.f;
            if (iLynxViewLoadListener != null) {
                iLynxViewLoadListener.onSuccess();
            }
        } else {
            ILynxViewLoadListener iLynxViewLoadListener2 = this.f;
            if (iLynxViewLoadListener2 != null) {
                iLynxViewLoadListener2.onError(-1, str);
            }
        }
        if (z2) {
            ExcitingSdkMonitorUtils.monitorDynamicFallback(this.a, z, 0, str, 4);
        }
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) throws JSONException {
        super.onSizeChanged(i, i2, i3, i4);
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("width", UIUtils.px2dip(getContext(), i));
        jSONObject.put("height", UIUtils.px2dip(getContext(), i2));
        LJFF("onContainerSizeChange", jSONObject);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v4, types: [X.18se] */
    public C21463218sN(Context context, final VideoAd ad, C21474718uE componentContainerDelegate, JSONObject jSONObject, ACListenerS81S0100000_44 aCListenerS81S0100000_44) {
        C21464918se c21464918se;
        InterfaceC21431518nG interfaceC21431518nG;
        final C21479818v3 c21479818v3LIZ;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(ad, "ad");
        Intrinsics.checkNotNullParameter(componentContainerDelegate, "componentContainerDelegate");
        new LinkedHashMap();
        super(context);
        this.a = ad;
        this.b = componentContainerDelegate;
        this.c = jSONObject;
        this.d = aCListenerS81S0100000_44;
        this.i = new AtomicBoolean();
        this.j = new AtomicBoolean();
        this.n = new ArrayList();
        BDASdkServiceManager.Companion companion = BDASdkServiceManager.Companion;
        if (companion.getService(InterfaceC21431518nG.class, null) != null && (interfaceC21431518nG = (InterfaceC21431518nG) companion.getService(InterfaceC21431518nG.class, null)) != null && (c21479818v3LIZ = interfaceC21431518nG.LIZ()) != null) {
            c21464918se = new AbsAdVideoAgent(ad, c21479818v3LIZ) { // from class: X.18se
                @Override // com.ss.android.excitingvideo.video.AbsAdVideoAgent
                public final VideoPlayerEvent LIZLLL() {
                    return new VideoPlayerEvent(getAd(), "detail_ad", true, 4);
                }

                @Override // com.ss.android.excitingvideo.video.AbsAdVideoAgent
                public final VideoBusinessContext LJ() {
                    return new VideoBusinessContext("xview_lynx", true, 4);
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(ad, c21479818v3LIZ, "insert_screen");
                    Intrinsics.checkNotNullParameter(ad, "ad");
                    Intrinsics.checkNotNullParameter(c21479818v3LIZ, "adVideoAgent");
                }
            };
        } else {
            c21464918se = null;
        }
        this.q = c21464918se;
        this.r = new ViewLifecycleOwner(this, null, 2, null);
        AdSdkContextProvider adSdkContextProvider = new AdSdkContextProvider();
        adSdkContextProvider.observeLifecycle(this.r);
        adSdkContextProvider.registerService(ILynxComponentContainerDelegate.class, componentContainerDelegate);
        this.s = adSdkContextProvider;
    }
}
