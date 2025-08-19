package X;

import Y.AConsumerS90S0100000_2;
import Y.ARunnableS144S0200000_2;
import android.app.Activity;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.android.live.broadcast.api.IBroadcastService;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.platformplayer.event.LiveBackgroundVideoQualityEvent;
import com.bytedance.android.live.platformplayer.event.LiveSwitchVideoQualityEvent;
import com.bytedance.android.live.plugin_api.LivePluginSPIManager;
import com.bytedance.android.live.room.IMicRoomService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.business.IHostBusiness;
import com.bytedance.android.livehostapi.foundation.IHostApp;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.chatroom.event.ApmTraceEvent;
import com.bytedance.android.livesdk.chatroom.room.RoomSession;
import com.bytedance.android.livesdk.chatroom.room.log.EndLogHelper;
import com.bytedance.android.livesdk.event.OpenToutiaoFloatWindowEvent;
import com.bytedance.android.livesdk.log.LiveTraceLogger;
import com.bytedance.android.livesdk.room.api.IRoomEngine;
import com.bytedance.android.livesdk.room.data.EndReason;
import com.bytedance.android.livesdk.room.data.LiveContext;
import com.bytedance.android.livesdk.room.state.ContainerLifecycle;
import com.bytedance.android.livesdkapi.depend.live.LiveRoomState;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient;
import com.ss.android.ugc.aweme.R;
import com.xiaomi.camera.sdk.BuildConfig;
import io.reactivex.functions.Consumer;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.04Ic, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes23.dex */
public final class C1116304Ic extends AbstractC1132304Og<LiveContext> {
    public C04IW b;
    public C1116504Ie c;
    public C1116204Ib d;
    public C1120504Js e;
    public C1121804Kf f;
    public final C04JR g = new InterfaceC639510Ovy() { // from class: X.04JR
        @Override // X.InterfaceC639510Ovy
        public final void LIZLLL() {
            IRoomEngine iRoomEngine = this.a.b.LIZJ;
            if (iRoomEngine != null) {
                iRoomEngine.endRoomV2(EndReason.USER_CLOSE.INSTANCE, "key_user_close_source", "sourceStartLive");
            }
        }
    };

    @Override // X.C04Q5
    public final LiveContext LIZIZ() {
        return null;
    }

    public void onEvent(C04LH c04lh) {
        Room room;
        Room room2;
        if (c04lh == null || (room = this.d.LJIJ) == null || c04lh.LIZ != room.getId()) {
            return;
        }
        IHostBusiness iHostBusiness = (IHostBusiness) ServiceManager.getService(IHostBusiness.class);
        if (iHostBusiness != null && (room2 = this.d.LJIJ) != null && this.b.LIZLLL != null) {
            iHostBusiness.saveSmoothCover(room2.getId(), this.b.LIZLLL.LJLJL);
        }
        View view = this.d.LJIIJJI;
        if (view == null || GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.hkp) == null) {
            return;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.d.LJIIJJI, R.id.hkp).animate().alpha(0.0f).setDuration(300L).start();
    }

    public void onEvent(C04S5 c04s5) {
        if (c04s5 == null) {
            return;
        }
        boolean zYb = ((InterfaceC1120004Jn) this.d.LIZ(InterfaceC1120004Jn.class)).Yb();
        boolean zBooleanValue = c04s5.LIZ.booleanValue();
        if (zYb || !zBooleanValue) {
            return;
        }
        this.b.LIZJ.endRoomV2(EndReason.NEW_ROOM_CREATE.INSTANCE);
        List<Class> allWatchLiveActivity = ((IHostApp) ServiceManager.LJIIJ(IHostApp.class)).getAllWatchLiveActivity();
        Activity activity = this.d.LJIIIZ;
        if (activity == null || allWatchLiveActivity == null || !allWatchLiveActivity.contains(activity.getClass())) {
            return;
        }
        this.d.LJIIIZ.finish();
    }

    @Override // X.AbstractC1132304Og
    public final void LJIIL(C1116204Ib context) {
        this.b.LJIIIZ = false;
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // X.AbstractC1132304Og
    public final void LJIIJJI(C1116204Ib context) {
        this.d = context;
        this.b = C04IU.LIZJ(context);
        this.c = C04IU.LJFF(context);
        this.f = C04IU.LJ(context);
        this.e = C04IU.LIZIZ(context);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public void onEvent(C04NN c04nn) {
        IRoomEngine iRoomEngine;
        if (C278020AoH.LJIILL() != null && C278020AoH.LJIILL().LJI && (iRoomEngine = this.b.LIZJ) != null) {
            iRoomEngine.endRoomV2(EndReason.JUMP_TO_OTHER.INSTANCE, "key_jump_to_other_source", "sourceJumpToOtherEmbedded");
        }
    }

    public final boolean LJIILL(C285720B1r c285720B1r) {
        if (C04IU.LJII(this.d) != null && !C04IU.LJII(this.d).getRealAction().isNestedOutside() && C1124304Le.LIZ.getValue().booleanValue() && c285720B1r.LJI) {
            return true;
        }
        return false;
    }

    public void onApmTraceEvent(ApmTraceEvent apmTraceEvent) {
        RoomSession roomSession;
        if (apmTraceEvent != null && (roomSession = this.b.LIZLLL) != null && roomSession.LJJJ != null && !TextUtils.isEmpty(apmTraceEvent.key) && !TextUtils.isEmpty(apmTraceEvent.message)) {
            this.b.LIZLLL.LJJJ.addSingleEvent(apmTraceEvent.key, apmTraceEvent.message);
        }
    }

    public void onEvent(LiveSwitchVideoQualityEvent liveSwitchVideoQualityEvent) {
        if (this.b.LIZLLL.LJLLJ != LiveRoomState.LIVE_STARTED) {
            return;
        }
        this.c.LIZJ.switchQuality(liveSwitchVideoQualityEvent);
    }

    public void onEvent(LiveBackgroundVideoQualityEvent liveBackgroundVideoQualityEvent) {
        if (this.b.LIZLLL.LJLLJ != LiveRoomState.LIVE_STARTED) {
            return;
        }
        if (this.d.LJII.isResumed() && liveBackgroundVideoQualityEvent.isBack) {
            return;
        }
        this.c.LIZJ.switchQuality(liveBackgroundVideoQualityEvent);
    }

    @Override // X.AbstractC1132304Og
    public final void LJIIIZ(C1116204Ib context) {
        if (!this.b.LJIIIZ) {
            LJIILLIIL(context, C285720B1r.class, new AConsumerS90S0100000_2(this, 115));
            LJIILLIIL(context, LiveSwitchVideoQualityEvent.class, new AConsumerS90S0100000_2(this, 120));
            LJIILLIIL(context, LiveBackgroundVideoQualityEvent.class, new AConsumerS90S0100000_2(this, BuildConfig.VERSION_CODE));
            LJIILLIIL(context, C902140ZKn.class, new AConsumerS90S0100000_2(this, 122));
            LJIILLIIL(context, C04NK.class, new AConsumerS90S0100000_2(this, 123));
            LJIILLIIL(context, C04NN.class, new AConsumerS90S0100000_2(this, 124));
            LJIILLIIL(context, ApmTraceEvent.class, new AConsumerS90S0100000_2(this, 125));
            LJIILLIIL(context, C1127304Mi.class, new AConsumerS90S0100000_2(this, 126));
            LJIILLIIL(context, OpenToutiaoFloatWindowEvent.class, new AConsumerS90S0100000_2(this, 116));
            LJIILLIIL(context, C04LH.class, new AConsumerS90S0100000_2(this, 117));
            ((InterfaceC1116404Id) context.LIZ(InterfaceC1116404Id.class)).registerRxBusSync(C04S5.class, new AConsumerS90S0100000_2(this, 118));
            LJIILLIIL(context, C1127204Mh.class, new AConsumerS90S0100000_2(this, 119));
            LivePluginSPIManager livePluginSPIManager = LivePluginSPIManager.LJFF;
            C14NB c14nb = new C14NB() { // from class: X.0Ow6
                @Override // X.C14NB
                public final void LIZ() {
                    C0WAJ c0waj = C1566205xx.LIZ;
                    if (c0waj.LIZIZ(IBroadcastService.class) != null && ((IBroadcastService) c0waj.LIZIZ(IBroadcastService.class)).startLiveManager() != null) {
                        ((C639520Ovz) ((IBroadcastService) c0waj.LIZIZ(IBroadcastService.class)).startLiveManager()).LIZJ(this.LIZ.g);
                    }
                }
            };
            livePluginSPIManager.getClass();
            LivePluginSPIManager.LJ(c14nb);
        }
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public void onEvent(C902140ZKn c902140ZKn) {
        if (this.b.LIZLLL.LJLLJ != LiveRoomState.LIVE_STARTED) {
            return;
        }
        if (this.d.LJII.isResumed() && c902140ZKn.LIZJ) {
            return;
        }
        this.c.LIZJ.switchQuality(c902140ZKn);
    }

    public void onEvent(C285720B1r c285720B1r) {
        Bundle bundle;
        if (!this.d.LJII.getUserVisibleHint() && C278500Ap3.LIZ.getValue().LIZ()) {
            EndLogHelper.markEndMicAsync(4, ((C04MS) this.d.LJII).U3());
            return;
        }
        if (C1713006gX.LIZLLL().LJ().isRecording()) {
            ToastUtil.centerToast(R.string.__res_0x7f11ad1f);
            EndLogHelper.markEndMicAsync(5, ((C04MS) this.d.LJII).U3());
            return;
        }
        LiveTraceLogger.inst().getClass();
        AbstractC212611182c.LJIIJ("ttlive_room", "received JumpToOtherRoomEvent");
        if (c285720B1r.LIZ == this.b.LIZLLL.LJIIL && !c285720B1r.LJFF && !c285720B1r.LJII) {
            return;
        }
        IMicRoomService iMicRoomService = (IMicRoomService) ServiceManager.getService(IMicRoomService.class);
        if (iMicRoomService != null && iMicRoomService.isMicRoom(((C04MS) this.d.LJII).U3().getCurRoom())) {
            c285720B1r.LIZLLL.putString("mic_room_jump_type", iMicRoomService.getChangeTypeForLog());
        }
        if (C04M1.LIZ.getValue().booleanValue() && c285720B1r.LIZ == this.b.LIZLLL.LJIIL && c285720B1r.LJFF && TextUtils.equals(c285720B1r.LJIIIIZZ, "sourceJumpToOtherLiveBackRoomViewControllerV2") && (bundle = c285720B1r.LIZLLL) != null) {
            bundle.putBoolean("live.intent.extra.FORCE_JUMP", true);
        }
        if (this.b.LIZLLL.LJLLJ == LiveRoomState.LIVE_STARTED) {
            ARunnableS144S0200000_2 aRunnableS144S0200000_2 = new ARunnableS144S0200000_2(this, c285720B1r, 11);
            C04QX c04qx = this.f.LIZJ;
            if (c04qx != null && !c04qx.interceptCloseRoom(aRunnableS144S0200000_2, true)) {
                aRunnableS144S0200000_2.run();
                return;
            }
            return;
        }
        EndLogHelper.markEndMicAsync(7, ((C04MS) this.d.LJII).U3());
        if (!LJIILL(c285720B1r)) {
            IRoomEngine iRoomEngine = this.b.LIZJ;
            EndReason.JUMP_TO_OTHER jump_to_other = EndReason.JUMP_TO_OTHER.INSTANCE;
            String str = c285720B1r.LJIIIIZZ;
            if (str == null) {
                str = "";
            }
            iRoomEngine.endRoomV2(jump_to_other, "key_jump_to_other_source", str);
        }
        InterfaceC1117404In interfaceC1117404In = this.b.LJII;
        if (interfaceC1117404In == null) {
            return;
        }
        interfaceC1117404In.Y6(c285720B1r);
    }

    public void onEvent(C04NK c04nk) {
        ILivePlayerClient iLivePlayerClient;
        boolean zIsPlaying;
        C1116204Ib c1116204Ib = this.d;
        if (c1116204Ib.LJIJ != null && c1116204Ib.LJII.getUserVisibleHint()) {
            C1116504Ie c1116504Ie = this.c;
            if (c1116504Ie.LIZJ != null && this.b.LIZLLL != null && (iLivePlayerClient = c1116504Ie.LIZLLL) != null) {
                boolean zIsMute = iLivePlayerClient.isMute();
                if (this.c.LIZLLL.getEventHub().getPlaying().getValue() != null) {
                    zIsPlaying = this.c.LIZLLL.getEventHub().getPlaying().getValue().booleanValue();
                } else {
                    zIsPlaying = false;
                }
                if (C1124504Lg.LIZ.getValue().booleanValue()) {
                    zIsPlaying = this.c.LIZLLL.isPlaying();
                }
                if (!zIsMute) {
                    if (zIsPlaying) {
                        this.c.LIZJ.pauseStream("SwitchPlayStatusByNotifyEvent");
                        return;
                    }
                } else {
                    this.c.LIZLLL.unmute("CommonRxBusRoomBusiness.onEvent");
                }
                this.c.LIZJ.resumeStream(true);
            }
        }
    }

    public void onEvent(C1127304Mi c1127304Mi) {
        Map<String, String> value;
        RoomContext roomContextVo1 = RoomContext.vo1();
        if (c1127304Mi != null && !TextUtils.isEmpty(c1127304Mi.LIZIZ) && roomContextVo1 != null && roomContextVo1.Gl1() != null && (value = roomContextVo1.Gl1().getValue()) != null) {
            value.put(c1127304Mi.LIZIZ, String.valueOf(c1127304Mi.LIZ));
        }
    }

    public static void LJIILLIIL(C1116204Ib c1116204Ib, Class cls, Consumer consumer) {
        ((InterfaceC1116404Id) c1116204Ib.LIZ(InterfaceC1116404Id.class)).registerRxBus(cls, consumer);
    }

    @Override // X.AbstractC1132304Og
    public final void LIZLLL(C1116204Ib context, ContainerLifecycle containerLifecycle, C1128804Mx c1128804Mx) {
        if (containerLifecycle == ContainerLifecycle.ON_DESTROY) {
            LivePluginSPIManager.LJFF.getClass();
            if (LivePluginSPIManager.LIZJ()) {
                C2320471Fla c2320471Fla = (C2320471Fla) LivePluginSPIManager.LIZLLL(IBroadcastService.class);
                c2320471Fla.LJ(new C04QC<IBroadcastService>() { // from class: X.0Ow7
                    @Override // X.C04QC
                    public final void onSuccess(IBroadcastService iBroadcastService, String str) {
                        IBroadcastService iBroadcastService2 = iBroadcastService;
                        if (iBroadcastService2 != null && iBroadcastService2.startLiveManager() != null && this.LIZ.g != null) {
                            InterfaceC639530Ow0 interfaceC639530Ow0StartLiveManager = iBroadcastService2.startLiveManager();
                            ((C639520Ovz) interfaceC639530Ow0StartLiveManager).LIZIZ.remove(this.LIZ.g);
                        }
                    }
                });
                c2320471Fla.LIZ.LIZ();
                c2320471Fla.LJI();
                c2320471Fla.LIZ.ui();
                c2320471Fla.requireByUser("CommonRxBusRoomBusiness");
            }
            this.b.LJIIIZ = false;
        }
        Intrinsics.checkNotNullParameter(context, "context");
    }
}
