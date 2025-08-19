package X;

import android.net.Uri;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.business.IMiddlewareHostSocial;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.ss.android.ugc.aweme.R;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0C7U, reason: invalid class name */
/* loaded from: classes52.dex */
public final class C0C7U {
    public static void LIZ(IMiddlewareHostSocial.InviteFriendsConfig inviteFriendsConfig, Room room, boolean z, boolean z2) {
        String nickName;
        LiveMode streamType;
        String requestId;
        String str;
        IMiddlewareHostSocial.InviteFriendsConfig.RoomType roomType;
        Long lValueOf;
        InterfaceC1702306eo<Boolean> interfaceC1702306eoIsAnchor;
        InterfaceC1702306eo<Boolean> interfaceC1702306eoIsAnchor2;
        String log_pb;
        User owner;
        String inviterNickname = ((IUserService) ServiceManager.LJIIJ(IUserService.class)).user().getCurrentUser().getNickName();
        Intrinsics.checkNotNullParameter(inviteFriendsConfig, "<this>");
        Intrinsics.checkNotNullParameter(inviterNickname, "inviterNickname");
        inviteFriendsConfig.setTitlePart1(inviterNickname);
        inviteFriendsConfig.setTitlePart2(C1621630sBy.LJJIII(R.string.__res_0x7f119cd1));
        Object[] objArr = new Object[1];
        if (room == null || (owner = room.getOwner()) == null || (nickName = owner.getNickName()) == null) {
            nickName = "Unknown";
        }
        objArr[0] = nickName;
        inviteFriendsConfig.setSubtitlePart1(C1621630sBy.LJJIIJ(R.string.__res_0x7f119cce, objArr));
        inviteFriendsConfig.setSubtitlePart2(C1621630sBy.LJJIII(R.string.__res_0x7f119ccf));
        inviteFriendsConfig.setHint(C1621630sBy.LJJIII(R.string.__res_0x7f119ccd));
        inviteFriendsConfig.setJoinBtnTextEnabled(C1621630sBy.LJJIII(R.string.__res_0x7f119ccb));
        inviteFriendsConfig.setJoinBtnTextDisabled(C1621630sBy.LJJIII(R.string.__res_0x7f119cd3));
        inviteFriendsConfig.setInviteBtnTextEnabled(C1621630sBy.LJJIII(R.string.__res_0x7f11a221));
        inviteFriendsConfig.setInviteBtnTextDisabled(C1621630sBy.LJJIII(R.string.__res_0x7f11a225));
        String strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f119cf6);
        Intrinsics.checkNotNullExpressionValue(strLJJIII, "getString(...)");
        inviteFriendsConfig.setPanelTitle(strLJJIII);
        inviteFriendsConfig.setRoom(room);
        inviteFriendsConfig.setFunctionType("new_audience");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        C2359291HGy.LIZLLL().getFilter(C274780Aj3.class).filter(linkedHashMap);
        C2359291HGy.LIZLLL().getFilter(Room.class).filter(linkedHashMap);
        if (room != null) {
            streamType = room.getStreamType();
        } else {
            streamType = null;
        }
        inviteFriendsConfig.setLiveType(C0C7G.LIZ(streamType));
        inviteFriendsConfig.setEnterFrom("live_detail");
        String str2 = (String) linkedHashMap.get("enter_from_merge");
        String str3 = "";
        if (str2 == null) {
            str2 = "";
        }
        inviteFriendsConfig.setEnterFromMerge(str2);
        String str4 = (String) linkedHashMap.get("enter_method");
        if (str4 == null) {
            str4 = "";
        }
        inviteFriendsConfig.setEnterMethod(str4);
        String str5 = (String) linkedHashMap.get("action_type");
        if (str5 == null) {
            str5 = "";
        }
        inviteFriendsConfig.setActionType(str5);
        String str6 = (String) linkedHashMap.get("video_id");
        if (str6 == null) {
            str6 = "";
        }
        inviteFriendsConfig.setVideoId(str6);
        if (room == null || (requestId = room.getRequestId()) == null) {
            requestId = "";
        }
        inviteFriendsConfig.setRequestId(requestId);
        if (room != null && (log_pb = room.getLog_pb()) != null) {
            str3 = log_pb;
        }
        inviteFriendsConfig.setLogPb(str3);
        String str7 = "anchor";
        if (z2) {
            RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, null, 0L, 3);
            if (roomContextLIZLLL != null && (interfaceC1702306eoIsAnchor2 = roomContextLIZLLL.isAnchor()) != null && interfaceC1702306eoIsAnchor2.getValue().booleanValue()) {
                str = "anchor";
            } else {
                str = "link_user";
            }
        } else {
            str = "audience";
        }
        inviteFriendsConfig.setUserType(str);
        if (z) {
            roomType = IMiddlewareHostSocial.InviteFriendsConfig.RoomType.VOICE_CHAT;
        } else {
            roomType = IMiddlewareHostSocial.InviteFriendsConfig.RoomType.VIDEO_CHAT;
        }
        inviteFriendsConfig.setRoomType(roomType);
        Uri.Builder builder = new Uri.Builder();
        Uri.Builder builderAppendQueryParameter = builder.scheme("sslocal").authority("webcast_room").appendQueryParameter("enter_from_merge", "chat").appendQueryParameter("enter_method", "live_cover");
        if (room != null) {
            lValueOf = Long.valueOf(room.getId());
        } else {
            lValueOf = null;
        }
        Uri.Builder builderAppendQueryParameter2 = builderAppendQueryParameter.appendQueryParameter("room_id", String.valueOf(lValueOf)).appendQueryParameter("auto_link_mic", "true").appendQueryParameter("is_strong_reach", "true").appendQueryParameter("from_user_id", ((IUserService) ServiceManager.LJIIJ(IUserService.class)).user().getCurrentUserIdStr());
        RoomContext roomContextLIZLLL2 = C04YG.LIZLLL(RoomContext.R9, null, 0L, 3);
        if (roomContextLIZLLL2 == null || (interfaceC1702306eoIsAnchor = roomContextLIZLLL2.isAnchor()) == null || !interfaceC1702306eoIsAnchor.getValue().booleanValue()) {
            if (!C267220ASn.LIZLLL()) {
                str7 = "link_user";
            } else {
                str7 = "admin";
            }
        }
        builderAppendQueryParameter2.appendQueryParameter("from_user_type", str7);
        inviteFriendsConfig.setSchema(builder.build().toString());
    }
}
