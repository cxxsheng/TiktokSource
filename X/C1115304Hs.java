package X;

import O.O;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.app.Activity;
import android.graphics.Rect;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.SurfaceView;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.link.ILinkServiceExternal;
import com.bytedance.android.live.livepullstream.api.IPullStreamService;
import com.bytedance.android.live.platformplayer.LivePlatformPlayerManager;
import com.bytedance.android.live.platformplayer.api.ILivePlatformPlayer;
import com.bytedance.android.live.platformplayer.service.ILivePlatformPlayerService;
import com.bytedance.android.live.platformplayer.utils.RoomBaseSessionExtKt;
import com.bytedance.android.live.platformplayer.widget.ILivePlayerWidget;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.business.IHostBusiness;
import com.bytedance.android.livesdk.chatroom.room.RoomSession;
import com.bytedance.android.livesdk.chatroom.viewmodel.UserRoomActionContext;
import com.bytedance.android.livesdk.chatroom.widget.RevFeedViewHandleWidget;
import com.bytedance.android.livesdk.floatview.NewVideoInnerFloatManager;
import com.bytedance.android.livesdk.ktvapi.IKtvService;
import com.bytedance.android.livesdk.room.api.IRoomEngine;
import com.bytedance.android.livesdk.room.data.EndReason;
import com.bytedance.android.livesdkapi.depend.live.LiveRoomState;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.roomplayer.AbsLivePlayerView;
import com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import kotlin.Pair;
import org.greenrobot.eventbus.EventBus;
import org.json.JSONObject;

/* renamed from: X.04Hs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes23.dex */
public final class C1115304Hs implements C04JH {
    public final C04IW a;
    public final C1116504Ie b;
    public final C1116204Ib c;
    public C659660PnN d;
    public C910600Zh9 g;
    public Boolean e = Boolean.FALSE;
    public boolean f = false;
    public final InterfaceC278830Apa h = ((IHostBusiness) ServiceManager.getService(IHostBusiness.class)).getLiveMinimizeService();

    @Override // X.InterfaceC1445020nb7
    public final /* synthetic */ void qh1() {
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.04J9] */
    @Override // X.C04JH
    public final C04J9 Fm() {
        return new InterfaceC1163104a2() { // from class: X.04J9
            @Override // X.InterfaceC1163104a2
            public final int LIZLLL() {
                return this.LIZ.a.LIZLLL.LJJJJJ;
            }

            @Override // X.InterfaceC1163104a2
            public final Rect LIZJ() {
                Rect rect = new Rect();
                this.LIZ.b.LIZJ.getPlayerView().getRenderView().getSelfView().getGlobalVisibleRect(rect);
                return rect;
            }

            @Override // X.InterfaceC1163104a2
            public final Rect LIZ() {
                if (this.LIZ.c.LJII.getView() != null && GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.LIZ.c.LJII.getView(), R.id.hkp) != null) {
                    Rect rect = new Rect();
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.LIZ.c.LJII.getView(), R.id.hkp).getGlobalVisibleRect(rect);
                    return rect;
                }
                return null;
            }

            @Override // X.InterfaceC1163104a2
            public final Pair<Integer, Integer> LIZIZ() {
                View selfView = this.LIZ.b.LIZJ.getPlayerView().getRenderView().getSelfView();
                return new Pair<>(Integer.valueOf(selfView.getWidth()), Integer.valueOf(selfView.getHeight()));
            }

            @Override // X.InterfaceC1163104a2
            public final Rect LJ() {
                ILivePlayerClient iLivePlayerClient = this.LIZ.b.LIZLLL;
                if (iLivePlayerClient != null && iLivePlayerClient.extraRenderController() != null && this.LIZ.b.LIZLLL.extraRenderController().LIZJ() != null) {
                    Rect rect = new Rect();
                    this.LIZ.b.LIZLLL.extraRenderController().LIZJ().getGlobalVisibleRect(rect);
                    return rect;
                }
                return null;
            }
        };
    }

    @Override // X.C04JH
    public final boolean isPrePullStream() {
        return this.e.booleanValue();
    }

    @Override // X.C04JH
    public final ILivePlatformPlayer roomPlayerContext() {
        IRoomEngine iRoomEngine = this.a.LIZJ;
        if (iRoomEngine != null && (iRoomEngine.roomPlayerContext() instanceof ILivePlatformPlayer)) {
            return (ILivePlatformPlayer) this.a.LIZJ.roomPlayerContext();
        }
        return null;
    }

    @Override // X.C04JH
    public final void stopPlayerForNextRoomPrePullStream() {
        ((C04KZ) this.c.LIZ(C04KZ.class)).F40();
        RoomSession roomSession = this.a.LIZLLL;
        if (roomSession != null) {
            roomSession.LJJJJ = true;
            LivePlatformPlayerManager.curRoomPlayer(roomSession.LJIIL, roomSession.LJJLIIIIJ).LJJZ(null, false);
            if (C277910Ao6.LIZ.getValue().booleanValue()) {
                this.e = Boolean.FALSE;
            }
        }
    }

    public final void LIZIZ() {
        if (!C04M8.LIZ.getValue().LIZ) {
            return;
        }
        if (this.d == null) {
            this.d = (C659660PnN) C183P.LJFF("data_smooth_leave_live_context");
        }
        C659660PnN c659660PnN = this.d;
        if (c659660PnN != null && c659660PnN.Zk1() != null && this.c.LJIJ != null) {
            this.d.Zk1().LIZ(new C04LJ(this.c.LJIJ.getRoomId()));
        }
    }

    @Override // X.C04JH
    public final void resetSmoothDoubleRenderSurface() {
        ILivePlayerClient iLivePlayerClient = this.b.LIZLLL;
        if (iLivePlayerClient != null) {
            iLivePlayerClient.resetSmoothDoubleRenderSurface();
            StringBuilder sb = StringBuilderCache.get();
            sb.append(this.c.LJII.hashCode());
            sb.append("resetSmoothDoubleRender player");
            ALogger.d("RoomPlayerService", StringBuilderCache.release(sb));
        }
        C1120104Jo c1120104Jo = this.b.LJFF;
        if (c1120104Jo != null) {
            c1120104Jo.LIZ(false);
            this.b.LJFF.LIZIZ(false);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(this.c.LJII.hashCode());
            sb2.append("resetSmoothDoubleRender object");
            ALogger.d("RoomPlayerService", StringBuilderCache.release(sb2));
        }
    }

    public final void LIZ(String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("multi_linker_sei clear first sei from ");
        sb.append(str);
        ALogger.e("RoomPlayerService", StringBuilderCache.release(sb));
        C1116504Ie c1116504Ie = this.b;
        c1116504Ie.LJIIJ = false;
        c1116504Ie.LJIIL = "";
    }

    public final void LJFF(AnimatorListenerAdapter animatorListenerAdapter) {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.c.LJIIJJI, R.id.hkp).animate().alpha(0.0f).setDuration(300L).setListener(animatorListenerAdapter).start();
    }

    @Override // X.C04JH
    public final void ensureMute(boolean z) {
        ILivePlayerClient iLivePlayerClientPlayer;
        IRoomEngine iRoomEngine = this.a.LIZJ;
        if (iRoomEngine == null || !(iRoomEngine.roomPlayerContext() instanceof ILivePlatformPlayer) || (iLivePlayerClientPlayer = ((ILivePlatformPlayer) this.a.LIZJ.roomPlayerContext()).player()) == null || true == iLivePlayerClientPlayer.isMute()) {
            return;
        }
        iLivePlayerClientPlayer.mute("RoomPlayerService.ensureMute");
        ALogger.e("RoomPlayerService", "switchFarawayPlayer ensureMute mute");
    }

    @Override // X.C04JH
    public final void mutePlayerClient(boolean z) {
        ILivePlayerClient iLivePlayerClientPlayer;
        IRoomEngine iRoomEngine = this.a.LIZJ;
        if (iRoomEngine != null && (iRoomEngine.roomPlayerContext() instanceof ILivePlatformPlayer) && (iLivePlayerClientPlayer = ((ILivePlatformPlayer) this.a.LIZJ.roomPlayerContext()).player()) != null) {
            if (z) {
                iLivePlayerClientPlayer.mute("RoomPlayerService.mutePlayerClient");
            } else {
                iLivePlayerClientPlayer.unmute("RoomPlayerService.mutePlayerClient");
            }
        }
    }

    @Override // X.C04JH
    public final boolean uc1(String str) {
        ILivePlatformPlayer iLivePlatformPlayerRoomPlayerContext;
        if (this.b.LIZLLL == null || ((C04KZ) this.c.LIZ(C04KZ.class)).v40() || (iLivePlatformPlayerRoomPlayerContext = roomPlayerContext()) == null) {
            return false;
        }
        return iLivePlatformPlayerRoomPlayerContext.LJJLJ(str, this.a.LIZLLL);
    }

    @Override // X.C04JH
    public final boolean AU(Runnable runnable) {
        RoomSession roomSession = this.a.LIZLLL;
        if (roomSession == null) {
            return false;
        }
        long j = roomSession.LJIILIIL;
        if (j == 0) {
            j = roomSession.LJIIL;
        }
        ILivePlayerClient iLivePlayerClientCurPlayer = LivePlatformPlayerManager.curPlayer(j, roomSession.LJJLIIIIJ);
        if (iLivePlayerClientCurPlayer != null) {
            C1116504Ie c1116504Ie = this.b;
            if (iLivePlayerClientCurPlayer != c1116504Ie.LIZLLL) {
                c1116504Ie.LIZLLL = iLivePlayerClientCurPlayer;
                if (RoomBaseSessionExtKt.getHasSharePlayer(this.a.LIZLLL)) {
                    this.b.LIZLLL.clearObservers();
                }
                this.a.LIZLLL.LJJJJJ().observePlayerHub();
                if (RoomBaseSessionExtKt.getHasSharePlayer(this.a.LIZLLL)) {
                    this.b.LIZLLL.clearObservers();
                }
                if (runnable != null) {
                    runnable.run();
                    return true;
                }
                return true;
            }
        }
        return false;
    }

    public final void LJ(int i, String str) {
        RoomSession roomSession = this.a.LIZLLL;
        ILivePlatformPlayer iLivePlatformPlayerFindRoomPlayer = LivePlatformPlayerManager.findRoomPlayer(roomSession.LJIIL, roomSession.LJJLIIIIJ);
        Activity activity = this.c.LJIIIZ;
        if (iLivePlatformPlayerFindRoomPlayer != null && iLivePlatformPlayerFindRoomPlayer.LJJLIIIJLLLLLLLZ(EndReason.USER_CLOSE.INSTANCE) && activity != null) {
            activity.getIntent().putExtra("extra_smooth_leave", true);
        }
        C04K2 c04k2G7 = C04IU.LJII(this.c).getRealAction().g7();
        if (c04k2G7 != null) {
            c04k2G7.LJFF();
        }
        LIZJ(i, str);
    }

    public final void LIZJ(int i, String str) {
        boolean z;
        C04JT c04jtCt;
        InterfaceC278830Apa interfaceC278830Apa;
        Room room;
        C04IW c04iw = this.a;
        C04MP c04mp = c04iw.LJI;
        if (c04mp != null && c04iw.LIZLLL.LJLLJ == LiveRoomState.LIVE_STARTED) {
            c04mp.LJFF(EndReason.USER_CLOSE.INSTANCE);
            if (!C04IU.LIZLLL(this.c).x0()) {
                this.a.LJI.LJIIIZ();
            }
        }
        DataCenter dataCenter = this.c.LJIIZILJ;
        if (dataCenter != null && !((Boolean) dataCenter.get("cmd_end_live", (String) Boolean.FALSE)).booleanValue()) {
            z = true;
        } else {
            z = false;
        }
        C2388441IVb c2388441IVb = NewVideoInnerFloatManager.LJIILJJIL;
        C04OJ.LIZ().LIZIZ();
        NewVideoInnerFloatManager newVideoInnerFloatManagerLIZ = C04OJ.LIZ();
        newVideoInnerFloatManagerLIZ.LJIILIIL = false;
        newVideoInnerFloatManagerLIZ.LJIIL.unInitAbility();
        newVideoInnerFloatManagerLIZ.LJIIJJI.clear();
        C274830Aj8.LIZ(this.c.LIZLLL);
        long jCurrentTimeMillis = System.currentTimeMillis() - C04IU.LIZLLL(this.c).Hl1().getValue().longValue();
        if (z && (i == 8 || i == 78)) {
            if (C04M7.LIZ.getValue().LIZ && jCurrentTimeMillis > r1.getValue().LIZIZ * 1000 && (interfaceC278830Apa = this.h) != null && (room = this.c.LJIJ) != null) {
                interfaceC278830Apa.LIZIZ(room.getId());
            }
        }
        if (ServiceManager.getService(IKtvService.class) != null) {
            ((IKtvService) ServiceManager.getService(IKtvService.class)).saveEnterRoomType(this.c.LIZLLL.getString("live.intent.extra.EXTRA_USER_ACTION_ENTER_ROOM_TYPE", ""));
        }
        IRoomEngine iRoomEngine = this.a.LIZJ;
        if (iRoomEngine != null) {
            iRoomEngine.endRoomV2(EndReason.USER_CLOSE.INSTANCE, "key_user_close_source", str);
        }
        C1116204Ib c1116204Ib = this.c;
        if (c1116204Ib == null) {
            c04jtCt = null;
        } else {
            c04jtCt = ((InterfaceC1122804Kp) c1116204Ib.LIZ(InterfaceC1122804Kp.class)).Ct();
        }
        c04jtCt.RG(this.b.LIZLLL);
    }

    @Override // X.C04JH
    public final void prePullStream(boolean z, String str) {
        RoomSession roomSession;
        if (this.a.LIZJ == null || C07NN.LIZLLL(this.c.LJIIZILJ).LIZJ().LJIJJ(this.c.LIZLLL)) {
            return;
        }
        if (((C04T5) ((IPullStreamService) ServiceManager.getService(IPullStreamService.class)).getLivePlayerOptimizer()).LIZ() && (roomSession = this.a.LIZLLL) != null) {
            roomSession.LJJJJ = false;
        }
        Bundle bundle = this.c.LIZLLL;
        if (bundle != null) {
            try {
                String string = bundle.getString("live.intent.extra.EXTRA_PICO_ROOM_BG_INFO", "");
                if (!TextUtils.isEmpty(string)) {
                    this.a.LIZLLL.LJJJJLI = new JSONObject(string);
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.li.ch.new2.bu.pl.r.se.roo56", "pre1pulstr1", "java/lang/Exception", ProfileManager.VERSION);
                ALogger.d("RoomPlayerService", O.C("Set picoInfo for mLiveRoomCommonContext.getRoomSession() encountered error:  ", e.getMessage()));
                this.a.LIZLLL.LJJJJLI = null;
            }
        }
        this.f = !z;
        this.a.LIZJ.prePullStreamV2(str, z);
        if (C277910Ao6.LIZ.getValue().booleanValue()) {
            this.e = Boolean.TRUE;
        }
        if (C04LT.LIZ.getValue().booleanValue()) {
            LIZ("clearFirstSeiWhenStartPull");
            ILivePlayerWidget iLivePlayerWidget = this.b.LIZJ;
            if (iLivePlayerWidget != null) {
                iLivePlayerWidget.resetFirstSeiRecord();
            }
            this.b.LJIIJJI = false;
        }
        ((C04KW) this.c.LIZ(C04KW.class)).Aw0(this.b, this.c);
    }

    public final void LIZLLL(final int i, boolean z, final String str) {
        C1120104Jo c1120104Jo;
        boolean z2;
        UserRoomActionContext.f.getClass();
        UserRoomActionContext userRoomActionContextLIZ = C275970Aky.LIZ();
        if (userRoomActionContextLIZ != null && userRoomActionContextLIZ.al1() != null) {
            userRoomActionContextLIZ.al1().LIZ(Boolean.TRUE);
        }
        C1116204Ib c1116204Ib = this.c;
        if (c1116204Ib.LJIIIZ != null) {
            C04IU.LIZLLL(c1116204Ib).dn1().LIZ(Boolean.TRUE);
            ((ILinkServiceExternal) ServiceManager.getService(ILinkServiceExternal.class)).notifyUserClose();
            RoomSession roomSession = this.a.LIZLLL;
            if (roomSession != null) {
                if (roomSession.LJJL && C902290ZLc.LIZJ(this.b.LIZLLL)) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                roomSession.LJJLI = z2;
            }
            AbsLivePlayerView absLivePlayerView = this.b.LJII;
            if (absLivePlayerView != null && (absLivePlayerView.getRenderView() instanceof SurfaceView)) {
                ((ILivePlatformPlayerService) ServiceManager.getService(ILivePlatformPlayerService.class)).LLIILII(this.b.LIZLLL);
            }
            C910600Zh9 c910600Zh9 = this.g;
            if (c910600Zh9 != null) {
                c910600Zh9.LIZIZ(true);
                this.g = null;
            }
            if (C1125604Lr.LIZ.getValue().booleanValue()) {
                LJFF(new C04IT(i, this, str, z));
            } else {
                LIZIZ();
                RoomSession roomSession2 = this.a.LIZLLL;
                if (roomSession2 != null && roomSession2.LJJLI && (c1120104Jo = this.b.LJFF) != null && !c1120104Jo.LIZIZ) {
                    c1120104Jo.LIZIZ(true);
                    EventBus.getDefault().post(new C1127604Ml(this.a.LIZLLL.LJIIL));
                }
                C1228960hyd.LIZ(this.c.LJIIIZ, z, new InterfaceC1126704Mc() { // from class: X.04KR
                    @Override // X.InterfaceC1126704Mc
                    public final void LIZ(boolean z3) {
                        final C1115304Hs c1115304Hs = this.LIZ;
                        final int i2 = i;
                        final String str2 = str;
                        c1115304Hs.getClass();
                        c1115304Hs.LJFF(new AnimatorListenerAdapter() { // from class: X.04KQ
                            public DelegateAnimatorListener _d_p;

                            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                            public final void onAnimationEnd(Animator animator) {
                                c1115304Hs.LJ(i2, str2);
                            }
                        });
                    }
                });
            }
            RevFeedViewHandleWidget revFeedViewHandleWidget = ((C1120204Jp) this.c.LIZIZ("RoomDataConst_live_room_rev_container_context")).LIZLLL;
            if (revFeedViewHandleWidget != null) {
                revFeedViewHandleWidget.LIZ("leave");
            }
        }
    }

    public C1115304Hs(C04IW c04iw, C1116504Ie c1116504Ie, C1116204Ib c1116204Ib, C910600Zh9 c910600Zh9) {
        this.a = c04iw;
        this.b = c1116504Ie;
        this.c = c1116204Ib;
        this.g = c910600Zh9;
    }
}
