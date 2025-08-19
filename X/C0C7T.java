package X;

import android.net.Uri;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.liveinteract.api.chatroom.model.LinkApplyType;
import com.bytedance.android.live.liveinteract.linkpanel.util.LinkPanelUtilKt;
import com.bytedance.android.live.user.IMiddlewareUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.business.IMiddlewareHostSocial;
import com.bytedance.android.livesdk.log.MiddlewareLiveLogger;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import com.ss.android.ugc.aweme.R;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0C7T, reason: invalid class name */
/* loaded from: classes52.dex */
public final class C0C7T {
    public static void LIZ(IMiddlewareHostSocial.InviteFriendsConfig inviteFriendsConfig, IRoom iRoom, boolean z, boolean z2, boolean z3, boolean z4, String str, int i) {
        String inviterNickname;
        boolean z5;
        boolean z6;
        String strLJJIII;
        String nickName;
        String strLJJIII2;
        String strLJJIII3;
        String str2;
        LiveMode streamType;
        String requestId;
        IMiddlewareHostSocial.InviteFriendsConfig.RoomType roomType;
        String log_pb;
        IBaseUser owner;
        C0C6Q c0c6q;
        Long lValueOf = null;
        if ((i & 1) != 0) {
            inviterNickname = ((IMiddlewareUserService) ServiceManager.LJIIJ(IMiddlewareUserService.class)).user().getCurrentUser().getNickName();
        } else {
            inviterNickname = null;
        }
        if ((i & 32) != 0) {
            z4 = false;
        }
        String str3 = "";
        if ((i & 64) != 0) {
            str = "";
        }
        Intrinsics.checkNotNullParameter(inviteFriendsConfig, "<this>");
        Intrinsics.checkNotNullParameter(inviterNickname, "inviterNickname");
        if (((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).getCurrentScene() == 4) {
            z5 = true;
        } else {
            z5 = false;
        }
        Object objLJFF = C183P.LJFF(C0C6Q.class);
        if ((objLJFF instanceof C0C6Q) && (c0c6q = (C0C6Q) objLJFF) != null && c0c6q.LLLLIL()) {
            z6 = true;
        } else {
            z6 = false;
        }
        inviteFriendsConfig.setTitlePart1(inviterNickname);
        if (z3) {
            if (C310600Bzj.LIZ()) {
                strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f119cd2);
            } else {
                strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f119cd0);
            }
        } else if (z6) {
            strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f11b0d5);
        } else {
            strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f119cd1);
        }
        inviteFriendsConfig.setTitlePart2(strLJJIII);
        Object[] objArr = new Object[1];
        if (iRoom == null || (owner = iRoom.getOwner()) == null || (nickName = owner.getNickName()) == null) {
            nickName = "Unknown";
        }
        objArr[0] = nickName;
        inviteFriendsConfig.setSubtitlePart1(C1621630sBy.LJJIIJ(R.string.__res_0x7f119cce, objArr));
        inviteFriendsConfig.setSubtitlePart2(C1621630sBy.LJJIII(R.string.__res_0x7f119ccf));
        if (z3) {
            if (C310600Bzj.LIZ()) {
                strLJJIII2 = C1621630sBy.LJJIII(R.string.__res_0x7f119cd2);
            } else {
                strLJJIII2 = C1621630sBy.LJJIII(R.string.__res_0x7f119ccc);
            }
        } else if (z6) {
            strLJJIII2 = C1621630sBy.LJJIII(R.string.__res_0x7f11b0d5);
        } else {
            strLJJIII2 = C1621630sBy.LJJIII(R.string.__res_0x7f119ccd);
        }
        inviteFriendsConfig.setHint(strLJJIII2);
        if (z3) {
            strLJJIII3 = C1621630sBy.LJJIII(R.string.__res_0x7f119cca);
        } else {
            strLJJIII3 = C1621630sBy.LJJIII(R.string.__res_0x7f119ccb);
        }
        inviteFriendsConfig.setJoinBtnTextEnabled(strLJJIII3);
        inviteFriendsConfig.setJoinBtnTextDisabled(C1621630sBy.LJJIII(R.string.__res_0x7f119cd3));
        inviteFriendsConfig.setInviteBtnTextEnabled(C1621630sBy.LJJIII(R.string.__res_0x7f11a221));
        inviteFriendsConfig.setInviteBtnTextDisabled(C1621630sBy.LJJIII(R.string.__res_0x7f11a225));
        String strLJJIII4 = C1621630sBy.LJJIII(R.string.__res_0x7f119af5);
        Intrinsics.checkNotNullExpressionValue(strLJJIII4, "getString(...)");
        inviteFriendsConfig.setPanelTitle(strLJJIII4);
        inviteFriendsConfig.setRoom(iRoom);
        String str4 = "audience";
        if (z3) {
            str2 = "ktv";
        } else if (z5) {
            str2 = "audience";
        } else {
            str2 = "radio";
        }
        inviteFriendsConfig.setFunctionType(str2);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        MiddlewareLiveLogger.inst().getFilter(C274780Aj3.class).filter(linkedHashMap);
        MiddlewareLiveLogger.inst().getFilter(IRoom.class).filter(linkedHashMap);
        if (iRoom != null) {
            streamType = iRoom.getStreamType();
        } else {
            streamType = null;
        }
        inviteFriendsConfig.setLiveType(C0C7G.LIZ(streamType));
        inviteFriendsConfig.setEnterFrom("live_detail");
        String str5 = (String) linkedHashMap.get("enter_from_merge");
        if (str5 == null) {
            str5 = "";
        }
        inviteFriendsConfig.setEnterFromMerge(str5);
        String str6 = (String) linkedHashMap.get("enter_method");
        if (str6 == null) {
            str6 = "";
        }
        inviteFriendsConfig.setEnterMethod(str6);
        String str7 = (String) linkedHashMap.get("action_type");
        if (str7 == null) {
            str7 = "";
        }
        inviteFriendsConfig.setActionType(str7);
        String str8 = (String) linkedHashMap.get("video_id");
        if (str8 == null) {
            str8 = "";
        }
        inviteFriendsConfig.setVideoId(str8);
        if (iRoom == null || (requestId = iRoom.getRequestId()) == null) {
            requestId = "";
        }
        inviteFriendsConfig.setRequestId(requestId);
        if (iRoom != null && (log_pb = iRoom.getLog_pb()) != null) {
            str3 = log_pb;
        }
        inviteFriendsConfig.setLogPb(str3);
        inviteFriendsConfig.setShowInnerPush(Boolean.valueOf(z4));
        String str9 = "anchor";
        if (z2) {
            if (Intrinsics.areEqual(C309360Bxj.LJIIJ().isAnchor(), Boolean.TRUE)) {
                str4 = "anchor";
            } else {
                str4 = "link_user";
            }
        }
        inviteFriendsConfig.setUserType(str4);
        if (z3) {
            roomType = IMiddlewareHostSocial.InviteFriendsConfig.RoomType.KTV;
        } else if (z) {
            roomType = IMiddlewareHostSocial.InviteFriendsConfig.RoomType.VOICE_CHAT;
        } else if (z5) {
            roomType = IMiddlewareHostSocial.InviteFriendsConfig.RoomType.AUDIENCE;
        } else {
            roomType = IMiddlewareHostSocial.InviteFriendsConfig.RoomType.VIDEO_CHAT;
        }
        inviteFriendsConfig.setRoomType(roomType);
        Uri.Builder builder = new Uri.Builder();
        Uri.Builder builderAppendQueryParameter = builder.scheme("sslocal").authority("webcast_room").appendQueryParameter("enter_from_merge", "chat").appendQueryParameter("enter_method", "live_cover");
        if (iRoom != null) {
            lValueOf = Long.valueOf(iRoom.getId());
        }
        Uri.Builder builderAppendQueryParameter2 = builderAppendQueryParameter.appendQueryParameter("room_id", String.valueOf(lValueOf)).appendQueryParameter("auto_link_mic", "true").appendQueryParameter("action", str).appendQueryParameter("is_strong_reach", "true").appendQueryParameter("from_user_id", ((IMiddlewareUserService) ServiceManager.LJIIJ(IMiddlewareUserService.class)).user().getCurrentUserIdStr()).appendQueryParameter("from_sec_uid", ((IMiddlewareUserService) ServiceManager.LJIIJ(IMiddlewareUserService.class)).user().getCurrentUser().getSecUid());
        if (!Intrinsics.areEqual(C309360Bxj.LJIIJ().isAnchor(), Boolean.TRUE)) {
            if (!LinkPanelUtilKt.LJJIJIIJIL()) {
                str9 = "link_user";
            } else {
                str9 = "admin";
            }
        }
        builderAppendQueryParameter2.appendQueryParameter("from_user_type", str9);
        if (C310600Bzj.LIZ()) {
            builder.appendQueryParameter("apply_type", String.valueOf(LinkApplyType.REAL_TIME_CHORUS_INVITE.getValue()));
        }
        inviteFriendsConfig.setSchema(builder.build().toString());
    }
}
