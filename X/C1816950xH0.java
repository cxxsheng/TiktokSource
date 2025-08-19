package X;

import com.bytedance.android.xr.business.ab.XrClearInnerPush;
import com.bytedance.android.xr.business.user.XrUserManager;
import com.bytedance.android.xr.chatroom.data.server.ServerRoom;
import com.bytedance.android.xr.chatroom.data.server.ServerRoomParticipant;
import com.bytedance.android.xr.group.room.RoomRole;
import com.bytedance.android.xr.group.room.XrRoomInfo;
import com.bytedance.android.xr.xrsdk_api.model.ParticipantType;
import com.bytedance.android.xrsdk.api.model.AwemeCallExtraParam;
import com.bytedance.android.xrsdk.api.model.XrMediaType;
import com.bytedance.im.core.model.Conversation;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0xH0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1816950xH0 {
    public static final String LIZ(XrRoomInfo xrRoomInfo) {
        ServerRoom serverRoom;
        C1816900xGv roomMetaData;
        if (xrRoomInfo == null || (serverRoom = xrRoomInfo.LIZJ) == null || (roomMetaData = serverRoom.getRoomMetaData()) == null) {
            return "";
        }
        return roomMetaData.LIZIZ();
    }

    public static final String LIZLLL(XrRoomInfo xrRoomInfo) {
        if (xrRoomInfo == null) {
            return "";
        }
        if (xrRoomInfo.LJJIII()) {
            return "co_play_game";
        }
        if (xrRoomInfo.LJJIIJ()) {
            return "co_play_watch";
        }
        return C1814390xCs.LIZ(xrRoomInfo);
    }

    public static final String LJ(XrRoomInfo xrRoomInfo) {
        if (xrRoomInfo == null) {
            return "";
        }
        if (xrRoomInfo.LJJIIZ()) {
            return "caller";
        }
        if (xrRoomInfo.LJJIFFI()) {
            return "callee";
        }
        if (xrRoomInfo.LIZ != RoomRole.JOINER) {
            return "";
        }
        return "joiner";
    }

    public static final String LJFF(XrRoomInfo xrRoomInfo) {
        Intrinsics.checkNotNullParameter(xrRoomInfo, "<this>");
        String strLIZIZ = LIZIZ(xrRoomInfo);
        if (strLIZIZ != null) {
            long jLIZIZ = C02RQ.LIZIZ(strLIZIZ);
            if (jLIZIZ == -1) {
                return "0";
            }
            return String.valueOf(jLIZIZ);
        }
        return null;
    }

    public static final boolean LJII(XrRoomInfo xrRoomInfo) {
        if (xrRoomInfo == null || !XrClearInnerPush.LIZJ || !xrRoomInfo.LJI.getForbidAutoAccept() || !xrRoomInfo.LJJIJIIJI() || !xrRoomInfo.LJJIFFI()) {
            return false;
        }
        return true;
    }

    public static final String LIZIZ(XrRoomInfo xrRoomInfo) {
        Long otherImUid;
        Long conversationShortId;
        String conversationId;
        if (xrRoomInfo == null) {
            return null;
        }
        ServerRoom serverRoom = xrRoomInfo.LIZJ;
        if (serverRoom != null && (conversationShortId = serverRoom.getConversationShortId()) != null) {
            Conversation conversationLJI = C1723450uqC.LIZ().LJI(Long.valueOf(conversationShortId.longValue()));
            if (conversationLJI != null && (conversationId = conversationLJI.getConversationId()) != null) {
                return conversationId;
            }
        }
        ServerRoom serverRoom2 = xrRoomInfo.LIZJ;
        if (serverRoom2 == null || (otherImUid = serverRoom2.getOtherImUid(XrUserManager.LIZJ())) == null) {
            return null;
        }
        Conversation conversationLJII = C1723450uqC.LIZ().LJII(C1754620veT.LIZIZ(otherImUid.longValue()));
        if (conversationLJII == null) {
            return null;
        }
        return conversationLJII.getConversationId();
    }

    public static final boolean LJI(XrRoomInfo xrRoomInfo) {
        ServerRoom serverRoom;
        List<ServerRoomParticipant> participantList;
        Long userId;
        List<ServerRoomParticipant> participantList2;
        if (xrRoomInfo == null) {
            return false;
        }
        ServerRoom serverRoom2 = xrRoomInfo.LIZJ;
        if (serverRoom2 != null && (participantList2 = serverRoom2.getParticipantList()) != null) {
            Iterator<T> it = participantList2.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Object next = it.next();
                if (((ServerRoomParticipant) next).getP_type() == ParticipantType.SYSTEM.getValue()) {
                    if (next == null) {
                        break;
                    }
                }
            }
            serverRoom = xrRoomInfo.LIZJ;
            return serverRoom == null ? false : false;
        }
        serverRoom = xrRoomInfo.LIZJ;
        if (serverRoom == null && (participantList = serverRoom.getParticipantList()) != null) {
            for (Object obj : participantList) {
                ServerRoomParticipant serverRoomParticipant = (ServerRoomParticipant) obj;
                Long userId2 = serverRoomParticipant.getUserId();
                if ((userId2 != null && userId2.longValue() == 1997182693814364L) || ((userId = serverRoomParticipant.getUserId()) != null && userId.longValue() == 55456703574L)) {
                    if (obj == null) {
                        return false;
                    }
                }
            }
            return false;
        }
        return true;
    }

    public static final XrMediaType LIZJ(Integer num, Object obj) {
        Intrinsics.checkNotNullParameter(obj, "<this>");
        if (!(obj instanceof AwemeCallExtraParam)) {
            return null;
        }
        AwemeCallExtraParam awemeCallExtraParam = (AwemeCallExtraParam) obj;
        AwemeCallExtraParam.GameCallParams gameCallParams = awemeCallExtraParam.getGameCallParams();
        if (gameCallParams != null && gameCallParams.isGameCall()) {
            return XrMediaType.CO_PLAY_GAME;
        }
        if ((num == null && (num = awemeCallExtraParam.getCameraOffStatus()) == null) || num.intValue() != 1) {
            return XrMediaType.VIDEO;
        }
        return XrMediaType.AUDIO;
    }
}
