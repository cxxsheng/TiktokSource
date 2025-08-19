package X;

import Y.AObjectS160S0100000_22;
import android.text.TextUtils;
import com.bytedance.android.live.base.model.user.FollowInfo;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.business.IHostBusiness;
import com.bytedance.android.livehostapi.business.multitask.IIndependentTaskManager;
import com.bytedance.android.livehostapi.platform.IHostAction;
import com.bytedance.android.livesdk.api.IRoomModuleService;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.chatroom.multitask.LiveInnerIndependentManager;
import com.bytedance.android.livesdk.chatroom.newcontainer.business.common.logger.absevent.AbsLiveRoomLoggerEvent;
import com.bytedance.android.livesdk.chatroom.room.RoomSession;
import com.bytedance.android.livesdk.chatroom.room.log.IAppBehaviorLogManager;
import com.bytedance.android.livesdk.config.LIVE_SESSION_LOG;
import com.bytedance.android.livesdk.config.LIVE_SESSION_LOG2;
import com.bytedance.android.livesdk.log.ILiveLogger;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.common.profilesdk.ProfileManager;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Zxp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C920940Zxp extends AbsLiveRoomLoggerEvent {
    public final long LIZLLL;
    public final AObjectS160S0100000_22 LJ;

    @Override // com.bytedance.android.livesdk.chatroom.newcontainer.business.common.logger.absevent.AbsLiveRoomLoggerEvent
    public final void LJIIJ() {
    }

    @Override // com.bytedance.android.livesdk.chatroom.newcontainer.business.common.logger.absevent.AbsLiveRoomLoggerEvent
    public final void LJI() {
        RoomContext roomContextLIZLLL;
        long jLongValue;
        long mainFragmentCreateTimestamp;
        InterfaceC1162204Zt<Long> interfaceC1162204ZtG2;
        InterfaceC1162204Zt<Long> interfaceC1162204ZtG22;
        if (this.LIZ.LJ != null && LIVE_SESSION_LOG.INSTANCE.getValue().booleanValue()) {
            C04YG c04yg = RoomContext.R9;
            if (C04YG.LIZLLL(c04yg, this.LIZIZ.LJI, 0L, 2) != null && (roomContextLIZLLL = C04YG.LIZLLL(c04yg, this.LIZIZ.LJI, 0L, 2)) != null && roomContextLIZLLL.G2() != null) {
                IHostAction iHostAction = (IHostAction) ServiceManager.getService(IHostAction.class);
                if (iHostAction != null && iHostAction.getMainFragmentCreateTimestamp() > 0) {
                    RoomContext roomContextLIZLLL2 = C04YG.LIZLLL(c04yg, this.LIZIZ.LJI, 0L, 2);
                    if (roomContextLIZLLL2 != null && (interfaceC1162204ZtG22 = roomContextLIZLLL2.G2()) != null) {
                        jLongValue = interfaceC1162204ZtG22.getValue().longValue();
                    } else {
                        jLongValue = 0;
                    }
                    IHostAction iHostAction2 = (IHostAction) ServiceManager.getService(IHostAction.class);
                    if (iHostAction2 != null) {
                        mainFragmentCreateTimestamp = iHostAction2.getMainFragmentCreateTimestamp();
                    } else {
                        mainFragmentCreateTimestamp = 0;
                    }
                } else {
                    RoomContext roomContextLIZLLL3 = C04YG.LIZLLL(c04yg, this.LIZIZ.LJI, 0L, 2);
                    if (roomContextLIZLLL3 != null && (interfaceC1162204ZtG2 = roomContextLIZLLL3.G2()) != null) {
                        jLongValue = interfaceC1162204ZtG2.getValue().longValue();
                    } else {
                        jLongValue = 0;
                    }
                    mainFragmentCreateTimestamp = C1G94.LJFF;
                }
                long j = jLongValue - mainFragmentCreateTimestamp;
                if (j <= this.LIZLLL + 60000 && j > 0) {
                    HashMap<String, String> map = new HashMap<>();
                    map.put("app_launch_duration", String.valueOf(j));
                    LJIILIIL(map);
                    ILiveLogger iLiveLoggerLIZLLL = C2359291HGy.LIZLLL();
                    C274780Aj3 c274780Aj3 = new C274780Aj3();
                    c274780Aj3.LJI = LIZLLL();
                    iLiveLoggerLIZLLL.sendLog("app_launch_live", map, c274780Aj3, Room.class);
                }
            }
        }
    }

    public final void LJIILIIL(HashMap<String, String> map) {
        String ownerUserIdString;
        String string;
        String strIsEcomCart;
        String strIsLifeCart;
        String str;
        String str2;
        IIndependentTaskManager independentTaskManager;
        User owner;
        FollowInfo followInfo;
        Long lValueOf;
        if (this.LIZ.LJ == null) {
            return;
        }
        if (!TextUtils.isEmpty(LIZJ())) {
            map.put("enter_from_merge", LIZJ());
        }
        String enterMethod = this.LIZIZ.LJFF.getEnterMethod();
        String str3 = "";
        if (enterMethod == null) {
            enterMethod = "";
        }
        if (!TextUtils.isEmpty(enterMethod)) {
            String enterMethod2 = this.LIZIZ.LJFF.getEnterMethod();
            if (enterMethod2 == null) {
                enterMethod2 = "";
            }
            map.put("enter_method", enterMethod2);
        }
        C921040Zxz.LIZ("action_type", C2359291HGy.LIZLLL().getFilter(C274780Aj3.class).getMap().get("action_type"), map);
        Room room = this.LIZ.LJ;
        if (room == null || (ownerUserIdString = room.getOwnerUserIdString()) == null) {
            ownerUserIdString = "";
        }
        map.put("anchor_id", ownerUserIdString);
        Room room2 = this.LIZ.LJ;
        if (room2 == null || (string = Long.valueOf(room2.getId()).toString()) == null) {
            string = "";
        }
        map.put("room_id", string);
        String requestId = this.LIZIZ.LJFF.getRequestId();
        if (requestId == null) {
            requestId = "";
        }
        map.put("request_id", requestId);
        if (!TextUtils.isEmpty(LIZIZ().getString("is_ecom"))) {
            map.put("is_ecom_live", LIZIZ().getString("is_ecom", "0"));
        } else {
            Room room3 = this.LIZ.LJ;
            if (room3 == null || (strIsEcomCart = room3.isEcomCart()) == null) {
                strIsEcomCart = "";
            }
            map.put("is_ecom_live", strIsEcomCart);
        }
        if (LIZIZ().containsKey("is_life")) {
            map.put("is_life", String.valueOf(LIZIZ().getInt("is_life")));
        } else {
            Room room4 = this.LIZ.LJ;
            if (room4 != null && (strIsLifeCart = room4.isLifeCart()) != null) {
                str3 = strIsLifeCart;
            }
            map.put("is_life", str3);
        }
        Room room5 = this.LIZ.LJ;
        LiveMode streamType = null;
        if (room5 != null) {
            streamType = room5.getStreamType();
        }
        LiveMode liveMode = LiveMode.SCREEN_RECORD;
        String str4 = ProfileManager.VERSION;
        if (streamType != liveMode) {
            str = "0";
        } else {
            str = ProfileManager.VERSION;
        }
        map.put("is_game", str);
        Room room6 = this.LIZ.LJ;
        if (room6 == null || (owner = room6.getOwner()) == null || (followInfo = owner.getFollowInfo()) == null || (lValueOf = Long.valueOf(followInfo.followStatus)) == null || (lValueOf.longValue() != 1 && lValueOf.longValue() != 2)) {
            str4 = "0";
        }
        map.put("is_fans", str4);
        C920930Zxo c920930Zxo = this.LIZ;
        if (c920930Zxo.LJI && c920930Zxo.LJII) {
            map.put("watch_duration", String.valueOf(c920930Zxo.getDuration()));
        } else {
            map.put("watch_duration", "0");
        }
        LiveInnerIndependentManager liveInnerIndependentManager = LiveInnerIndependentManager.LIZ;
        if (LiveInnerIndependentManager.LIZIZ()) {
            IHostBusiness iHostBusiness = (IHostBusiness) ServiceManager.getService(IHostBusiness.class);
            if (iHostBusiness != null && (independentTaskManager = iHostBusiness.getIndependentTaskManager()) != null && !independentTaskManager.getCurrentLocalSwitchStatus()) {
                str2 = "close";
            } else {
                str2 = "open";
            }
            map.put("live_session_button", str2);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C920940Zxp(C920930Zxo liveRoomLoggerV2, RoomSession session) {
        super(liveRoomLoggerV2, session);
        Intrinsics.checkNotNullParameter(liveRoomLoggerV2, "liveRoomLoggerV2");
        Intrinsics.checkNotNullParameter(session, "session");
        this.LIZLLL = 30000L;
        this.LJ = new AObjectS160S0100000_22(this, 35);
    }

    @Override // com.bytedance.android.livesdk.chatroom.newcontainer.business.common.logger.absevent.AbsLiveRoomLoggerEvent
    public final void LJFF(boolean z, boolean z2, boolean z3) {
        IAppBehaviorLogManager appBehaviorLogManager;
        if (LIVE_SESSION_LOG2.INSTANCE.getValue().booleanValue() && ServiceManager.getService(IRoomModuleService.class) != null) {
            HashMap<String, String> map = new HashMap<>();
            map.put("live_scene", "live_play");
            LJIILIIL(map);
            IRoomModuleService iRoomModuleService = (IRoomModuleService) ServiceManager.getService(IRoomModuleService.class);
            if (iRoomModuleService != null && (appBehaviorLogManager = iRoomModuleService.getAppBehaviorLogManager()) != null) {
                appBehaviorLogManager.addParam(map);
            }
        }
    }
}
