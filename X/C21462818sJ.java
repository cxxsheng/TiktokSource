package X;

import Y.ARunnableS175S0200000_44;
import Y.ARunnableS377S0100000_41;
import Y.ARunnableS47S0101000_44;
import android.os.Bundle;
import android.os.Message;
import android.view.View;
import android.widget.FrameLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.android.ad.rewarded.api.IFallbackCallBack;
import com.bytedance.android.ad.rewarded.api.ITemplateReadCallback;
import com.bytedance.android.ad.rewarded.context.AdSdkContextProvider;
import com.bytedance.android.ad.rewarded.lynx.AdLynxConfig;
import com.bytedance.android.ad.rewarded.lynx.LynxTemplateLoadData;
import com.bytedance.android.ad.rewarded.lynx.event.BroadcastJsEventCenter;
import com.bytedance.android.ad.rewarded.settings.BDARSettingsManager;
import com.bytedance.android.ad.rewarded.spi.BDAServiceManager;
import com.bytedance.android.ad.rewarded.utils.BDARExecutors;
import com.bytedance.android.ad.sdk.spi.BDASdkServiceManager;
import com.bytedance.android.ad.sdk.spi.BaseSdkServiceManager;
import com.bytedance.android.ad.sdk.utils.ExtensionsKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scalpel.scenemanager.core.SceneInterface;
import com.ss.android.ad.lynx.api.ICloseListener;
import com.ss.android.ad.lynx.api.ILynxEventListener;
import com.ss.android.ad.lynx.api.ILynxUpdateDataListener;
import com.ss.android.ad.lynx.api.ILynxViewCreateStatusListener;
import com.ss.android.ad.lynx.api.ILynxViewCreator;
import com.ss.android.ad.lynx.api.model.AdJs2NativeModel;
import com.ss.android.ad.lynx.api.model.AdJs2NativeParams;
import com.ss.android.ad.lynx.api.model.ComponentInfo;
import com.ss.android.ad.lynx.api.model.LynxRootViewModel;
import com.ss.android.ad.lynx.api.model.TemplateDataInfo;
import com.ss.android.ad.lynx.api.model.ViewCreateStatusCode;
import com.ss.android.excitingvideo.ExcitingVideoListener;
import com.ss.android.excitingvideo.IDownloadListener;
import com.ss.android.excitingvideo.IRewardCompleteListener;
import com.ss.android.excitingvideo.IRewardOneMoreFragmentListener;
import com.ss.android.excitingvideo.dynamicad.bridge.AdJs2NativeImpl;
import com.ss.android.excitingvideo.dynamicad.bridge.AdNative2JsModule;
import com.ss.android.excitingvideo.dynamicad.video.LynxVideoController;
import com.ss.android.excitingvideo.jsbridge.RewardAdJsEventListener;
import com.ss.android.excitingvideo.live.ILiveService;
import com.ss.android.excitingvideo.log.AdLog;
import com.ss.android.excitingvideo.model.ExcitingAdParamsModel;
import com.ss.android.excitingvideo.model.LiveAd;
import com.ss.android.excitingvideo.model.VideoAd;
import com.ss.android.excitingvideo.model.VideoCacheModel;
import com.ss.android.excitingvideo.monitor.ExcitingSdkMonitorUtils;
import com.ss.android.excitingvideo.sdk.IFragmentBack;
import com.ss.android.excitingvideo.sdk.IFragmentCloseListenerInner;
import com.ss.android.excitingvideo.sdk.InnerVideoAd;
import com.ss.android.excitingvideo.utils.AdDataToLynxHelper;
import com.ss.android.excitingvideo.utils.FlavorUtils;
import com.ss.android.excitingvideo.utils.IFloatingListener;
import com.ss.android.excitingvideo.utils.RewardLogUtils;
import com.ss.android.excitingvideo.video.BaseVideoView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.18sJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public class C21462818sJ extends Fragment implements IFragmentBack, ICloseListener, SceneInterface {
    public static final /* synthetic */ int Q = 0;
    public int A;
    public BaseVideoView B;
    public JSONObject G;
    public JSONObject H;
    public C21467118t0 I;

    /* renamed from: J, reason: collision with root package name */
    public final C0IRA f4478J;
    public C21459418rl K;
    public volatile boolean L;
    public LynxTemplateLoadData M;
    public final AtomicBoolean N;

    /* renamed from: O, reason: collision with root package name */
    public final AdSdkContextProvider f4479O;
    public final C21464318sY P;
    public IFallbackCallBack c;
    public FragmentActivity d;
    public VideoAd e;
    public VideoCacheModel f;
    public String g;
    public String h;
    public ExcitingAdParamsModel j;
    public FrameLayout k;
    public LynxVideoController l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f4480m;
    public ExcitingVideoListener n;
    public AdNative2JsModule o;
    public AdJs2NativeParams p;
    public AdNative2JsModule.DynamicAdDownloadStatus s;

    /* renamed from: t, reason: collision with root package name */
    public IFragmentCloseListenerInner f4481t;
    public IRewardOneMoreFragmentListener u;
    public C21433118nW v;
    public IRewardCompleteListener w;
    public ILynxEventListener x;
    public final AtomicBoolean q = new AtomicBoolean(false);
    public final AtomicBoolean r = new AtomicBoolean(false);
    public boolean y = false;
    public boolean z = false;
    public int C = 1;
    public boolean D = false;
    public int E = -1;
    public int F = -1;

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/excitingvideo/dynamicad/ExcitingVideoDynamicAdFragment";
    }

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "ExcitingVideoDynamicAdFragment";
    }

    @Override // androidx.fragment.app.Fragment
    public final void onDestroy() throws JSONException {
        super.onDestroy();
        GV();
    }

    public final boolean BV() {
        VideoCacheModel videoCacheModel = this.f;
        if (videoCacheModel != null && videoCacheModel.getShowTimesWithoutChangeAd() > 1) {
            return true;
        }
        return false;
    }

    public final boolean wV() {
        VideoCacheModel videoCacheModel = this.f;
        if (videoCacheModel != null && videoCacheModel.getSendRewardInTime()) {
            return true;
        }
        return false;
    }

    public final boolean AV() {
        if (this.q.get() && this.r.get()) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.excitingvideo.sdk.IFragmentBack
    public final boolean onBackPressed() {
        AdNative2JsModule adNative2JsModule;
        if (!isResumed() || !AV() || (adNative2JsModule = this.o) == null) {
            return false;
        }
        adNative2JsModule.sendBackPressedEvent();
        return true;
    }

    public final void sendShowEvent() {
        if (AV() && isResumed()) {
            this.o.sendShowEvent();
        }
    }

    @Override // com.ss.android.ad.lynx.api.ICloseListener
    public final void close() throws JSONException {
        this.D = true;
        IFragmentCloseListenerInner iFragmentCloseListenerInner = this.f4481t;
        if (iFragmentCloseListenerInner != null) {
            iFragmentCloseListenerInner.closeFragment(false);
        }
        BDARSettingsManager bDARSettingsManager = BDARSettingsManager.INSTANCE;
        if (bDARSettingsManager.getSettings() != null && bDARSettingsManager.getSettings().LJIILLIIL()) {
            GV();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void onResume() throws JSONException, NoSuchMethodException, SecurityException {
        super.onResume();
        sendShowEvent();
        if (AV()) {
            uV();
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ExcitingVideoDynamicAdFragment onResume(): ");
        sb.append(hashCode());
        RewardLogUtils.aLogInfo(StringBuilderCache.release(sb));
    }

    /* JADX WARN: Type inference failed for: r0v9, types: [X.18sY] */
    public C21462818sJ() {
        C0IRA c0ira = new C0IRA(new C0IRB() { // from class: X.18st
            @Override // X.C0IRB
            public final void handleMsg(Message message) {
            }
        });
        QmiHandler.setName2(c0ira, "ExcitingVideoDynamicAdFragment_<init>_mHandler");
        this.f4478J = c0ira;
        this.K = null;
        this.L = false;
        this.N = new AtomicBoolean();
        this.f4479O = new AdSdkContextProvider();
        this.P = new InterfaceC21433918ne() { // from class: X.18sY
            @Override // X.InterfaceC21433918ne
            public final int LIZ() {
                return this.LIZ.C;
            }

            @Override // X.InterfaceC21433918ne
            public final void close() throws JSONException {
                this.LIZ.close();
            }

            @Override // X.InterfaceC21433918ne
            public final void retry() {
                BaseVideoView baseVideoView;
                C21462818sJ c21462818sJ = this.LIZ;
                if (c21462818sJ.l != null && (baseVideoView = c21462818sJ.B) != null) {
                    baseVideoView.initStateView(1);
                    this.LIZ.l.setPlayStatus("play");
                }
            }

            @Override // X.InterfaceC21433918ne
            public void onStateChangeEvent(int i) {
                C21462818sJ c21462818sJ = this.LIZ;
                C21436918o8.onStateChangeEvent(c21462818sJ.d, i, c21462818sJ.e);
            }
        };
    }

    @Override // androidx.fragment.app.Fragment
    public final void onPause() throws NoSuchMethodException, SecurityException {
        super.onPause();
        if (AV()) {
            this.o.sendShowOverEvent();
        }
        if (AV() && this.e != null && this.s != null && BDAServiceManager.getService(IDownloadListener.class) != null) {
            ((IDownloadListener) BDAServiceManager.getService(IDownloadListener.class)).unbind(this.d, this.e.getDownloadUrl(), this.e);
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ExcitingVideoDynamicAdFragment onPause(): ");
        sb.append(hashCode());
        RewardLogUtils.aLogInfo(StringBuilderCache.release(sb));
    }

    public final void uV() throws JSONException {
        JSONObject jSONObject;
        if (this.e != null && this.s != null && BDAServiceManager.getService(IDownloadListener.class) != null) {
            if (this.e.getDownloadEvent() != null) {
                jSONObject = this.e.getDownloadEvent().getExtraJson();
            } else {
                jSONObject = new JSONObject();
            }
            try {
                jSONObject.putOpt("dynamic_style", 1);
                if (this.y) {
                    jSONObject.put("style_type", "background");
                }
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.exc.dyn23.exc10", "bidowapp", "org/json/JSONException", ProfileManager.VERSION);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("bindDownloadApp error: ");
                sb.append(e.getMessage());
                RewardLogUtils.aLogError(StringBuilderCache.release(sb), e);
            }
            C21466218sr c21466218sr = new C21466218sr();
            c21466218sr.LIZ = jSONObject;
            this.e.setAdExtraDataModel(new C21465818sn(c21466218sr));
            ((IDownloadListener) BDAServiceManager.getService(IDownloadListener.class)).bind(this.d, this.e.getId(), this.e.getDownloadUrl(), this.s, this.e);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:59:0x00eb  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0157  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0162  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0167  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x016e  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0173  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0175  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x01a0 A[PHI: r3
      0x01a0: PHI (r3v6 int) = (r3v5 int), (r3v9 int) binds: [B:86:0x0192, B:51:0x00d5] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void GV() throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 422
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C21462818sJ.GV():void");
    }

    public final void EV(C21454118qu c21454118qu) throws JSONException {
        ILynxUpdateDataListener iLynxUpdateDataListener = (ILynxUpdateDataListener) this.f4479O.getService(ILynxUpdateDataListener.class);
        if (iLynxUpdateDataListener != null) {
            JSONObject jSONObject = new JSONObject();
            ExtensionsKt.LJ(jSONObject, "ad_count", Integer.valueOf(c21454118qu.LJFF));
            iLynxUpdateDataListener.updateData(jSONObject);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void onHiddenChanged(boolean z) {
        super.onHiddenChanged(z);
        if (z) {
            if (AV()) {
                this.o.sendShowOverEvent();
                return;
            }
            return;
        }
        sendShowEvent();
    }

    /* JADX WARN: Type inference failed for: r1v4, types: [X.18rl, X.18rp] */
    @Override // androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) throws JSONException {
        super.onCreate(bundle);
        if (this.f == null) {
            this.f = InnerVideoAd.inst().getVideoCacheModel(this.g, this.h);
        }
        VideoCacheModel videoCacheModel = this.f;
        if (videoCacheModel != null) {
            this.e = videoCacheModel.getVideoAd();
            this.n = this.f.getVideoListener();
            this.w = this.f.getRewardCompleteListener();
        }
        VideoAd videoAd = this.e;
        if (videoAd == null) {
            ExcitingSdkMonitorUtils.monitorInvaildAdModel(this.g, this.h, "4");
            close();
            return;
        }
        videoAd.getMonitorParams().setDynamicStartCurTime(System.currentTimeMillis());
        this.e.getMonitorParams().setLynxTemplateLoadData(this.M);
        this.f4479O.observeLifecycle(this);
        AdSdkContextProvider adSdkContextProvider = this.f4479O;
        LynxTemplateLoadData lynxTemplateLoadData = this.M;
        if (adSdkContextProvider != null && lynxTemplateLoadData != null && BaseSdkServiceManager.getService$default(adSdkContextProvider, AbstractC20343414c9.class, null, 2, null) == null) {
            final C20353614dn c20353614dn = new C20353614dn(lynxTemplateLoadData.LIZLLL);
            BroadcastJsEventCenter.INSTANCE.getClass();
            BroadcastJsEventCenter.LIZIZ.submit(new ARunnableS377S0100000_41(c20353614dn, 1));
            adSdkContextProvider.registerService(AbstractC20343414c9.class, c20353614dn);
            ?? r1 = new InterfaceC21459818rp(c20353614dn, this) { // from class: X.18rl
                public final C20353614dn LIZ;
                public final Fragment LIZIZ;

                @Override // X.InterfaceC21459818rp
                public final void LIZ(AbstractC21459318rk event) {
                    Intrinsics.checkNotNullParameter(event, "event");
                    this.LIZ.onEvent(event.LIZ, event.LIZ());
                    if ((event instanceof C21454718r0) && this.LIZIZ.isResumed()) {
                        String string = this.LIZIZ.getString(R.string.__res_0x7f1176ab);
                        Intrinsics.checkNotNullExpressionValue(string, "containerFragment.getStr…rd_feedback_report_toast)");
                        C21421718lg.LIZ(1, R.color.__res_0x7f0616f6, 12.0f, string);
                    }
                }

                {
                    Intrinsics.checkNotNullParameter(c20353614dn, "jsEventReceiver");
                    Intrinsics.checkNotNullParameter(this, "containerFragment");
                    this.LIZ = c20353614dn;
                    this.LIZIZ = this;
                }
            };
            this.K = r1;
            C21458518rc c21458518rc = C21458518rc.LIZ;
            C21458518rc.LIZ(r1);
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ExcitingVideoDynamicAdFragment onCreate(): ");
        sb.append(hashCode());
        RewardLogUtils.aLogInfo(StringBuilderCache.release(sb));
    }

    public final void xV(TemplateDataInfo templateDataInfo) {
        Map<String, ComponentInfo> components;
        if (!ExtensionsKt.isMainThread()) {
            BDARExecutors.INSTANCE.main().execute(new ARunnableS175S0200000_44(this, templateDataInfo, 33));
            return;
        }
        this.r.set(false);
        this.q.set(false);
        VideoAd videoAd = this.e;
        if (videoAd != null) {
            videoAd.getMonitorParams().setDynamicRenderBeginCurTime(System.currentTimeMillis());
        }
        ILynxViewCreator iLynxViewCreator = (ILynxViewCreator) BDAServiceManager.getService(ILynxViewCreator.class);
        if (iLynxViewCreator == null) {
            IFallbackCallBack iFallbackCallBack = this.c;
            if (iFallbackCallBack != null) {
                iFallbackCallBack.onFallback();
            }
            CV("lynxViewCreator is null", false);
            return;
        }
        AdJs2NativeImpl adJs2NativeImpl = new AdJs2NativeImpl(1);
        adJs2NativeImpl.setNotifyStatusListener(new C21463418sP(this));
        adJs2NativeImpl.setSendRewardListener(new C21463618sR(this));
        adJs2NativeImpl.setVideoCacheModel(this.f);
        AdJs2NativeModel.Builder builder = new AdJs2NativeModel.Builder();
        builder.setAdObject(this.f);
        builder.setOnJsEventListener(new RewardAdJsEventListener(this.f, this.u));
        builder.setJs2NativeListener(adJs2NativeImpl);
        builder.setCloseListener(this);
        AdJs2NativeModel adJs2NativeModelBuild = builder.build();
        getLifecycle().addObserver(adJs2NativeImpl);
        this.p = new AdJs2NativeParams(adJs2NativeModelBuild, this.u);
        VideoAd videoAd2 = this.e;
        this.I = new C21467118t0(videoAd2);
        FragmentActivity fragmentActivity = this.d;
        JSONObject adDataToLynx = AdDataToLynxHelper.getAdDataToLynx(videoAd2, this.u, this.M);
        AdJs2NativeParams adJs2NativeParams = this.p;
        ILynxViewCreateStatusListener iLynxViewCreateStatusListener = new ILynxViewCreateStatusListener() { // from class: X.18sK
            @Override // com.ss.android.ad.lynx.api.ILynxViewCreateStatusListener
            public final void onRuntimeReady() {
                C20353614dn c20353614dn;
                this.LIZ.r.set(true);
                this.LIZ.sendShowEvent();
                AdSdkContextProvider adSdkContextProvider = this.LIZ.f4479O;
                AbstractC20343414c9 abstractC20343414c9 = null;
                if (adSdkContextProvider != null) {
                    abstractC20343414c9 = (AbstractC20343414c9) BaseSdkServiceManager.getService$default(adSdkContextProvider, AbstractC20343414c9.class, null, 2, null);
                }
                if ((abstractC20343414c9 instanceof C20353614dn) && (c20353614dn = (C20353614dn) abstractC20343414c9) != null) {
                    c20353614dn.LIZLLL.set(true);
                    c20353614dn.LIZIZ();
                }
            }

            @Override // com.ss.android.ad.lynx.api.ILynxViewCreateStatusListener
            public final void onSuccess(LynxRootViewModel lynxRootViewModel) throws JSONException {
                int feedbackChangedTimes;
                C20353614dn c20353614dn;
                ILynxEventListener iLynxEventListener;
                VideoCacheModel videoCacheModel;
                VideoCacheModel videoCacheModel2;
                FrameLayout rootView = lynxRootViewModel.getRootView();
                boolean z = false;
                if (rootView == null) {
                    IFallbackCallBack iFallbackCallBack2 = this.LIZ.c;
                    if (iFallbackCallBack2 != null) {
                        iFallbackCallBack2.onFallback();
                    }
                    this.LIZ.CV("lynx root view is null", false);
                    return;
                }
                if (BDAServiceManager.getService(IFloatingListener.class) != null) {
                    ((IFloatingListener) BDAServiceManager.getService(IFloatingListener.class)).openLynxDebugTool(rootView);
                }
                VideoAd videoAd3 = this.LIZ.e;
                if (videoAd3 != null && videoAd3.getMonitorParams() != null) {
                    this.LIZ.e.getMonitorParams().setLynxStatus(4);
                }
                this.LIZ.k.addView(rootView, -1, -1);
                this.LIZ.x = lynxRootViewModel.getLynxEventListener();
                C21462818sJ c21462818sJ = this.LIZ;
                if ((c21462818sJ.e instanceof LiveAd) && (videoCacheModel2 = c21462818sJ.f) != null) {
                    C21462818sJ c21462818sJ2 = this.LIZ;
                    videoCacheModel2.setLiveAdManager(new C21482718vW((LiveAd) c21462818sJ2.e, c21462818sJ2.x));
                }
                C21462818sJ c21462818sJ3 = this.LIZ;
                c21462818sJ3.o = new AdNative2JsModule(c21462818sJ3.x);
                this.LIZ.q.set(true);
                this.LIZ.sendShowEvent();
                ExcitingAdParamsModel excitingAdParamsModel = this.LIZ.j;
                if (excitingAdParamsModel != null) {
                    feedbackChangedTimes = excitingAdParamsModel.getFeedbackChangedTimes();
                } else {
                    feedbackChangedTimes = 0;
                }
                VideoAd videoAd4 = this.LIZ.e;
                if (videoAd4 != null && videoAd4.getSdkAbTestParams() != null && this.LIZ.e.getSdkAbTestParams().LJIIIIZZ()) {
                    z = true;
                }
                C21455118r4.LIZ = feedbackChangedTimes;
                C21455118r4.LIZIZ = z;
                VideoAd videoAd5 = this.LIZ.e;
                if (videoAd5 != null && "app".equals(videoAd5.getType())) {
                    C21462818sJ c21462818sJ4 = this.LIZ;
                    c21462818sJ4.s = new AdNative2JsModule.DynamicAdDownloadStatus(c21462818sJ4.x);
                    this.LIZ.uV();
                }
                VideoAd videoAd6 = this.LIZ.e;
                if (videoAd6 != null) {
                    videoAd6.getMonitorParams().setDynamicRenderSuccessCurTime(System.currentTimeMillis());
                }
                ExcitingSdkMonitorUtils.monitorLynxRenderTime(this.LIZ.e, 1);
                if (FlavorUtils.isToutiao()) {
                    VideoAd videoAd7 = this.LIZ.e;
                    if ((videoAd7 instanceof LiveAd) && ((LiveAd) videoAd7).isDirectLive()) {
                        this.LIZ.vV(10, 1000L);
                    }
                }
                AbstractC20343414c9 abstractC20343414c9 = null;
                this.LIZ.CV(null, true);
                C21462818sJ c21462818sJ5 = this.LIZ;
                IRewardCompleteListener iRewardCompleteListener = c21462818sJ5.w;
                if (iRewardCompleteListener != null && (videoCacheModel = c21462818sJ5.f) != null) {
                    iRewardCompleteListener.onShow(videoCacheModel.getShowTimes(), this.LIZ.f.getShowTimesWithoutChangeAd());
                }
                BDARExecutors.INSTANCE.background().execute(new ARunnableS47S0101000_44(this.LIZ.e, 1, 5));
                AdSdkContextProvider adSdkContextProvider = this.LIZ.f4479O;
                if (adSdkContextProvider != null) {
                    abstractC20343414c9 = (AbstractC20343414c9) BaseSdkServiceManager.getService$default(adSdkContextProvider, AbstractC20343414c9.class, null, 2, null);
                }
                if ((abstractC20343414c9 instanceof C20353614dn) && (c20353614dn = (C20353614dn) abstractC20343414c9) != null && (iLynxEventListener = this.LIZ.x) != null) {
                    c20353614dn.LIZIZ = iLynxEventListener;
                    c20353614dn.LJ.set(true);
                    c20353614dn.LIZIZ();
                }
                RewardLogUtils.aLogInfo("ExcitingVideoDynamicAdFragment load lynx success");
            }

            @Override // com.ss.android.ad.lynx.api.ILynxViewCreateStatusListener
            public final void onReceivedError(int i, String str) throws JSONException {
                VideoAd videoAd3 = this.LIZ.e;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("errorCode = ");
                sb.append(i);
                sb.append(", msg = ");
                sb.append(str);
                ExcitingSdkMonitorUtils.monitorLynxRenderError(videoAd3, i, StringBuilderCache.release(sb), 1);
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("ExcitingVideoDynamicAdFragment load lynx onReceivedError(), errorCode = ");
                sb2.append(i);
                sb2.append(", info = ");
                sb2.append(str);
                RewardLogUtils.aLogInfo(StringBuilderCache.release(sb2));
            }

            @Override // com.ss.android.ad.lynx.api.ILynxViewCreateStatusListener
            public final void onFail(ViewCreateStatusCode viewCreateStatusCode, String str) throws JSONException {
                IFallbackCallBack iFallbackCallBack2 = this.LIZ.c;
                if (iFallbackCallBack2 != null) {
                    iFallbackCallBack2.onFallback();
                }
                VideoAd videoAd3 = this.LIZ.e;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("viewCreateStatusCode = ");
                sb.append(viewCreateStatusCode);
                sb.append(", msg = ");
                sb.append(str);
                ExcitingSdkMonitorUtils.monitorLynxRenderError(videoAd3, 0, StringBuilderCache.release(sb), 1);
                C21462818sJ c21462818sJ = this.LIZ;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("lynx view create failed: viewCreateStatusCode = ");
                sb2.append(viewCreateStatusCode);
                sb2.append(", msg = ");
                sb2.append(str);
                c21462818sJ.CV(StringBuilderCache.release(sb2), false);
                C21462818sJ c21462818sJ2 = this.LIZ;
                VideoAd videoAd4 = c21462818sJ2.e;
                int i = c21462818sJ2.A;
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("viewCreateStatusCode = ");
                sb3.append(viewCreateStatusCode);
                sb3.append(", msg = ");
                sb3.append(str);
                ExcitingSdkMonitorUtils.monitorLoadTemplateError(videoAd4, i, 0, StringBuilderCache.release(sb3), 1);
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append("ExcitingVideoDynamicAdFragment load lynx fail, errorMsg = ");
                sb4.append(str);
                RewardLogUtils.aLogInfo(StringBuilderCache.release(sb4));
            }
        };
        C21463818sT c21463818sT = new C21463818sT(this);
        C21467118t0 c21467118t0 = this.I;
        VideoAd videoAd3 = this.e;
        if (videoAd3 != null && videoAd3.getAdMeta() != null) {
            components = this.e.getAdMeta().getComponents();
        } else {
            components = null;
        }
        iLynxViewCreator.createView(fragmentActivity, templateDataInfo, adDataToLynx, adJs2NativeParams, iLynxViewCreateStatusListener, c21463818sT, c21467118t0, components, AdLynxConfig.Companion.create(getContext(), this.e), this, this.f4479O);
    }

    public final void CV(String str, boolean z) throws JSONException {
        if (this.z) {
            return;
        }
        this.z = true;
        ExcitingSdkMonitorUtils.monitorDynamicFallback(this.e, z, 0, str, 1);
    }

    public final void setParamsModel(ExcitingAdParamsModel excitingAdParamsModel, VideoCacheModel videoCacheModel) {
        this.j = excitingAdParamsModel;
        this.f = videoCacheModel;
        if (excitingAdParamsModel != null) {
            this.g = excitingAdParamsModel.getAdFrom();
            this.h = this.j.getCreatorId();
        }
    }

    public final void FV(int i, int i2) throws JSONException {
        VideoAd videoAd = this.e;
        if (videoAd != null && videoAd.dispatchReward()) {
            this.e.setDispatchReward(false);
            AdLog.Log log = AdLog.get(this.e);
            log.tag("detail_ad");
            log.label("receive_award");
            log.adExtraData(this.H);
            int showTimesWithoutChangeAd = 1;
            log.isDynamicStyle(true);
            ExcitingAdParamsModel excitingAdParamsModel = this.j;
            if (excitingAdParamsModel != null) {
                com.ss.android.excitingvideo.utils.extensions.ExtensionsKt.appendRewardInfo(log, com.ss.android.excitingvideo.utils.extensions.ExtensionsKt.getRewardInfo(excitingAdParamsModel.getRewardInfo()));
            }
            log.sendV1(this.d);
            VideoAd videoAd2 = this.e;
            VideoCacheModel videoCacheModel = this.f;
            if (videoCacheModel != null) {
                showTimesWithoutChangeAd = videoCacheModel.getShowTimesWithoutChangeAd();
            }
            ExcitingSdkMonitorUtils.monitorReceiveAward(videoAd2, i, i2, showTimesWithoutChangeAd, C21433018nV.LIZ(this.f, this.G));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v10, types: [X.18sc] */
    @Override // androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) throws JSONException {
        FragmentActivity fragmentActivity;
        super.onViewCreated(view, bundle);
        RewardLogUtils.aLogInfo("ExcitingVideoDynamicAdFragment begin extraData");
        if (this.e == null && (fragmentActivity = this.d) != null) {
            fragmentActivity.finish();
        }
        RewardLogUtils.aLogInfo("ExcitingVideoDynamicAdFragment begin readTemplateAndInflate");
        VideoAd videoAd = this.e;
        if (videoAd != null && videoAd.getTemplateReadTask() != null) {
            this.e.getTemplateReadTask().executeAsync(new ITemplateReadCallback() { // from class: X.18sZ
                @Override // com.bytedance.android.ad.rewarded.api.ITemplateReadCallback
                public final void onFail() throws JSONException {
                    RewardLogUtils.aLogInfo("ExcitingVideoDynamicAdFragment read template onFail()");
                    ExcitingSdkMonitorUtils.monitorLynxTemplateLoadTime(this.LIZ.e, false, 1);
                    this.LIZ.CV("read template fail", false);
                    IFallbackCallBack iFallbackCallBack = this.LIZ.c;
                    if (iFallbackCallBack != null) {
                        iFallbackCallBack.onFallback();
                    }
                }

                @Override // com.bytedance.android.ad.rewarded.api.ITemplateReadCallback
                public final void onSuccess(TemplateDataInfo templateDataInfo) throws JSONException {
                    RewardLogUtils.aLogInfo("ExcitingVideoDynamicAdFragment read template success()");
                    this.LIZ.A = templateDataInfo.getSource();
                    this.LIZ.xV(templateDataInfo);
                    ExcitingSdkMonitorUtils.monitorLynxTemplateLoadTime(this.LIZ.e, true, 1);
                }
            }, this);
        } else {
            IFallbackCallBack iFallbackCallBack = this.c;
            if (iFallbackCallBack != null) {
                iFallbackCallBack.onFallback();
            }
            CV("style_info is null", false);
        }
        InterfaceC1541820q7F interfaceC1541820q7F = (InterfaceC1541820q7F) BDASdkServiceManager.LIZ(InterfaceC1541820q7F.class);
        if (interfaceC1541820q7F != 0) {
            BDARSettingsManager bDARSettingsManager = BDARSettingsManager.INSTANCE;
            if (bDARSettingsManager.getSettings() != null && bDARSettingsManager.getSettings().LJIJ()) {
                interfaceC1541820q7F.LIZ(this, new C0HDU() { // from class: X.18sc
                    @Override // X.C0HDU
                    public final void LIZ() {
                        VideoAd videoAd2 = this.LIZ.e;
                        if (videoAd2 != null) {
                            AdLog.Log log = AdLog.get(videoAd2);
                            log.event("screenshot_monitor");
                            log.tag("anti_cheat");
                            log.refer("reward_ad");
                            log.sendV3(null, true);
                        }
                    }
                });
            }
        }
    }

    public final void vV(final int i, final long j) throws JSONException {
        ILiveService iLiveService = (ILiveService) BDAServiceManager.getService(ILiveService.class);
        if (iLiveService != null && i > 0) {
            if (iLiveService.isLiveAvailable()) {
                this.o.sendPluginStatusEvent("ad_live", ProfileManager.VERSION);
                ExcitingSdkMonitorUtils.monitorLogInfo(this.e, 14, "", null, 1);
                return;
            } else {
                C0IRA c0ira = this.f4478J;
                if (c0ira == null) {
                    return;
                }
                c0ira.postDelayed(new Runnable() { // from class: X.18sm
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() throws JSONException {
                        this.c.vV(i - 1, j);
                    }
                }, j);
                return;
            }
        }
        this.o.sendPluginStatusEvent("ad_live", "0");
        ExcitingSdkMonitorUtils.monitorLogInfo(this.e, 15, "checkLiveNotAvailable", null, 1);
    }

    public final void zV(int i, int i2, int i3) {
        int i4;
        if (this.L) {
            return;
        }
        int i5 = 1;
        this.L = true;
        ExcitingVideoListener excitingVideoListener = this.n;
        if (excitingVideoListener != null) {
            excitingVideoListener.onComplete(i, i2, i3);
        }
        if (this.w != null) {
            if (BV()) {
                if (i >= i2) {
                    i4 = 4;
                } else {
                    i4 = 3;
                }
                IRewardCompleteListener.RewardCompleteParams rewardCompleteParamsBuildNextRewardParams = IRewardCompleteListener.buildNextRewardParams(i, i2, this.v, 1000, this.f);
                C21457218rP c21457218rP = new C21457218rP(0);
                rewardCompleteParamsBuildNextRewardParams.getClass();
                rewardCompleteParamsBuildNextRewardParams.LJ = c21457218rP;
                rewardCompleteParamsBuildNextRewardParams.LIZJ = C21433018nV.LIZ(this.f, this.G);
                this.w.onRewardComplete(i4, rewardCompleteParamsBuildNextRewardParams);
                return;
            }
            if (i >= i2) {
                i5 = 2;
            }
            IRewardCompleteListener.RewardCompleteParams rewardCompleteParams = new IRewardCompleteListener.RewardCompleteParams(i, i2);
            rewardCompleteParams.LJ = new C21457218rP(0);
            this.f.getShowTimes();
            rewardCompleteParams.LJFF = this.f.getShowTimesWithoutChangeAd();
            rewardCompleteParams.LIZJ = C21433018nV.LIZ(this.f, this.G);
            this.w.onRewardComplete(i5, rewardCompleteParams);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:73:0x0142  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0146  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0136 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:83:0x00ea A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    @Override // androidx.fragment.app.Fragment
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final android.view.View onCreateView(android.view.LayoutInflater r18, android.view.ViewGroup r19, android.os.Bundle r20) {
        /*
            Method dump skipped, instructions count: 328
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C21462818sJ.onCreateView(android.view.LayoutInflater, android.view.ViewGroup, android.os.Bundle):android.view.View");
    }
}
