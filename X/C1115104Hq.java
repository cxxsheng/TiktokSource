package X;

import Y.AConsumerS90S0100000_2;
import Y.AObjectS12S0000000_2;
import Y.AObjectS295S0100000_2;
import Y.AObjectS485S0100000_2;
import Y.AObjectS64S0200000_2;
import android.os.BaseBundle;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.monitor.SafetyGuard;
import com.bytedance.android.live.matchroom.MatchRoomLandScapeAnimUtil;
import com.bytedance.android.live.platformplayer.widget.ILivePlayerWidget;
import com.bytedance.android.live.room.IRoomService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.audiencerecord.BacktrackServiceImp;
import com.bytedance.android.livesdk.chatroom.MiddlewareRoomContext;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.chatroom.event.LiveEvent;
import com.bytedance.android.livesdk.chatroom.room.RoomSession;
import com.bytedance.android.livesdk.chatroom.utils.VSMediaUIConfigHelper;
import com.bytedance.android.livesdk.chatroom.utils.VSMultiCameraDelegate;
import com.bytedance.android.livesdk.chatroom.vsplayer.api.IVSPlayerService;
import com.bytedance.android.livesdk.config.LIVE_ENABLE_VS_PLAYER_SCALE;
import com.bytedance.android.livesdk.config.LiveEnterPerformanceOpt;
import com.bytedance.android.livesdk.floatview.VideoFloatWindowManager;
import com.bytedance.android.livesdk.room.data.LiveContext;
import com.bytedance.android.livesdk.room.state.ContainerLifecycle;
import com.bytedance.android.livesdk.room.state.RoomDataType;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdk.vscore_api.paid.PaidSceneEnum;
import com.bytedance.android.livesdk.vscore_api.paid.PaidSceneViewEntry;
import com.bytedance.android.livesdk.widget.ResolutionServiceWidget;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.depend.model.live.episode.VSCameraInfo;
import com.bytedance.android.livesdkapi.eventbus.ChangeCameraStreamEvent;
import com.bytedance.android.livesdkapi.eventbus.VSJumpCameraEvent;
import com.bytedance.android.livesdkapi.paidlive.IPaidLiveTraceMonitor;
import com.bytedance.android.livesdkapi.roomplayer.AbsLivePlayerView;
import com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.04Hq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes23.dex */
public final class C1115104Hq extends AbstractC1132304Og<LiveContext> {
    public C1116504Ie b;
    public C04IW c;
    public C1121804Kf d;
    public ResolutionServiceWidget e;
    public C1116204Ib f;

    @Override // X.C04Q5
    public final LiveContext LIZIZ() {
        return null;
    }

    public final RoomContext LJIILL() {
        return C04IU.LIZLLL(this.f);
    }

    @Override // X.AbstractC1132304Og
    public final void LJIIJJI(C1116204Ib context) {
        this.f = context;
        this.b = C04IU.LJFF(context);
        this.c = C04IU.LIZJ(context);
        this.d = C04IU.LJ(context);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // X.AbstractC1132304Og
    public final void LJIIL(C1116204Ib context) {
        if (C1756906nc.LJIIZILJ() != null) {
            C1756906nc.LJIIZILJ().LIZJ();
        }
        if (C1756906nc.LIZ() != null) {
            C1756906nc.LIZ().LLLJ(context.LJIIZILJ);
        }
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // X.AbstractC1132304Og
    public final void LJIILIIL(C1116204Ib c1116204Ib) {
        C1116504Ie c1116504Ie = (C1116504Ie) c1116204Ib.LIZIZ("RoomDataConst_live_room_player_context");
        if (C1756906nc.LIZ() != null && AnonymousClass0762.LIZ(c1116204Ib.LJIJ)) {
            C1756906nc.LIZ().LLLILZJ();
        }
        if (c1116504Ie.LJIILJJIL.booleanValue() && !AnonymousClass0762.LIZ(c1116204Ib.LJIJ)) {
            C04IU.LIZLLL(c1116204Ib).am1().LIZ(new AObjectS295S0100000_2(c1116204Ib, 8));
        }
    }

    public void onEvent(ChangeCameraStreamEvent changeCameraStreamEvent) {
        ILivePlayerWidget iLivePlayerWidget = this.b.LIZJ;
        if (iLivePlayerWidget == null) {
            return;
        }
        if (changeCameraStreamEvent.LJFF != this.c.LIZLLL.LJIIL) {
            return;
        }
        iLivePlayerWidget.changeStream(changeCameraStreamEvent);
        if (!TextUtils.isEmpty(changeCameraStreamEvent.getCameraLoadingText())) {
            ((C04KI) this.f.LIZ(C04KI.class)).nx0(0, changeCameraStreamEvent.getCameraLoadingText());
        } else {
            ((C04KI) this.f.LIZ(C04KI.class)).nx0(8, this.f.LJII.getResources().getString(R.string.__res_0x7f11a2e6));
        }
    }

    @Override // X.AbstractC1132304Og
    public final void LJ(C1116204Ib c1116204Ib) {
        DataCenter dataCenter;
        InterfaceC2294141EkD interfaceC2294141EkD;
        ((InterfaceC18559078o) ServiceManager.getService(InterfaceC18559078o.class)).getMatchTitleImageLoader().release(c1116204Ib.LIZJ.longValue());
        C07PA c07paLIZLLL = C07NN.LIZLLL(c1116204Ib.LJIIZILJ);
        if (C07NN.LIZLLL(c1116204Ib.LJIIZILJ).ch() || c07paLIZLLL.Gg(PaidSceneEnum.ALL)) {
            HashMap map = new HashMap();
            map.put("flag_secure_status", "false");
            C929640aBr.LIZIZ.trace(IPaidLiveTraceMonitor.SERVICE.PAIDLIVE_AUDIENCE_FLAG_SECURE_STATUS_CHECK, map, new HashMap(), PaidSceneViewEntry.IN_ROOM.name(), PaidSceneEnum.ALL.name());
            this.c.LIZLLL.LJJJJL = null;
        }
        MatchRoomLandScapeAnimUtil matchRoomLandScapeAnimUtil = MatchRoomLandScapeAnimUtil.LIZ;
        long jLongValue = c1116204Ib.LIZJ.longValue();
        matchRoomLandScapeAnimUtil.getClass();
        MatchRoomLandScapeAnimUtil.LJIIJJI(jLongValue);
        if (C04LK.LIZ.getValue().LIZ() && (dataCenter = c1116204Ib.LJIIZILJ) != null && (interfaceC2294141EkD = (InterfaceC2294141EkD) dataCenter.get("data_audience_backtrace_service", (String) null)) != null) {
            interfaceC2294141EkD.release();
        }
    }

    @Override // X.AbstractC1132304Og
    public final void LJIIIZ(C1116204Ib c1116204Ib) {
        InterfaceC1608306Bi interfaceC1608306BiLJIILL;
        if (this.c.LIZLLL != null && (interfaceC1608306BiLJIILL = C1756906nc.LJIILL()) != null) {
            interfaceC1608306BiLJIILL.LJIIJJI(c1116204Ib.LIZLLL, c1116204Ib.LJIIZILJ);
        }
        if (C1756906nc.LIZ() != null) {
            C1120504Js c1120504JsLIZIZ = C04IU.LIZIZ(this.f);
            VSMultiCameraDelegate.LIZ(c1116204Ib.LJIIZILJ, LJIILL(), new AObjectS485S0100000_2(this, 24), new AObjectS485S0100000_2(this, 25), new AObjectS485S0100000_2(this, 26), c1120504JsLIZIZ.LIZLLL, c1120504JsLIZIZ.LJ, new AObjectS485S0100000_2(this, 27));
            C1756906nc.LIZ().LLLLJI(new AbstractC1129704Ng() { // from class: X.04JC
                @Override // X.AbstractC1129704Ng
                public final void LIZLLL(VSCameraInfo vSCameraInfo, VSCameraInfo vSCameraInfo2) {
                    C1115104Hq c1115104Hq = this.LIZ;
                    C1116504Ie c1116504Ie = c1115104Hq.b;
                    Boolean bool = Boolean.TRUE;
                    c1116504Ie.LJIILJJIL = bool;
                    c1115104Hq.LJIILL().ll1().setValue(bool);
                }
            });
        }
        if (!this.c.LJIIIZ) {
            ((InterfaceC1116404Id) c1116204Ib.LIZ(InterfaceC1116404Id.class)).registerRxBus(VSJumpCameraEvent.class, new AConsumerS90S0100000_2(this, 103));
            ((InterfaceC1116404Id) c1116204Ib.LIZ(InterfaceC1116404Id.class)).registerRxBus(ChangeCameraStreamEvent.class, new AConsumerS90S0100000_2(this, 104));
        }
        c1116204Ib.LJ("cmd_save_back_record_preview_info", new AObjectS64S0200000_2(c1116204Ib, this, 7));
    }

    @Override // X.AbstractC1132304Og
    public final void LJIIJ(C1116204Ib c1116204Ib) {
        if (c1116204Ib.LJIIJ != null) {
            RoomContext roomContextRz = ((InterfaceC1119404Jh) c1116204Ib.LIZ(InterfaceC1119404Jh.class)).Rz();
            RoomSession roomSession = this.c.LIZLLL;
            if (roomSession != null && roomSession.LJIIL != 0) {
                ALogger.i("PaidScopeUtil", String.format("VsRoomBusiness[%d] start room: %d", Integer.valueOf(c1116204Ib.LJII.hashCode()), Long.valueOf(this.c.LIZLLL.LJIIL)));
                if (!C07PC.LIZJ(c1116204Ib.LJII.hashCode(), this.c.LIZLLL.LJIIL)) {
                    if (!C04M9.LIZ.getValue().LIZJ() || C07PC.LIZIZ(this.c.LIZLLL.LJLLLLLL)) {
                        ALogger.i("PaidScopeUtil", String.format("VsRoomBusiness[%d][%d] create paid scope in start room", Integer.valueOf(c1116204Ib.LJII.hashCode()), Long.valueOf(this.c.LIZLLL.LJIIL)));
                        C07PC.LJFF(this.c.LIZLLL.LJIIL, c1116204Ib.LJII.hashCode(), (FragmentActivity) c1116204Ib.LJIIIZ, c1116204Ib.LJII, c1116204Ib.LJIIZILJ, new C1640506Ns(roomContextRz), new AObjectS485S0100000_2(this, 29), new AObjectS485S0100000_2(this, 30));
                        C07PC.LIZJ(c1116204Ib.LJII.hashCode(), this.c.LIZLLL.LJIIL);
                        C07PI c07pi = this.c.LJIILJJIL;
                        if (c07pi != null) {
                            c07pi.onStart();
                            return;
                        }
                        return;
                    }
                    return;
                }
                ALogger.i("PaidScopeUtil", String.format("VsRoomBusiness[%d] start room: %d, has check, skip", Integer.valueOf(c1116204Ib.LJII.hashCode()), Long.valueOf(this.c.LIZLLL.LJIIL)));
                C07PI c07pi2 = this.c.LJIILJJIL;
                if (c07pi2 == null) {
                    return;
                }
                c07pi2.onStart();
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:129:0x037b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void onEvent(com.bytedance.android.livesdkapi.eventbus.VSJumpCameraEvent r21) {
        /*
            Method dump skipped, instructions count: 953
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1115104Hq.onEvent(com.bytedance.android.livesdkapi.eventbus.VSJumpCameraEvent):void");
    }

    @Override // X.AbstractC1132304Og
    public final void LJI(C1116204Ib c1116204Ib, C04JK c04jk) {
        Pair pairLIZ;
        RoomSession roomSession;
        long j = c1116204Ib.LIZLLL.getLong("live.intent.extra.EXTRA_VS_CAMERA_ID", 0L);
        C04IU.LIZLLL(c1116204Ib).getCameraId().setValue(Long.valueOf(j));
        c1116204Ib.LJIIZILJ.lambda$put$1("cmd_vs_room_enter_in_cameraid", Long.valueOf(j));
        if (C04OL.LIZ && C04OL.LIZLLL) {
            pairLIZ = (Pair) C2273021DrF.b.lookup(C04OL.LJII, Pair.class, new AObjectS12S0000000_2(6));
        } else {
            pairLIZ = C183P.LIZ(new AObjectS12S0000000_2(7));
        }
        C183P.LIZLLL(Integer.valueOf(c1116204Ib.LJIIZILJ.hashCode() + 483071972), (C1627510sLS) pairLIZ.getFirst());
        C1718006hL c1718006hL = (C1718006hL) pairLIZ.getFirst();
        ((InterfaceC1702506eq) c1718006hL.d.LIZ(c1718006hL, C1718006hL.F[1])).LIZLLL(Long.valueOf(c1116204Ib.LIZLLL.getLong("live.intent.extra.EXTRA_MATCH_SEEK_TIME", -1L)));
        if (c1116204Ib.LIZLLL.getLong("multitab_select_tabid", 0L) == 0) {
            try {
                c1116204Ib.LJIIZILJ.lambda$put$1("multitab_select_tabid", Long.valueOf(Long.parseLong(c1116204Ib.LIZLLL.getString("multitab_select_tabid", ""))));
            } catch (NumberFormatException e) {
                CatcherTrace.reportThrowable(e, "c.b.a.li.ch.new2.bu.vs.r.vsr", "rocon4fin1", "java/lang/NumberFormatException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
        c1116204Ib.LJIIZILJ.lambda$put$1("collection_id", c1116204Ib.LIZLLL.getString("collection_id", ""));
        if (TextUtils.isEmpty(c1116204Ib.LIZLLL.getString("collection_id", ""))) {
            c1116204Ib.LJIIZILJ.lambda$put$1("collection_id", String.valueOf(c1116204Ib.LIZLLL.getLong("collection_id", 0L)));
        }
        if (!C04M9.LIZ.getValue().LIZJ()) {
            RoomContext roomContextRz = ((InterfaceC1119404Jh) c1116204Ib.LIZ(InterfaceC1119404Jh.class)).Rz();
            ILivePlayerClient iLivePlayerClient = this.b.LIZLLL;
            if (iLivePlayerClient != null && iLivePlayerClient.businessManager() != null && (roomSession = this.c.LIZLLL) != null) {
                C07PC.LJFF(roomSession.LJIIL, c1116204Ib.LJII.hashCode(), (FragmentActivity) c1116204Ib.LJIIIZ, c1116204Ib.LJII, c1116204Ib.LJIIZILJ, new C1640506Ns(roomContextRz), new AObjectS485S0100000_2(this, 31), new AObjectS485S0100000_2(this, 32));
            }
        }
        RoomContext roomContextLIZJ = C04IB.LIZJ(c1116204Ib);
        ((InterfaceC1162304Zu) roomContextLIZJ.K.LIZ(roomContextLIZJ, MiddlewareRoomContext.z8[28])).setValue(c1116204Ib.LIZLLL.getString("live.intent.EXTRA_VS_SHARE_PLATFORM", ""));
        String string = c1116204Ib.LIZLLL.getString("im_channel_invite_id");
        if (string != null && string.length() > 0) {
            try {
                roomContextLIZJ.ko1().setValue(new C1126504Ma(Long.parseLong(string.trim()), c1116204Ib.LIZLLL.getString("enter_from_merge")));
            } catch (NumberFormatException e2) {
                CatcherTrace.reportThrowable(e2, "c.b.a.li.ch.new2.bu.vs.r.vsr", "rocon4fin1", "java/lang/NumberFormatException", ProfileManager.VERSION);
                C1578850r4y.LJII(string);
            }
        }
        BinderC280170Ark binderC280170Ark = (BinderC280170Ark) C445490HSe.LIZ(c1116204Ib.LIZLLL, "live.intent.extra.ENTER_LIVE_EXTRA");
        if (binderC280170Ark instanceof BinderC280170Ark) {
            Object obj = binderC280170Ark.a;
            if (obj instanceof Bundle) {
                c1116204Ib.LJIIZILJ.lambda$put$1("comment_id", ((BaseBundle) obj).getString("comment_id"));
            }
        }
        c1116204Ib.LJIIZILJ.lambda$put$1("feed_live_enter_room_sei", c1116204Ib.LIZLLL.getString("feed_live_enter_room_sei", ""));
        c1116204Ib.LIZLLL.putString("feed_live_enter_room_sei", "");
        RoomSession roomSession2 = this.c.LIZLLL;
        if (roomSession2 != null) {
            c1116204Ib.LJIIZILJ.lambda$put$1("data_is_mic_room_pseudo_living", Boolean.valueOf(roomSession2.LJJLIIIIJ));
        }
    }

    @Override // X.AbstractC1132304Og
    public final void LJII(C1116204Ib context, C04JD c04jd) {
        AbsLivePlayerView absLivePlayerView;
        Room room;
        if (c04jd.LIZIZ == RoomDataType.ALL_ROOM) {
            if (LiveEnterPerformanceOpt.enableVsOpt()) {
                if (C1756906nc.LJIIZILJ() != null && (room = context.LJIJ) != null && (room.isMergeVSRoom() || context.LJIJ.isMediaRoom())) {
                    C1756906nc.LJIIZILJ().LIZJ();
                    AnonymousClass0761.LIZ.LIZLLL(this.c.LIZLLL, context.LJIJ, context.LJIIZILJ);
                }
            } else if (C1756906nc.LJIIZILJ() != null) {
                C1756906nc.LJIIZILJ().LIZJ();
                AnonymousClass0761.LIZ.LIZLLL(this.c.LIZLLL, context.LJIJ, context.LJIIZILJ);
            }
            if (context.LJIJ != null && (absLivePlayerView = this.b.LJII) != null && absLivePlayerView.getRenderView() != null && ((!context.LJIJ.isMergeVSRoom() && C1646530sq8.LIZ.getValue().LJIIJ()) || (context.LJIJ.isMergeVSRoom() && LIVE_ENABLE_VS_PLAYER_SCALE.INSTANCE.getValue().booleanValue()))) {
                MatchRoomLandScapeAnimUtil matchRoomLandScapeAnimUtil = MatchRoomLandScapeAnimUtil.LIZ;
                View selfView = this.b.LJII.getRenderView().getSelfView();
                matchRoomLandScapeAnimUtil.getClass();
                MatchRoomLandScapeAnimUtil.LJIIZILJ(selfView);
                long j = this.c.LIZLLL.LJIIL;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("setRoomId : ");
                sb.append(j);
                ALogger.i("MatchRoomAnimUtil", StringBuilderCache.release(sb));
                MatchRoomLandScapeAnimUtil.LJIJJ = j;
                FragmentActivity fragmentActivity = (FragmentActivity) context.LJIIIZ;
                matchRoomLandScapeAnimUtil.getClass();
                MatchRoomLandScapeAnimUtil.LJIILJJIL(fragmentActivity);
                if (C1646530sq8.LIZ.getValue().LJIIIIZZ()) {
                    final C1116504Ie c1116504Ie = this.b;
                    MatchRoomLandScapeAnimUtil.LJIJ(new C07F6(c1116504Ie) { // from class: X.04J1
                        public final WeakReference<C1116504Ie> LIZ;

                        {
                            this.LIZ = new WeakReference<>(c1116504Ie);
                        }

                        @Override // X.C07F6
                        public final void LIZ(boolean z) {
                            C1116504Ie c1116504Ie2 = this.LIZ.get();
                            if (c1116504Ie2 == null) {
                                return;
                            }
                            AbsLivePlayerView absLivePlayerView2 = c1116504Ie2.LJII;
                            if (absLivePlayerView2.getClient() != null && absLivePlayerView2.getClient().extraRenderController() != null) {
                                absLivePlayerView2.getClient().extraRenderController().LJI(!z);
                            }
                        }
                    });
                } else {
                    MatchRoomLandScapeAnimUtil.LJIJ(new C07F6() { // from class: X.04JW
                        @Override // X.C07F6
                        public final void LIZ(boolean z) {
                            if (this.LIZ.b.LJII.getClient() != null && this.LIZ.b.LJII.getClient().extraRenderController() != null) {
                                this.LIZ.b.LJII.getClient().extraRenderController().LJI(!z);
                            }
                        }
                    });
                }
            }
            if (C04M9.LIZ.getValue().LIZJ()) {
                ALogger.i("PaidScopeUtil", String.format("VsRoomBusiness[%d] onRoomEnterV2: %d", Integer.valueOf(context.LJII.hashCode()), Long.valueOf(context.LJIJ.getRoomId())));
                if (C07PC.LIZIZ(context.LJIJ)) {
                    if (C07PC.LIZJ(context.LJII.hashCode(), context.LJIJ.getRoomId())) {
                        ALogger.i("PaidScopeUtil", String.format("VsRoomBusiness[%d] onRoomEnterV2: %d has check, skip", Integer.valueOf(context.LJII.hashCode()), Long.valueOf(context.LJIJ.getRoomId())));
                    } else {
                        ALogger.i("PaidScopeUtil", String.format("VsRoomBusiness[%d][%d] create paid scope in onRoomEnterV2", Integer.valueOf(context.LJII.hashCode()), Long.valueOf(context.LJIJ.getRoomId())));
                        C07PC.LJFF(context.LJIJ.getRoomId(), context.LJII.hashCode(), (FragmentActivity) context.LJIIIZ, this.f.LJII, context.LJIIZILJ, new C1640506Ns(C04IU.LIZLLL(context)), new AObjectS485S0100000_2(this, 23), new AObjectS485S0100000_2(this, 28));
                        C07PC.LIZJ(context.LJII.hashCode(), context.LJIJ.getRoomId());
                    }
                    C07PI c07pi = this.c.LJIILJJIL;
                    if (c07pi != null) {
                        c07pi.Kg("onRoomEnterV2");
                        c07pi.th();
                    }
                }
            }
            C07PA c07paLIZLLL = C07NN.LIZLLL(context.LJIIZILJ);
            if (c07paLIZLLL.LIZJ().LJIILLIIL(context.LJIJ, null) || c07paLIZLLL.Gg(PaidSceneEnum.ALL)) {
                C929640aBr c929640aBr = C929640aBr.LIZIZ;
                if (C929640aBr.LIZLLL == null) {
                    C929640aBr.LIZIZ(new C04YH(context.LJIIZILJ));
                }
                HashMap map = new HashMap();
                map.put("flag_secure_status", "true");
                c929640aBr.trace(IPaidLiveTraceMonitor.SERVICE.PAIDLIVE_AUDIENCE_FLAG_SECURE_STATUS_CHECK, map, new HashMap(), PaidSceneViewEntry.IN_ROOM.name(), PaidSceneEnum.ALL.name());
            }
            DataCenter dataCenter = context.LJIIZILJ;
            if (dataCenter != null) {
                dataCenter.lambda$put$1("data_audience_backtrace_service", new BacktrackServiceImp(context.LJIJ, dataCenter));
            }
            if (context.LJIJ != null) {
                C04O4.LIZLLL = c07paLIZLLL.LIZJ().LJIILLIIL(context.LJIJ, null);
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("setPaidLive_");
                sb2.append("onRoomEnter");
                C04O4.LIZ(StringBuilderCache.release(sb2));
            }
        }
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // X.AbstractC1132304Og
    public final void LIZLLL(C1116204Ib c1116204Ib, ContainerLifecycle containerLifecycle, C1128804Mx c1128804Mx) {
        Room room;
        ILivePlayerClient iLivePlayerClient;
        boolean z;
        C1121604Kd c1121604Kd = (C1121604Kd) c1116204Ib.LIZIZ("RoomDataConst_live_room_widget_context");
        if (containerLifecycle == ContainerLifecycle.ON_VIEW_CREATE) {
            boolean z2 = !C1732906jk.LIZIZ(this.c.LIZLLL.LJIILLIIL);
            if (this.c.LIZLLL.LLFFF && C04O6.LJFF()) {
                z = true;
            } else {
                z = false;
            }
            if (z2) {
                this.c.LJIILJJIL = new C07PI(this.c.LIZLLL);
                C07PI c07pi = this.c.LJIILJJIL;
                ViewGroup viewGroup = this.b.LJIIIIZZ;
                c07pi.d = viewGroup;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("setPlayerContainer view=");
                sb.append(viewGroup);
                c07pi.Kg(StringBuilderCache.release(sb));
                C04IW c04iw = this.c;
                C07PI c07pi2 = c04iw.LJIILJJIL;
                c07pi2.c = this.b.LJII;
                c07pi2.e = new InterfaceC1144304Sw() { // from class: X.04K9
                    @Override // X.InterfaceC1144304Sw
                    public final Object get() {
                        return this.LIZ.b.LIZJ;
                    }
                };
                c1121604Kd.LIZJ.load(c04iw.LJIILJJIL, true ^ z);
            }
        }
        if (containerLifecycle == ContainerLifecycle.ON_STOP && VSMediaUIConfigHelper.LIZJ(c1116204Ib.LJIIZILJ) && (iLivePlayerClient = this.b.LIZLLL) != null && iLivePlayerClient.getHasAudioFocus()) {
            if (!((IRoomService) ServiceManager.getService(IRoomService.class)).isStopPlayingOnBg() && VideoFloatWindowManager.f.a) {
                ALogger.i("VsRoomBusiness", "节目直播间退后台不暂停播放音频");
            } else {
                RxBus.LIZJ().LIZ(new LiveEvent(47));
            }
        }
        if (containerLifecycle == ContainerLifecycle.ON_DESTROY) {
            DataCenter dataCenter = c1116204Ib.LJIIZILJ;
            if (dataCenter != null) {
                dataCenter.lambda$put$1("cmd_vs_room_enter_in_cameraid", 0L);
            }
            if (!C1125904Lu.LIZ.getValue().booleanValue()) {
                C1617680s5b.LJIIL = null;
            }
            if (ServiceManager.getService(IVSPlayerService.class) != null) {
                ((IVSPlayerService) ServiceManager.getService(IVSPlayerService.class)).releaseService(c1116204Ib.LJIIZILJ);
            }
            C07PC.LJIIIIZZ(this.c.LIZLLL.LJIIL, c1116204Ib.LJII.hashCode(), PaidSceneViewEntry.IN_ROOM);
            if (C1756906nc.LIZ() != null) {
                C1756906nc.LIZ().LLLJ(c1116204Ib.LJIIZILJ);
            }
        }
        if (containerLifecycle == ContainerLifecycle.ROOM_DISPOSE_CONTEXT) {
            try {
                C07PC.LJIIIIZZ(c1116204Ib.LIZJ.longValue(), c1116204Ib.LJII.hashCode(), PaidSceneViewEntry.IN_ROOM);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.li.ch.new2.bu.vs.r.vsr", "con4sta1cha1", "java/lang/Exception", ProfileManager.VERSION);
                SafetyGuard.ensureNotReachHere(e, "leave paid scope error");
            }
        }
        if (containerLifecycle == ContainerLifecycle.ON_STOP_ROOM_WITHOUT_RELEASE_PLAYER && C1756906nc.LJIIZILJ() != null) {
            C1756906nc.LJIIZILJ().LIZJ();
        }
        if (containerLifecycle == ContainerLifecycle.ON_INTERACTION_UPDATE_ROOM && this.e == null && (room = c1116204Ib.LJIJ) != null && room.isMergeVSRoom()) {
            ResolutionServiceWidget resolutionServiceWidget = new ResolutionServiceWidget(this.c.LIZLLL);
            this.e = resolutionServiceWidget;
            resolutionServiceWidget.f = new InterfaceC1144304Sw() { // from class: X.04KA
                @Override // X.InterfaceC1144304Sw
                public final Object get() {
                    return this.LIZ.b.LIZJ;
                }
            };
            c1121604Kd.LIZJ.load(this.e);
        }
    }
}
