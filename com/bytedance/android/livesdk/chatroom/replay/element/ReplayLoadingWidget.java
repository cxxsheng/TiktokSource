package com.bytedance.android.livesdk.chatroom.replay.element;

import X.AbstractC1711206gF;
import X.AnonymousClass0701;
import X.C06YB;
import X.C06YM;
import X.C071I;
import X.C07F3;
import X.C1621630sBy;
import X.C1637570sbg;
import X.C1704406f9;
import X.C1704906fE;
import X.C1721806hx;
import X.C18348070l;
import X.C18397072i;
import X.C21248617yr;
import X.C945080aal;
import X.InterfaceC1162204Zt;
import X.InterfaceC1669606Yx;
import Y.AConsumerS91S0100000_3;
import Y.AObjectS143S0100000_3;
import Y.AObjectS65S0200000_3;
import Y.AObserverS237S0100000_3;
import android.app.Activity;
import android.content.Context;
import android.content.res.Configuration;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.live.matchroom.MatchRoomLandScapeAnimUtil;
import com.bytedance.android.livesdk.chatroom.replay.view.ReplayErrorView;
import com.bytedance.android.livesdk.chatroom.utils.LiveImageUtils;
import com.bytedance.android.livesdk.chatroom.vs_base.base.ReplayDataContext;
import com.bytedance.android.livesdk.chatroom.vs_base.base.ReplayFragmentScope;
import com.bytedance.android.livesdk.chatroom.vs_base.base.setting.ReplayConfigSettingKeys;
import com.bytedance.android.livesdk.chatroom.vs_base.base.util.ReplayRoomFragmentScopeUtil;
import com.bytedance.android.livesdk.chatroom.vs_base.util.DataCenterExtensionsKt;
import com.bytedance.android.livesdk.chatroom.vs_base.util.UtilityKotlinExtentionsKt;
import com.bytedance.android.livesdk.chatroom.vs_base.view.ReplayLoadingView;
import com.bytedance.android.livesdk.padutils.PadConfigUtils;
import com.bytedance.android.livesdk.utils.OrientationUtils;
import com.bytedance.android.livesdkapi.depend.model.live.episode.Episode;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.ss.android.common.util.NetworkUtils;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import com.ss.android.videoshop.api.IVideoPlayListener;
import com.ss.android.videoshop.api.VideoStateInquirer;
import com.ss.android.videoshop.context.VideoContext;
import com.ss.android.videoshop.entity.PlayEntity;
import com.ss.ttvideoengine.utils.Error;
import defpackage.v2;
import io.reactivex.Observable;
import io.reactivex.disposables.Disposable;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS834S0100000_3;
import kotlin.jvm.internal.ALambdaS887S0100000_3;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public final class ReplayLoadingWidget extends LiveRecyclableWidget {
    public final C071I a;
    public ReplayLoadingView b;
    public ReplayErrorView c;
    public final Lazy d;
    public final C18397072i e;
    public AnonymousClass5 f;
    public final TransmitHandler g;
    public long h;
    public Disposable i;
    public boolean j;

    @Override // com.bytedance.ies.sdk.widgets.Widget
    public final int getLayoutId() {
        return R.layout.__res_0x7f0d40e8;
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onInit(Object[] objArr) {
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    public final boolean isPortrait() {
        Activity activity;
        Context context = this.context;
        if (context instanceof Activity) {
            activity = (Activity) context;
        } else {
            activity = null;
        }
        if (activity == null || GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_OrientationLancet_getRequestedOrientation(activity) != 1) {
            return false;
        }
        return true;
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onUnload() {
        QmiHandler.removeCallbacksAndMessages2(this.g, null);
        VideoContext videoContext = VideoContext.getVideoContext(this.context);
        AnonymousClass5 anonymousClass5 = this.f;
        if (anonymousClass5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("playerListener");
            anonymousClass5 = null;
        }
        videoContext.unregisterVideoPlayListener(anonymousClass5);
        Disposable disposable = this.i;
        if (disposable != null && disposable.isDisposed()) {
            disposable.dispose();
        }
    }

    public final boolean th() {
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtAl1;
        if (this.a.LJIIL) {
            C1704406f9 c1704406f9 = ReplayDataContext.Q;
            DataCenter dataCenter = this.dataCenter;
            c1704406f9.getClass();
            ReplayDataContext replayDataContextLIZIZ = C1704406f9.LIZIZ(dataCenter);
            if (replayDataContextLIZIZ == null || (interfaceC1162204ZtAl1 = replayDataContextLIZIZ.al1()) == null || !interfaceC1162204ZtAl1.getValue().booleanValue()) {
                return false;
            }
        }
        return true;
    }

    public final void wh() {
        Episode episodeLIZ;
        DataCenter dataCenter = this.dataCenter;
        if (dataCenter != null && (episodeLIZ = DataCenterExtensionsKt.LIZ(dataCenter)) != null && episodeLIZ.isMatchEpisode()) {
            ReplayLoadingView replayLoadingView = this.b;
            if (replayLoadingView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("loadingView");
                replayLoadingView = null;
            }
            replayLoadingView.setLandBackgroundUrl(ReplayConfigSettingKeys.REPLAY_LOADING_BG.getValue());
        }
    }

    public final void Ig() {
        if (this.isViewValid && !NetworkUtils.isNetworkAvailable(this.context)) {
            ReplayErrorView replayErrorView = this.c;
            if (replayErrorView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("errorView");
                replayErrorView = null;
            }
            if (isPortrait()) {
                UtilityKotlinExtentionsKt.LJIIIIZZ(replayErrorView.c);
            } else {
                UtilityKotlinExtentionsKt.LJIIIZ(replayErrorView.c);
            }
            ReplayErrorView replayErrorView2 = this.c;
            if (replayErrorView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("errorView");
                replayErrorView2 = null;
            }
            UtilityKotlinExtentionsKt.LJIIIZ(replayErrorView2);
            ReplayLoadingView replayLoadingView = this.b;
            if (replayLoadingView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("loadingView");
                replayLoadingView = null;
            }
            UtilityKotlinExtentionsKt.LJIIIIZZ(replayLoadingView);
            C1721806hx.LIZ(this.dataCenter).LIZLLL("loading_network_error_show", null, new Object[0]);
        }
    }

    public final void Jg() {
        ReplayErrorView replayErrorView = this.c;
        ReplayErrorView replayErrorView2 = null;
        if (replayErrorView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("errorView");
            replayErrorView = null;
        }
        UtilityKotlinExtentionsKt.LJIIIIZZ(replayErrorView);
        ReplayLoadingView replayLoadingView = this.b;
        if (replayLoadingView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("loadingView");
            replayLoadingView = null;
        }
        UtilityKotlinExtentionsKt.LJIIIIZZ(replayLoadingView);
        ReplayLoadingView replayLoadingView2 = this.b;
        if (replayLoadingView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("loadingView");
            replayLoadingView2 = null;
        }
        replayLoadingView2.setClickable(false);
        QmiHandler.removeCallbacksAndMessages2(this.g, null);
        ReplayLoadingView replayLoadingView3 = this.b;
        if (replayLoadingView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("loadingView");
            replayLoadingView3 = null;
        }
        replayLoadingView3.d.LIZJ();
        ReplayLoadingView replayLoadingView4 = this.b;
        if (replayLoadingView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("loadingView");
            replayLoadingView4 = null;
        }
        UtilityKotlinExtentionsKt.LJII(replayLoadingView4);
        ReplayErrorView replayErrorView3 = this.c;
        if (replayErrorView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("errorView");
        } else {
            replayErrorView2 = replayErrorView3;
        }
        UtilityKotlinExtentionsKt.LJII(replayErrorView2);
    }

    public final void Kg() {
        C06YB c06ybProvideContext;
        boolean z;
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtCl1;
        C06YM c06ymProvideVSPlayerViewControlService;
        InterfaceC1669606Yx interfaceC1669606YxLJ = C1704906fE.LJ();
        if (interfaceC1669606YxLJ != null && (c06ymProvideVSPlayerViewControlService = interfaceC1669606YxLJ.provideVSPlayerViewControlService(this.dataCenter)) != null) {
            c06ybProvideContext = c06ymProvideVSPlayerViewControlService.provideContext();
        } else {
            c06ybProvideContext = null;
        }
        boolean z2 = true;
        if (c06ybProvideContext != null && (interfaceC1162204ZtCl1 = c06ybProvideContext.cl1()) != null && interfaceC1162204ZtCl1.getValue().booleanValue()) {
            z = true;
        } else {
            z = false;
        }
        Boolean value = C07F3.LIZLLL().LIZ.getValue();
        Boolean bool = Boolean.TRUE;
        boolean zAreEqual = Intrinsics.areEqual(value, bool);
        ReplayFragmentScope replayFragmentScope = ReplayRoomFragmentScopeUtil.LIZ;
        AbstractC1711206gF abstractC1711206gFLIZ = ReplayRoomFragmentScopeUtil.LIZ(C18348070l.class);
        if (!z && !zAreEqual) {
            z2 = false;
        }
        ALambdaS887S0100000_3 aLambdaS887S0100000_3 = new ALambdaS887S0100000_3(this, 270);
        abstractC1711206gFLIZ.getClass();
        if (abstractC1711206gFLIZ.LJIIIZ()) {
            aLambdaS887S0100000_3.invoke(bool);
        } else {
            aLambdaS887S0100000_3.invoke(Boolean.valueOf(z2));
        }
    }

    public final void Lg() {
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtCastScreenMode = AnonymousClass0701.LIZIZ().castScreenMode(this.dataCenter);
        if (interfaceC1162204ZtCastScreenMode != null && interfaceC1162204ZtCastScreenMode.getValue().booleanValue()) {
            return;
        }
        ReplayLoadingView replayLoadingView = this.b;
        ReplayLoadingView replayLoadingView2 = null;
        if (replayLoadingView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("loadingView");
            replayLoadingView = null;
        }
        replayLoadingView.setClickable(false);
        xh();
        replayLoadingView.setBackgroundResource(R.color.__res_0x7f0622e6);
        String strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f11b302);
        Intrinsics.checkNotNullExpressionValue(strLJJIII, "getString(...)");
        replayLoadingView.setText(strLJJIII);
        replayLoadingView.LIZ();
        ReplayLoadingView replayLoadingView3 = this.b;
        if (replayLoadingView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("loadingView");
        } else {
            replayLoadingView2 = replayLoadingView3;
        }
        UtilityKotlinExtentionsKt.LJIIIZ(replayLoadingView2);
    }

    public final void uh() {
        VideoContext videoContext;
        if (this.j || (videoContext = VideoContext.getVideoContext(this.context)) == null) {
            return;
        }
        C071I c071i = this.a;
        if (!videoContext.isPlaying() && th() && !c071i.LJIILLIIL) {
            InterfaceC1162204Zt<Boolean> interfaceC1162204ZtCastScreenMode = AnonymousClass0701.LIZIZ().castScreenMode(this.dataCenter);
            if (interfaceC1162204ZtCastScreenMode != null && interfaceC1162204ZtCastScreenMode.getValue().booleanValue()) {
                return;
            }
            ReplayLoadingView replayLoadingView = this.b;
            ReplayLoadingView replayLoadingView2 = null;
            if (replayLoadingView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("loadingView");
                replayLoadingView = null;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(replayLoadingView, new View.OnClickListener() { // from class: X.04ek
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    ViewEventTracker.onViewClick(view);
                    if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                        LIZ(this, view);
                    } else {
                        OperateMonitor.onClick(view, ViewOnClickListenerC1192304ek.class.getName());
                        LIZ(this, view);
                    }
                }

                public static void LIZ(ViewOnClickListenerC1192304ek viewOnClickListenerC1192304ek, View view) {
                    String simpleName;
                    viewOnClickListenerC1192304ek.getClass();
                    try {
                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                            String strLIZ = v2.LIZ();
                            StringBuilder sb = new StringBuilder();
                            sb.append(System.currentTimeMillis());
                            sb.append(",2,");
                            sb.append(viewOnClickListenerC1192304ek.toString());
                            sb.append(',');
                            if (view == null) {
                                simpleName = null;
                            } else {
                                simpleName = view.getClass().getSimpleName();
                            }
                            sb.append(simpleName);
                            sb.append(',');
                            sb.append(strLIZ);
                            C0XNL.LIZJ.LIZ(sb.toString());
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.b.a.li.ch.rep2.el.ReplayLoadingWidget$showLoadingState$1$1", "com_bytedance_android_livesdk_chatroom_replay_element_ReplayLoadingWidget$showLoadingState$1$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
            });
            ReplayLoadingView replayLoadingView3 = this.b;
            if (replayLoadingView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("loadingView");
                replayLoadingView3 = null;
            }
            UtilityKotlinExtentionsKt.LJIIIZ(replayLoadingView3);
            ReplayLoadingView replayLoadingView4 = this.b;
            if (replayLoadingView4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("loadingView");
                replayLoadingView4 = null;
            }
            String strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f11b2b4);
            Intrinsics.checkNotNullExpressionValue(strLJJIII, "getString(...)");
            replayLoadingView4.setText(strLJJIII);
            vh(false);
            ReplayLoadingView replayLoadingView5 = this.b;
            if (replayLoadingView5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("loadingView");
            } else {
                replayLoadingView2 = replayLoadingView5;
            }
            replayLoadingView2.d.LIZIZ();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00ef  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void xh() {
        /*
            Method dump skipped, instructions count: 245
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.chatroom.replay.element.ReplayLoadingWidget.xh():void");
    }

    public ReplayLoadingWidget(C071I session) {
        Intrinsics.checkNotNullParameter(session, "session");
        this.a = session;
        this.d = LazyKt__LazyJVMKt.lazy(new ALambdaS834S0100000_3(this, 126));
        this.e = new C18397072i();
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "ReplayLoadingWidget_<init>_handler");
        this.g = transmitHandler;
    }

    @Override // com.bytedance.ies.sdk.widgets.Widget
    public final void onConfigurationChanged(Configuration newConfig) {
        Intrinsics.checkNotNullParameter(newConfig, "newConfig");
        super.onConfigurationChanged(newConfig);
        vh(false);
        ReplayErrorView replayErrorView = this.c;
        if (replayErrorView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("errorView");
            replayErrorView = null;
        }
        if (isPortrait()) {
            UtilityKotlinExtentionsKt.LJIIIIZZ(replayErrorView.c);
        } else {
            UtilityKotlinExtentionsKt.LJIIIZ(replayErrorView.c);
        }
    }

    public final void vh(boolean z) {
        if (!(!this.a.LJIILJJIL.isEmpty())) {
            ReplayLoadingView replayLoadingView = this.b;
            if (replayLoadingView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("loadingView");
                replayLoadingView = null;
            }
            if (PadConfigUtils.LIZJ()) {
                replayLoadingView.LIZ();
                return;
            }
            if (isPortrait()) {
                replayLoadingView.setBackgroundResource(R.color.__res_0x7f0622bd);
                replayLoadingView.LIZ();
                return;
            }
            replayLoadingView.setBackgroundResource(R.color.transparent);
            String str = replayLoadingView.f;
            if (str != null) {
                LiveImageUtils.LJIIZILJ(replayLoadingView.b, str, R.color.__res_0x7f0622bd);
            }
            UtilityKotlinExtentionsKt.LJIIIZ(replayLoadingView.b);
            if (replayLoadingView.e) {
                return;
            }
            UtilityKotlinExtentionsKt.LJIIIZ(replayLoadingView.c);
            return;
        }
        if (!z || !isPortrait() || this.j) {
            return;
        }
        View view = (View) this.d.getValue();
        if (view != null) {
            UtilityKotlinExtentionsKt.LJIIIZ(view);
        }
        IImageModel iImageModel = (IImageModel) ((FlexModel) C21248617yr.LIZLLL(IImageModel.class));
        iImageModel.setUrls(this.a.LJIILJJIL);
        this.e.LIZ(iImageModel, (FrameLayout) this.d.getValue(), 0, ImageView.ScaleType.CENTER_CROP);
        this.j = true;
    }

    /* JADX WARN: Type inference failed for: r0v16, types: [com.bytedance.android.livesdk.chatroom.replay.element.ReplayLoadingWidget$onLoad$5] */
    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onLoad(Object[] objArr) {
        C06YM c06ymProvideVSPlayerViewControlService;
        C06YB c06ybProvideContext;
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtCl1;
        Observable<Boolean> observableOnValueChanged;
        ReplayLoadingView replayLoadingView = (ReplayLoadingView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.contentView, R.id._458_res_0x7f0ac9bd);
        if (replayLoadingView == null) {
            return;
        }
        this.b = replayLoadingView;
        ReplayErrorView replayErrorView = (ReplayErrorView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.contentView, R.id._45h_res_0x7f0ac9a0);
        if (replayErrorView == null) {
            return;
        }
        this.c = replayErrorView;
        wh();
        DataCenter dataCenter = this.dataCenter;
        if (dataCenter != null) {
            dataCenter.observe("data_vs_episode_data", new AObserverS237S0100000_3(this, 5));
        }
        ReplayErrorView replayErrorView2 = this.c;
        ReplayLoadingView replayLoadingView2 = null;
        if (replayErrorView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("errorView");
            replayErrorView2 = null;
        }
        UtilityKotlinExtentionsKt.LJIIIIZZ(replayErrorView2);
        ReplayErrorView replayErrorView3 = this.c;
        if (replayErrorView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("errorView");
            replayErrorView3 = null;
        }
        replayErrorView3.setRetryListener(new ALambdaS834S0100000_3(this, 125));
        DataCenter dataCenter2 = this.dataCenter;
        if (dataCenter2 != null) {
            dataCenter2.observe("live_render_view_params", new AObserverS237S0100000_3(this, 6));
        }
        xh();
        vh(true);
        if (OrientationUtils.LJIIL()) {
            MatchRoomLandScapeAnimUtil.addOtherContainer$default(MatchRoomLandScapeAnimUtil.LIZ, "player_loading", this.contentView, false, false, false, 28, null);
        }
        ReplayLoadingView replayLoadingView3 = this.b;
        if (replayLoadingView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("loadingView");
            replayLoadingView3 = null;
        }
        replayLoadingView3.setTextColor(R.color.__res_0x7f06230f);
        Kg();
        C07F3.LIZLLL().LIZ.observe(this, new AObjectS143S0100000_3(this, 39));
        InterfaceC1669606Yx interfaceC1669606YxLJ = C1704906fE.LJ();
        if (interfaceC1669606YxLJ != null && (c06ymProvideVSPlayerViewControlService = interfaceC1669606YxLJ.provideVSPlayerViewControlService(this.dataCenter)) != null && (c06ybProvideContext = c06ymProvideVSPlayerViewControlService.provideContext()) != null && (interfaceC1162204ZtCl1 = c06ybProvideContext.cl1()) != null && (observableOnValueChanged = interfaceC1162204ZtCl1.onValueChanged()) != null) {
            observableOnValueChanged.subscribe(new AConsumerS91S0100000_3((Function1) new ALambdaS887S0100000_3(this, 271), 158));
        }
        VideoContext videoContext = VideoContext.getVideoContext(this.context);
        ReplayLoadingView replayLoadingView4 = this.b;
        if (replayLoadingView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("loadingView");
            replayLoadingView4 = null;
        }
        UtilityKotlinExtentionsKt.LJIIIIZZ(replayLoadingView4);
        this.f = new IVideoPlayListener.Stub() { // from class: com.bytedance.android.livesdk.chatroom.replay.element.ReplayLoadingWidget.onLoad.5
            @Override // com.ss.android.videoshop.api.IVideoPlayListener.Stub, com.ss.android.videoshop.api.IVideoEngineStateListener
            public final void onVideoPlay(VideoStateInquirer videoStateInquirer, PlayEntity playEntity) {
                ReplayLoadingWidget.this.Jg();
            }

            @Override // com.ss.android.videoshop.api.IVideoPlayListener.Stub, com.ss.android.videoshop.api.IVideoEngineStateListener
            public final void onBufferEnd(VideoStateInquirer videoStateInquirer, PlayEntity playEntity) {
                super.onBufferEnd(videoStateInquirer, playEntity);
                ReplayLoadingWidget.this.Jg();
            }

            @Override // com.ss.android.videoshop.api.IVideoPlayListener.Stub, com.ss.android.videoshop.api.IVideoEngineStateListener
            public final void onBufferStart(VideoStateInquirer videoStateInquirer, PlayEntity playEntity) {
                super.onBufferStart(videoStateInquirer, playEntity);
                ReplayLoadingWidget.this.Lg();
                final ReplayLoadingWidget replayLoadingWidget = ReplayLoadingWidget.this;
                replayLoadingWidget.g.postDelayed(new Runnable() { // from class: X.072e
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        replayLoadingWidget.Ig();
                    }
                }, 5000L);
            }

            @Override // com.ss.android.videoshop.api.IVideoPlayListener.Stub, com.ss.android.videoshop.api.IVideoEngineStateListener
            public final void onVideoCompleted(VideoStateInquirer videoStateInquirer, PlayEntity playEntity) {
                super.onVideoCompleted(videoStateInquirer, playEntity);
                ReplayLoadingView replayLoadingView5 = ReplayLoadingWidget.this.b;
                if (replayLoadingView5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("loadingView");
                    replayLoadingView5 = null;
                }
                UtilityKotlinExtentionsKt.LJIIIIZZ(replayLoadingView5);
            }

            @Override // com.ss.android.videoshop.api.IVideoPlayListener.Stub, com.ss.android.videoshop.api.IVideoEngineStateListener
            public final void onError(VideoStateInquirer videoStateInquirer, PlayEntity playEntity, Error error) {
                super.onError(videoStateInquirer, playEntity, error);
                ReplayLoadingWidget.this.Ig();
            }

            @Override // com.ss.android.videoshop.api.IVideoPlayListener.Stub, com.ss.android.videoshop.api.IVideoEngineStateListener
            public final void onVideoSeekStart(VideoStateInquirer videoStateInquirer, PlayEntity playEntity, long j) {
                super.onVideoSeekStart(videoStateInquirer, playEntity, j);
                ReplayLoadingView replayLoadingView5 = ReplayLoadingWidget.this.b;
                if (replayLoadingView5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("loadingView");
                    replayLoadingView5 = null;
                }
                if (replayLoadingView5.getVisibility() != 0) {
                    ReplayLoadingWidget.this.h = System.currentTimeMillis();
                }
                ReplayLoadingWidget.this.Lg();
            }

            @Override // com.ss.android.videoshop.api.IVideoPlayListener.Stub, com.ss.android.videoshop.api.IVideoEngineStateListener
            public final void onVideoSeekComplete(VideoStateInquirer videoStateInquirer, PlayEntity playEntity, boolean z) {
                super.onVideoSeekComplete(videoStateInquirer, playEntity, z);
                Disposable disposable = ReplayLoadingWidget.this.i;
                ReplayLoadingView replayLoadingView5 = null;
                if (disposable != null && disposable.isDisposed()) {
                    disposable.dispose();
                }
                long jCurrentTimeMillis = System.currentTimeMillis();
                ReplayLoadingWidget replayLoadingWidget = ReplayLoadingWidget.this;
                long j = 500 - (jCurrentTimeMillis - replayLoadingWidget.h);
                if (j > 0) {
                    Observable observableDelay = Observable.just(this).delay(j, TimeUnit.MILLISECONDS);
                    C1637570sbg c1637570sbg = RxUtil.LIZ;
                    replayLoadingWidget.i = observableDelay.compose(new C945080aal()).subscribe(new AConsumerS91S0100000_3((Function1) new ALambdaS887S0100000_3(ReplayLoadingWidget.this, 272), 158), new AConsumerS91S0100000_3((Function1) new ALambdaS887S0100000_3(ReplayLoadingWidget.this, 273), 158));
                } else {
                    ReplayLoadingView replayLoadingView6 = replayLoadingWidget.b;
                    if (replayLoadingView6 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("loadingView");
                    } else {
                        replayLoadingView5 = replayLoadingView6;
                    }
                    UtilityKotlinExtentionsKt.LJIIIIZZ(replayLoadingView5);
                }
            }

            @Override // com.ss.android.videoshop.api.IVideoPlayListener.Stub, com.ss.android.videoshop.api.IFullScreenChangeListener
            public final void onFullScreen(VideoStateInquirer videoStateInquirer, PlayEntity playEntity, boolean z, int i, boolean z2, boolean z3) {
                super.onFullScreen(videoStateInquirer, playEntity, z, i, z2, z3);
                ReplayLoadingWidget replayLoadingWidget = ReplayLoadingWidget.this;
                replayLoadingWidget.getClass();
                if (z) {
                    MatchRoomLandScapeAnimUtil.addOtherContainer$default(MatchRoomLandScapeAnimUtil.LIZ, "player_loading", replayLoadingWidget.contentView, false, false, false, 28, null);
                }
            }
        };
        this.a.LJIIIZ.LJJ.observe(this, new AObjectS143S0100000_3(this, 40));
        this.a.LJIIIZ.LIZIZ.observe(this, new AObjectS143S0100000_3(this, 41));
        this.a.LJIIIZ.LJFF.observe(this, new AObjectS143S0100000_3(this, 42));
        this.a.LJIIIZ.LJIIIIZZ.observe(this, new AObjectS65S0200000_3(this, videoContext, 4));
        this.a.LJIIIZ.LJIIIZ.observe(this, new AObjectS65S0200000_3(this, videoContext, 3), false);
        ReplayLoadingView replayLoadingView5 = this.b;
        if (replayLoadingView5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("loadingView");
        } else {
            replayLoadingView2 = replayLoadingView5;
        }
        replayLoadingView2.d.LIZJ();
    }
}
