package com.bytedance.android.live.user.monitor;

import O.O;
import X.C07AJ;
import X.C2237351Cao;
import X.C914880Zo3;
import X.C929660aBt;
import X.C929670aBu;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.user.IMiddlewareUserService;
import com.bytedance.android.live.user.api.event.UpdateUserReason;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.user.IMiddlewareUserCenter;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.AFLambdaS355S0000000_3;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes34.dex */
public final class UserMonitor {
    public static final /* synthetic */ int LIZJ = 0;
    public final Room LIZ;
    public List<String> LIZIZ;

    public UserMonitor(Room room) {
        this.LIZ = room;
    }

    public static void LIZ(String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        ALogger.i("UserMonitor", msg);
    }

    public static String LIZIZ(List list) {
        return CollectionsKt___CollectionsKt.joinToString$default(list, ", ", "[", "]", 0, null, AFLambdaS355S0000000_3.get$arr$(68), 24, null);
    }

    public static String LIZJ(List list) {
        return CollectionsKt___CollectionsKt.joinToString$default(list, ", ", "[", "]", 0, null, AFLambdaS355S0000000_3.get$arr$(69), 24, null);
    }

    public final void LJ(boolean z) throws JSONException {
        String idStr;
        String ownerUserIdString;
        String enterLogId;
        String currentUserIdStr;
        IMiddlewareUserCenter iMiddlewareUserCenterUser;
        List<String> list = this.LIZIZ;
        if (list != null && (!list.isEmpty())) {
            String string = list.toString();
            LIZ(string);
            C929660aBt c929660aBtLIZ = C929670aBu.LIZ("livesdk_user_monitor_info", "live_user");
            c929660aBtLIZ.LJ = "webcast_client_community";
            Room room = this.LIZ;
            if (room != null) {
                idStr = room.getIdStr();
            } else {
                idStr = null;
            }
            c929660aBtLIZ.LJI = idStr;
            Room room2 = this.LIZ;
            if (room2 != null) {
                ownerUserIdString = room2.getOwnerUserIdString();
            } else {
                ownerUserIdString = null;
            }
            c929660aBtLIZ.LJII = ownerUserIdString;
            Room room3 = this.LIZ;
            if (room3 != null) {
                enterLogId = room3.getEnterLogId();
            } else {
                enterLogId = null;
            }
            c929660aBtLIZ.LIZLLL = enterLogId;
            IMiddlewareUserService iMiddlewareUserService = (IMiddlewareUserService) ServiceManager.getService(IMiddlewareUserService.class);
            if (iMiddlewareUserService == null || (iMiddlewareUserCenterUser = iMiddlewareUserService.user()) == null || (currentUserIdStr = iMiddlewareUserCenterUser.getCurrentUserIdStr()) == null) {
                currentUserIdStr = null;
            }
            c929660aBtLIZ.LJIIIIZZ = currentUserIdStr;
            C2237351Cao c2237351CaoLIZ = c929660aBtLIZ.LIZ();
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("message", string);
                C914880Zo3.LIZIZ(c2237351CaoLIZ, jSONObject);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.l.us.mon.UserMonitor", "rtra1", "java/lang/Exception", ProfileManager.VERSION);
                ALogger.e("livesdk_user_monitor_info", O.C("reportTrace error: ", e.getMessage()));
            }
        }
        List<String> list2 = this.LIZIZ;
        if (list2 != null) {
            ((ArrayList) list2).clear();
        }
        if (z) {
            this.LIZIZ = null;
        }
    }

    public final C07AJ LIZLLL(UpdateUserReason updateUserReason, Room room) {
        String currentUserIdStr;
        Long lValueOf;
        IMiddlewareUserCenter iMiddlewareUserCenterUser;
        Intrinsics.checkNotNullParameter(updateUserReason, "updateUserReason");
        Intrinsics.checkNotNullParameter(this, "userMonitor");
        C07AJ c07aj = new C07AJ(this, updateUserReason, room);
        c07aj.LIZIZ(DataType.StartTime, Long.valueOf(System.currentTimeMillis()));
        c07aj.LIZIZ(DataType.UpdateReason, updateUserReason.getReason());
        DataType dataType = DataType.CurrUID;
        IMiddlewareUserService iMiddlewareUserService = (IMiddlewareUserService) ServiceManager.getService(IMiddlewareUserService.class);
        String anchorId = null;
        if (iMiddlewareUserService != null && (iMiddlewareUserCenterUser = iMiddlewareUserService.user()) != null) {
            currentUserIdStr = iMiddlewareUserCenterUser.getCurrentUserIdStr();
        } else {
            currentUserIdStr = null;
        }
        c07aj.LIZIZ(dataType, currentUserIdStr);
        DataType dataType2 = DataType.CurrRoomId;
        if (room != null) {
            lValueOf = Long.valueOf(room.getId());
        } else {
            lValueOf = null;
        }
        c07aj.LIZIZ(dataType2, lValueOf);
        DataType dataType3 = DataType.CurrAnchorId;
        if (room != null) {
            anchorId = room.getAnchorId();
        }
        c07aj.LIZIZ(dataType3, anchorId);
        return c07aj;
    }
}
