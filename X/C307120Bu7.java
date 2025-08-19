package X;

import com.bytedance.android.live.api.IUserAttr;
import com.bytedance.android.live.user.IMiddlewareUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.LiveRoomPermission;
import com.bytedance.android.livesdk.chatroom.model.interact.IScore;
import com.bytedance.android.livesdk.chatroom.model.interact.IThemedCompetitionInfo;
import com.bytedance.android.livesdk.chatroom.model.interact.IThemedCompetitionSetting;
import com.bytedance.android.livesdk.chatroom.model.interact.SelectionType;
import com.bytedance.android.livesdk.chatroom.model.interact.ThemedCompetitionStatus;
import com.bytedance.android.livesdk.user.IMiddlewareUserCenter;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Bu7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C307120Bu7 {
    public static C307130Bu8 LIZ() {
        C1627510sLS c1627510sLSLJFF = C183P.LJFF(InterfaceC307140Bu9.class);
        if (c1627510sLSLJFF instanceof C307130Bu8) {
            return (C307130Bu8) c1627510sLSLJFF;
        }
        return null;
    }

    public static InterfaceC311130C1k LIZLLL() {
        InterfaceC1702506eq interfaceC1702506eq;
        C307130Bu8 c307130Bu8LIZ = LIZ();
        if (c307130Bu8LIZ != null && (interfaceC1702506eq = (InterfaceC1702506eq) c307130Bu8LIZ.b.LIZ(c307130Bu8LIZ, C307130Bu8.f[0])) != null) {
            return (InterfaceC311130C1k) interfaceC1702506eq.getValue();
        }
        return null;
    }

    public static boolean LJII() {
        ThemedCompetitionStatus value;
        InterfaceC1162204Zt<ThemedCompetitionStatus> interfaceC1162204ZtAl1;
        C307130Bu8 c307130Bu8LIZ = LIZ();
        if (c307130Bu8LIZ != null && (interfaceC1162204ZtAl1 = c307130Bu8LIZ.al1()) != null) {
            value = interfaceC1162204ZtAl1.getValue();
        } else {
            value = null;
        }
        if (value == ThemedCompetitionStatus.START) {
            return true;
        }
        return false;
    }

    public static int LIZJ() {
        InterfaceC1162704Zy<IThemedCompetitionInfo> interfaceC1162704ZyZk1;
        IThemedCompetitionInfo value;
        IThemedCompetitionSetting setting;
        C307130Bu8 c307130Bu8LIZ = LIZ();
        if (c307130Bu8LIZ != null && (interfaceC1162704ZyZk1 = c307130Bu8LIZ.Zk1()) != null && (value = interfaceC1162704ZyZk1.getValue()) != null && (setting = value.getSetting()) != null) {
            return setting.getSelectionType();
        }
        return SelectionType.UNKNOWN.getValue();
    }

    public static boolean LJFF() {
        IMiddlewareUserCenter iMiddlewareUserCenterUser;
        IUserAttr userUserAttr;
        List<Integer> adminPrivileges;
        IMiddlewareUserService iMiddlewareUserService = (IMiddlewareUserService) ServiceManager.getService(IMiddlewareUserService.class);
        if (iMiddlewareUserService != null && (iMiddlewareUserCenterUser = iMiddlewareUserService.user()) != null && (userUserAttr = iMiddlewareUserCenterUser.getUserUserAttr()) != null && (adminPrivileges = userUserAttr.getAdminPrivileges()) != null && adminPrivileges.contains(Integer.valueOf(LiveRoomPermission.LJIJJ.LIZ))) {
            return true;
        }
        return false;
    }

    public static boolean LJIIIIZZ() {
        ThemedCompetitionStatus value;
        InterfaceC1162204Zt<ThemedCompetitionStatus> interfaceC1162204ZtAl1;
        InterfaceC1162204Zt<ThemedCompetitionStatus> interfaceC1162204ZtAl12;
        C307130Bu8 c307130Bu8LIZ = LIZ();
        ThemedCompetitionStatus value2 = null;
        if (c307130Bu8LIZ != null && (interfaceC1162204ZtAl12 = c307130Bu8LIZ.al1()) != null) {
            value = interfaceC1162204ZtAl12.getValue();
        } else {
            value = null;
        }
        if (value != ThemedCompetitionStatus.START) {
            C307130Bu8 c307130Bu8LIZ2 = LIZ();
            if (c307130Bu8LIZ2 != null && (interfaceC1162204ZtAl1 = c307130Bu8LIZ2.al1()) != null) {
                value2 = interfaceC1162204ZtAl1.getValue();
            }
            if (value2 != ThemedCompetitionStatus.SHOW_RESULT) {
                return false;
            }
            return true;
        }
        return true;
    }

    public static String LIZIZ(String score) {
        Intrinsics.checkNotNullParameter(score, "score");
        int iLIZJ = LIZJ();
        if (iLIZJ != SelectionType.NORMAL.getValue() && iLIZJ == SelectionType.SCORING.getValue()) {
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append(score);
            stringBuffer.append("分");
            String string = stringBuffer.toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            return string;
        }
        return score;
    }

    public static IScore LJ(String userId) {
        InterfaceC1162704Zy<IThemedCompetitionInfo> interfaceC1162704ZyZk1;
        IThemedCompetitionInfo value;
        Map<String, IScore> userIdStrToScore;
        IScore iScore;
        Intrinsics.checkNotNullParameter(userId, "userId");
        C307130Bu8 c307130Bu8LIZ = LIZ();
        if (c307130Bu8LIZ == null || (interfaceC1162704ZyZk1 = c307130Bu8LIZ.Zk1()) == null || (value = interfaceC1162704ZyZk1.getValue()) == null || (userIdStrToScore = value.getUserIdStrToScore()) == null || (iScore = userIdStrToScore.get(userId)) == null) {
            return (IScore) C21248617yr.LIZLLL(IScore.class);
        }
        return iScore;
    }

    public static void LJI(IThemedCompetitionInfo info) {
        C307130Bu8 c307130Bu8LIZ;
        InterfaceC1162204Zt<ThemedCompetitionStatus> interfaceC1162204ZtAl1;
        InterfaceC1162704Zy<IThemedCompetitionInfo> interfaceC1162704ZyZk1;
        InterfaceC1162204Zt<ThemedCompetitionStatus> interfaceC1162204ZtAl12;
        Intrinsics.checkNotNullParameter(info, "info");
        int status = info.getStatus();
        ThemedCompetitionStatus themedCompetitionStatus = ThemedCompetitionStatus.START;
        if (status == themedCompetitionStatus.getValue()) {
            C307130Bu8 c307130Bu8LIZ2 = LIZ();
            if (c307130Bu8LIZ2 != null && (interfaceC1162204ZtAl12 = c307130Bu8LIZ2.al1()) != null) {
                interfaceC1162204ZtAl12.setValue(themedCompetitionStatus);
            }
        } else {
            int status2 = info.getStatus();
            ThemedCompetitionStatus themedCompetitionStatus2 = ThemedCompetitionStatus.SHOW_RESULT;
            if (status2 == themedCompetitionStatus2.getValue() && (c307130Bu8LIZ = LIZ()) != null && (interfaceC1162204ZtAl1 = c307130Bu8LIZ.al1()) != null) {
                interfaceC1162204ZtAl1.setValue(themedCompetitionStatus2);
            }
        }
        C307130Bu8 c307130Bu8LIZ3 = LIZ();
        if (c307130Bu8LIZ3 != null && (interfaceC1162704ZyZk1 = c307130Bu8LIZ3.Zk1()) != null) {
            interfaceC1162704ZyZk1.setValue(info);
        }
    }
}
