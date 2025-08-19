package X;

import android.text.TextUtils;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.base.model.user.UserIdCompat;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.event.UserProfileEvent;
import com.bytedance.android.livesdk.interactivity.api.comment.event.OpenInputSource;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdk.user.LiveFollowExtraInfoHelper;
import com.bytedance.android.livesdk.user.LiveFollowScene;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0rGQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1585950rGQ {
    public static final /* synthetic */ int LIZ = 0;

    public static boolean LIZ(User user) {
        String currentUserIdStr;
        InterfaceC1485280oe3 interfaceC1485280oe3User;
        IUserService iUserService = (IUserService) ServiceManager.getService(IUserService.class);
        if (iUserService != null && (interfaceC1485280oe3User = iUserService.user()) != null) {
            currentUserIdStr = interfaceC1485280oe3User.getCurrentUserIdStr();
        } else {
            currentUserIdStr = null;
        }
        String idStr = user.getIdStr();
        Intrinsics.checkNotNullExpressionValue(idStr, "getIdStr(...)");
        return UserIdCompat.Companion.compareEqual(currentUserIdStr, idStr);
    }

    public static void LIZLLL(User user) {
        Intrinsics.checkNotNullParameter(user, "user");
        UserProfileEvent userProfileEvent = new UserProfileEvent(user);
        userProfileEvent.mReportTypeForLog = "data_card_audience";
        userProfileEvent.setForceSecret(!LIZ(user));
        userProfileEvent.fromRoomChannelType = 1;
        userProfileEvent.setExtraFollowParams(LiveFollowExtraInfoHelper.getFollowExtraParamsMap(LiveFollowScene.PROFILE_PUBLIC_SCREEN));
        RxBus.LIZJ().LIZ(userProfileEvent);
    }

    public static void LJ(User user) {
        Intrinsics.checkNotNullParameter(user, "user");
        UserProfileEvent userProfileEvent = new UserProfileEvent(user);
        userProfileEvent.mSource = "room_channel_panel";
        userProfileEvent.setForceSecret(!LIZ(user));
        userProfileEvent.fromRoomChannelType = 1;
        userProfileEvent.setExtraFollowParams(LiveFollowExtraInfoHelper.getFollowExtraParamsMap(LiveFollowScene.PROFILE_PUBLIC_SCREEN));
        RxBus.LIZJ().LIZ(userProfileEvent);
    }

    public static void LIZJ(User user, long j, long j2) {
        Intrinsics.checkNotNullParameter(user, "user");
        String strLIZIZ = C1587960rJf.LIZIZ(user);
        Intrinsics.checkNotNullExpressionValue(strLIZIZ, "getUserName(...)");
        C1575430qzS c1575430qzS = new C1575430qzS("message", 2, user.getIdString(), j, false, strLIZIZ, user.getWebcastId());
        c1575430qzS.LJIIIZ = user;
        C1575390qzO c1575390qzO = new C1575390qzO(strLIZIZ);
        c1575390qzO.LJ = c1575430qzS;
        c1575390qzO.LJIIL = 1;
        c1575390qzO.LJIIJJI = OpenInputSource.LongPressMessage;
        c1575390qzO.LJIILIIL = j2;
        RxBus.LIZJ().LIZ(c1575390qzO);
    }

    public static void LIZIZ(User user, long j, String content) {
        C076L c076l;
        Intrinsics.checkNotNullParameter(user, "user");
        Intrinsics.checkNotNullParameter(content, "content");
        UserProfileEvent userProfileEvent = new UserProfileEvent(user);
        userProfileEvent.mSource = "personal_profile";
        userProfileEvent.mReportTypeForLog = "data_card_audience";
        if (!TextUtils.isEmpty(user.getSecUid())) {
            c076l = new C076L(user.getSecUid(), content, j, 4, user.getWebcastId());
        } else {
            c076l = new C076L(user.getIdStr(), content, j, 4, user.getWebcastId());
        }
        userProfileEvent.mCommentReportModel = c076l;
        userProfileEvent.setForceSecret(!LIZ(user));
        userProfileEvent.fromRoomChannelType = 1;
        userProfileEvent.setExtraFollowParams(LiveFollowExtraInfoHelper.getFollowExtraParamsMap(LiveFollowScene.PROFILE_PUBLIC_SCREEN));
        RxBus.LIZJ().LIZ(userProfileEvent);
    }
}
