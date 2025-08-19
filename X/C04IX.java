package X;

import Y.AObjectS64S0200000_2;
import Y.ARunnableS144S0200000_2;
import Y.AUListenerS190S0100000_2;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.app.Activity;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Build;
import android.os.SystemClock;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.screen.FoldScreenUtils;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.platformplayer.LivePlatformPlayerManager;
import com.bytedance.android.live.platformplayer.layout.ILivePlayerPosition;
import com.bytedance.android.live.platformplayer.widget.ILivePlayerWidget;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.room.RoomSession;
import com.bytedance.android.livesdk.floatview.PipFloatDialog;
import com.bytedance.android.livesdk.padutils.PadConfigUtils;
import com.bytedance.android.livesdk.room.data.LiveContext;
import com.bytedance.android.livesdk.room.state.ContainerLifecycle;
import com.bytedance.android.livesdk.utils.OrientationUtils;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.lancet.JatoBoostLancet;
import com.ss.android.ugc.aweme.simradar.lancet.AudioManagerLancet;
import com.ss.android.ugc.aweme.simradar.lancet.LocationManagerLancet;
import com.ss.android.ugc.aweme.video.experiment.PlayerJatoHelper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;
import com.xiaomi.mipush.sdk.MiPushMessage;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.04IX, reason: invalid class name */
/* loaded from: classes23.dex */
public final class C04IX extends AbstractC1132304Og<LiveContext> implements C04LC {
    public C913940ZmX b;
    public C907910Zco c;
    public C1116504Ie d;
    public boolean e;
    public boolean f;
    public C04IW g;

    @Override // X.C04Q5
    public final LiveContext LIZIZ() {
        return null;
    }

    @Override // X.InterfaceC1445020nb7
    public final /* synthetic */ void qh1() {
    }

    @Override // X.AbstractC1132304Og
    public final void LJIIIZ(C1116204Ib c1116204Ib) {
        if (c1116204Ib.LJIIZILJ != null) {
            c1116204Ib.LJ("data_interact_audience_video_translation", new AObjectS64S0200000_2(c1116204Ib, this, 8));
        }
    }

    @Override // X.AbstractC1132304Og
    public final void LJIIJJI(C1116204Ib c1116204Ib) {
        this.d = C04IU.LJFF(c1116204Ib);
        this.g = C04IU.LIZJ(c1116204Ib);
        c1116204Ib.LIZJ(C04LC.class, this);
    }

    @Override // X.C04LC
    public final void au(C1116204Ib c1116204Ib) {
        c1116204Ib.LJIILLIIL.postDelayed(new ARunnableS144S0200000_2(this, c1116204Ib, 6), 200L);
        if (this.f) {
            LJIILLIIL(c1116204Ib, Boolean.TRUE);
        }
    }

    /* JADX WARN: Type inference failed for: r4v1, types: [X.0Zco, android.content.BroadcastReceiver] */
    @Override // X.AbstractC1132304Og
    public final void LJI(C1116204Ib c1116204Ib, C04JK c04jk) {
        this.b = new C913940ZmX(0, MiPushMessage.KEY_CONTENT, "", null);
        ?? r4 = new BroadcastReceiver() { // from class: X.0Zco
            public AsyncContext _async_context;

            @Override // android.content.BroadcastReceiver
            public final void onReceive(Context context, Intent intent) {
                boolean zReplay = CallbackContextCarrier.replay(this._async_context);
                try {
                    LIZ(intent);
                } finally {
                    CallbackContextCarrier.restore(zReplay);
                }
            }

            public final void LIZ(Intent intent) {
                AudioManagerLancet.dealWithVolumeChangedActionReceive(intent);
                LocationManagerLancet.dealWithLocationEnableChanged(intent);
                if (!AppMonitor.INSTANCE.isAppBackground()) {
                    if (intent != null) {
                        if (!JatoBoostLancet.ignoreActionList.contains(intent.getAction()) && JatoBoostLancet.isEnable("onBroadcastReceiverReceive")) {
                            PlayerJatoHelper.onReceiverReceive();
                        }
                    } else {
                        return;
                    }
                } else if (intent == null) {
                    return;
                }
                if ("media_control".equals(intent.getAction())) {
                    int intExtra = intent.getIntExtra("control_type", 0);
                    ILivePlayerClient currentClient = LivePlatformPlayerManager.getCurrentClient();
                    try {
                        if (intExtra != 1) {
                            if (intExtra == 2 && currentClient != null) {
                                currentClient.unmute("VideoFloatWindowBusiness.onReceive");
                                return;
                            }
                            return;
                        }
                        if (currentClient != null) {
                            currentClient.mute("VideoFloatWindowBusiness.onReceive");
                        }
                        this.LIZ.b.LJIIIIZZ(null, null);
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.b.a.li.ch.new2.bu.com21.r.vid76.VideoFloatWindowBusiness$1", "com_bytedance_android_livesdk_chatroom_newcontainer_business_community_room_videofloat_VideoFloatWindowBusiness$1__onReceive$___twin___", "java/lang/Exception", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    }
                }
            }
        };
        this.c = r4;
        Context context = c1116204Ib.LJIIJ;
        if (context != null) {
            try {
                if (Build.VERSION.SDK_INT >= 34) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ReceiverLeakOptLancet_registerReceiver_com_bytedance_sysoptimizer_ReceiverRegisterLancet_registerReceiver(context, r4, new IntentFilter("media_control"), 4);
                } else {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ReceiverTarget34Lancet_registerReceiver_com_ss_android_ugc_aweme_lancet_ReceiverLeakOptLancet_registerReceiver_com_bytedance_sysoptimizer_ReceiverRegisterLancet_registerReceiver(context, r4, new IntentFilter("media_control"));
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.li.ch.new2.bu.com21.r.vid76.vid77", "rocon4fin1", "java/lang/Exception", ProfileManager.VERSION);
                ALogger.e("VideoFloatWindowBusiness", e);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0059  */
    @Override // X.AbstractC1132304Og
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJII(X.C1116204Ib r7, X.C04JD r8) {
        /*
            r6 = this;
            com.bytedance.android.livesdk.room.state.RoomDataType r1 = r8.LIZIZ
            com.bytedance.android.livesdk.room.state.RoomDataType r0 = com.bytedance.android.livesdk.room.state.RoomDataType.ALL_ROOM
            if (r1 != r0) goto L53
            X.04LS r0 = X.C04LS.LIZ
            java.lang.Object r0 = r0.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            java.lang.String r3 = "enter room"
            if (r0 == 0) goto L59
            java.lang.Class<com.bytedance.android.live.liveinteract.api.IInteractService> r0 = com.bytedance.android.live.liveinteract.api.IInteractService.class
            com.bytedance.android.live.base.IService r0 = com.bytedance.android.live.utility.ServiceManager.getService(r0)
            com.bytedance.android.live.liveinteract.api.IInteractService r0 = (com.bytedance.android.live.liveinteract.api.IInteractService) r0
            X.04NE r0 = r0.getInteractFloatWindowService()
            if (r0 == 0) goto L59
            java.lang.Class<com.bytedance.android.live.liveinteract.api.IInteractService> r0 = com.bytedance.android.live.liveinteract.api.IInteractService.class
            com.bytedance.android.live.base.IService r0 = com.bytedance.android.live.utility.ServiceManager.getService(r0)
            com.bytedance.android.live.liveinteract.api.IInteractService r0 = (com.bytedance.android.live.liveinteract.api.IInteractService) r0
            X.04NE r0 = r0.getInteractFloatWindowService()
            r0.getClass()
            java.lang.String r0 = com.bytedance.android.live.liveinteract.floatwindow.onlinewindow.LinkmicOnlineFloatWindowManager.W
            com.bytedance.android.live.liveinteract.floatwindow.onlinewindow.LinkmicOnlineFloatWindowManager r0 = X.C04OI.LIZ()
            long r4 = r0.LLJILLL()
            com.bytedance.android.livesdkapi.depend.model.live.Room r0 = r7.LJIJ
            long r1 = r0.getId()
            int r0 = (r4 > r1 ? 1 : (r4 == r1 ? 0 : -1))
            if (r0 == 0) goto L59
            java.util.List<kotlin.Pair<com.bytedance.android.livesdkapi.floatview.IInnerFloatWindowSceneInterceptor, java.lang.Integer>> r0 = X.C914140Zmr.LIZ
            com.bytedance.android.livesdkapi.depend.model.live.Room r0 = r7.LJIJ
            long r1 = r0.getId()
            r0 = 1
            X.C914140Zmr.LIZIZ(r1, r3, r0)
        L53:
            java.lang.String r0 = "context"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            return
        L59:
            java.util.List<kotlin.Pair<com.bytedance.android.livesdkapi.floatview.IInnerFloatWindowSceneInterceptor, java.lang.Integer>> r0 = X.C914140Zmr.LIZ
            com.bytedance.android.livesdkapi.depend.model.live.Room r0 = r7.LJIJ
            long r1 = r0.getId()
            r0 = 0
            X.C914140Zmr.LIZIZ(r1, r3, r0)
            goto L53
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C04IX.LJII(X.04Ib, X.04JD):void");
    }

    public final void LJIILLIIL(C1116204Ib c1116204Ib, final Boolean bool) {
        ILivePlayerClient iLivePlayerClient;
        final View view;
        RoomSession roomSession = this.g.LIZLLL;
        if ((roomSession.LJIILLIIL == LiveMode.THIRD_PARTY && OrientationUtils.LJ(roomSession.LJII())) || (iLivePlayerClient = this.d.LIZLLL) == null) {
            return;
        }
        final Pair<Integer, Integer> videoSize = iLivePlayerClient.getVideoSize();
        if (videoSize.getFirst().intValue() != 0 && videoSize.getSecond().intValue() != 0) {
            this.d.LIZJ.resizeVideoView(UIUtils.getScreenWidth(c1116204Ib.LJIIJ), "onAudienceStateChange");
            if (this.g.LIZLLL.LJJJJJ > 0 || (view = c1116204Ib.LJII.getView()) == null) {
                return;
            }
            if (view.getWidth() <= 0) {
                TimonTransmit.android_view_View_post(view, new Runnable() { // from class: X.04Jd
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        this.d.LJIILL(bool, view, ((Integer) videoSize.getFirst()).intValue(), ((Integer) videoSize.getSecond()).intValue());
                    }
                });
            } else {
                LJIILL(bool, view, videoSize.getFirst().intValue(), videoSize.getSecond().intValue());
            }
        }
    }

    @Override // X.AbstractC1132304Og
    public final void LIZLLL(C1116204Ib context, ContainerLifecycle containerLifecycle, C1128804Mx c1128804Mx) {
        Context context2;
        Activity activity;
        if (containerLifecycle == ContainerLifecycle.ON_RESUME) {
            this.e = false;
            DataCenter dataCenter = context.LJIIZILJ;
            if (dataCenter != null) {
                Boolean bool = Boolean.FALSE;
                if (((Boolean) dataCenter.get("DATA_PICTURE_MODE", (String) bool)).booleanValue()) {
                    context.LJIIZILJ.lambda$put$1("DATA_PICTURE_MODE", bool);
                }
            }
        }
        if (containerLifecycle == ContainerLifecycle.ON_CONFIGURATION_CHANGED && (c1128804Mx instanceof C04JB) && !((C04JB) c1128804Mx).LIZIZ.booleanValue() && this.f) {
            LJIILLIIL(context, Boolean.TRUE);
        }
        if (containerLifecycle == ContainerLifecycle.ON_PAUSE) {
            this.e = true;
        }
        if (containerLifecycle == ContainerLifecycle.ON_PICTURE_IN_PICTURE_MODE_CHANGED) {
            C1119504Ji c1119504Ji = (C1119504Ji) c1128804Mx;
            if (c1119504Ji.LIZIZ) {
                if (c1119504Ji.LIZ) {
                    ILivePlayerWidget iLivePlayerWidget = this.d.LIZJ;
                    if (iLivePlayerWidget != null && iLivePlayerWidget.isInteracting()) {
                        C04IW c04iw = this.g;
                        if (c04iw.LJIILL == null && (activity = context.LJIIIZ) != null) {
                            c04iw.LJIILL = new PipFloatDialog(activity);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(this.g.LJIILL);
                            ILivePlayerWidget iLivePlayerWidget2 = this.d.LIZJ;
                            if (iLivePlayerWidget2 != null && iLivePlayerWidget2.isInteracting()) {
                                this.g.LJIILL.addLinkVideoView();
                            } else {
                                this.g.LJIILL.addNormalVideoView();
                            }
                            C07F3.LIZLLL().LIZ();
                            View videoView = this.g.LJIILL.getVideoView();
                            if (videoView != null) {
                                ViewGroup.LayoutParams layoutParams = videoView.getLayoutParams();
                                if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
                                    ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                                    marginLayoutParams.topMargin = 0;
                                    marginLayoutParams.rightMargin = 0;
                                    marginLayoutParams.bottomMargin = 0;
                                    marginLayoutParams.leftMargin = 0;
                                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(videoView, layoutParams);
                                    videoView.setTranslationX(0.0f);
                                }
                            }
                        }
                    }
                    this.b.LJIIIZ(true, null, null);
                    C913940ZmX c913940ZmX = this.b;
                    c913940ZmX.getClass();
                    c913940ZmX.LIZ = SystemClock.elapsedRealtime();
                } else {
                    Activity activity2 = context.LJIIIZ;
                    if (Build.VERSION.SDK_INT < 24 || activity2 == null || !activity2.isInPictureInPictureMode()) {
                        this.b.LJFF(null, null);
                        if (this.e) {
                            this.b.LJIIJJI(false, null, null);
                            activity2.finishAndRemoveTask();
                        } else {
                            this.b.LJIIJ(null, null);
                            au(context);
                        }
                    }
                }
            }
        }
        if (containerLifecycle == ContainerLifecycle.ON_DESTROY && (context2 = context.LJIIJ) != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ReceiverLeakOptLancet_unregisterReceiver_com_bytedance_sysoptimizer_ReceiverRegisterLancet_unregisterReceiver(context2, this.c);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.li.ch.new2.bu.com21.r.vid76.vid77", "con4sta1cha1", "java/lang/Exception", ProfileManager.VERSION);
                ALogger.e("VideoFloatWindowBusiness", "unregisterReceiver error", e);
            }
        }
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public final void LJIILL(Boolean bool, View view, int i, int i2) {
        if (view != null && view.getWidth() > 0 && view.getHeight() > 0 && i > 0 && i2 > 0) {
            float fLJJIFFI = C1621630sBy.LJJIFFI();
            float fLJJ = C1621630sBy.LJJ();
            float f = i;
            float f2 = fLJJIFFI / f;
            float f3 = i2;
            float f4 = fLJJ / f3;
            if (f2 <= f4) {
                f2 = f4;
            }
            float f5 = ((f * f2) - fLJJIFFI) / 2.0f;
            float f6 = ((f2 * f3) - fLJJ) / 2.0f;
            if (bool.booleanValue()) {
                int linkMode = ((IInteractService) ServiceManager.getService(IInteractService.class)).getLinkMode();
                if (!C270180Abd.LIZ(linkMode, 4) && !C270180Abd.LIZ(linkMode, 64) && !C270180Abd.LIZ(linkMode, 128)) {
                    if ((PadConfigUtils.LIZJ() || FoldScreenUtils.LJ()) && C1621630sBy.LJJIFFI() > C1621630sBy.LJJ()) {
                        f6 = (((fLJJIFFI / f3) * f3) - fLJJIFFI) / 2.0f;
                    }
                    ILivePlayerPosition playerPosition = this.d.LIZJ.getPlayerPosition();
                    if (playerPosition == null) {
                        ObjectAnimator.ofFloat(this.d.LIZJ.getPlayerView().getRenderView().getSelfView(), "translationX", 0.0f, -f5).setDuration(800L).start();
                        ObjectAnimator.ofFloat(this.d.LIZJ.getPlayerView().getRenderView().getSelfView(), "translationY", 0.0f, -f6).setDuration(800L).start();
                        return;
                    }
                    ValueAnimator duration = ValueAnimator.ofFloat(0.0f, -f5).setDuration(800L);
                    duration.addUpdateListener(new AUListenerS190S0100000_2(playerPosition, 46));
                    duration.start();
                    ValueAnimator duration2 = ValueAnimator.ofFloat(0.0f, -f6).setDuration(800L);
                    duration2.addUpdateListener(new AUListenerS190S0100000_2(playerPosition, 47));
                    duration2.start();
                    return;
                }
                return;
            }
            float translationX = this.d.LIZJ.getPlayerView().getTranslationX();
            if (this.d.LIZJ.getPlayerView().getRenderView() instanceof View) {
                translationX = ((View) this.d.LIZJ.getPlayerView().getRenderView()).getTranslationX();
            }
            if (translationX != 0.0f) {
                ILivePlayerPosition playerPosition2 = this.d.LIZJ.getPlayerPosition();
                if (playerPosition2 == null) {
                    ObjectAnimator.ofFloat(this.d.LIZJ.getPlayerView().getRenderView().getSelfView(), "translationX", translationX, 0.0f).setDuration(800L).start();
                } else {
                    ValueAnimator duration3 = ValueAnimator.ofFloat(translationX, 0.0f).setDuration(800L);
                    duration3.addUpdateListener(new AUListenerS190S0100000_2(playerPosition2, 48));
                    duration3.start();
                }
            }
            float translationY = this.d.LIZJ.getPlayerView().getTranslationY();
            if (this.d.LIZJ.getPlayerView().getRenderView() instanceof View) {
                translationY = ((View) this.d.LIZJ.getPlayerView().getRenderView()).getTranslationY();
            }
            if (translationY == 0.0f) {
                return;
            }
            ILivePlayerPosition playerPosition3 = this.d.LIZJ.getPlayerPosition();
            if (playerPosition3 == null) {
                ObjectAnimator.ofFloat(this.d.LIZJ.getPlayerView().getRenderView().getSelfView(), "translationY", translationY, 0.0f).setDuration(800L).start();
                return;
            }
            ValueAnimator duration4 = ValueAnimator.ofFloat(translationY, 0.0f).setDuration(800L);
            duration4.addUpdateListener(new AUListenerS190S0100000_2(playerPosition3, 49));
            duration4.start();
        }
    }
}
