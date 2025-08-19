package X;

import android.text.TextUtils;
import com.bytedance.android.live.base.model.message.IBaseLiveMessage;
import com.bytedance.android.live.base.model.message.IChatMessage;
import com.bytedance.android.live.base.model.message.ICommonChatMessage;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.core.setting.SettingKey;
import com.bytedance.android.livesdk.chatroom.event.UserProfileEvent;
import com.bytedance.android.livesdk.user.LiveFollowExtraInfoHelper;
import com.bytedance.android.livesdk.user.LiveFollowScene;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0rIG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1587090rIG {
    public static UserProfileEvent LIZ(IBaseLiveMessage message, IBaseUser user, boolean z) {
        String chatContent;
        IChatMessage iChatMessage;
        String chatContent2;
        IChatMessage iChatMessage2;
        boolean zIntercomHideUserCard;
        ICommonChatMessage iCommonChatMessage;
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(user, "user");
        UserProfileEvent userProfileEvent = new UserProfileEvent(user);
        userProfileEvent.mSource = "personal_profile";
        userProfileEvent.setClickUserPosition("personal_profile");
        userProfileEvent.forceShowToast = z;
        userProfileEvent.setExtraFollowParams(LiveFollowExtraInfoHelper.getFollowExtraParamsMap(LiveFollowScene.PROFILE_PUBLIC_SCREEN));
        boolean z2 = message instanceof IChatMessage;
        String strLIZLLL = null;
        if (z2 || new SettingKey<Boolean>() { // from class: X.081g
            {
                Boolean bool = Boolean.FALSE;
            }
        }.getValue().booleanValue()) {
            if (TextUtils.isEmpty(user.getSecUid())) {
                String idString = user.getIdString();
                if (z2 && (iChatMessage2 = (IChatMessage) message) != null) {
                    chatContent2 = iChatMessage2.getChatContent();
                } else {
                    chatContent2 = null;
                }
                userProfileEvent.mCommentReportModel = new C076L(idString, chatContent2, message.getMessageId(), 1, user.getWebcastId());
            } else {
                String secUid = user.getSecUid();
                if (z2 && (iChatMessage = (IChatMessage) message) != null) {
                    chatContent = iChatMessage.getChatContent();
                } else {
                    chatContent = null;
                }
                userProfileEvent.mCommentReportModel = new C076L(secUid, chatContent, message.getMessageId(), 1, user.getWebcastId());
            }
            InterfaceC1594020rTR.LLLII.getClass();
            if (C1577500r2n.LIZ(message) != null) {
                C076L c076l = userProfileEvent.mCommentReportModel;
                InterfaceC1594020rTR interfaceC1594020rTRLIZ = C1577500r2n.LIZ(message);
                if (interfaceC1594020rTRLIZ != null) {
                    strLIZLLL = interfaceC1594020rTRLIZ.LIZLLL();
                }
                c076l.LJII(strLIZLLL);
            }
            userProfileEvent.setReportObject("Comment");
        }
        if (message.isFromOtherIntercomRoom()) {
            userProfileEvent.setFromOtherIntercomRoom(true);
            if ((message instanceof ICommonChatMessage) && (iCommonChatMessage = (ICommonChatMessage) message) != null) {
                zIntercomHideUserCard = iCommonChatMessage.intercomHideUserCard();
            } else {
                zIntercomHideUserCard = false;
            }
            userProfileEvent.setIntercomHideUserCard(zIntercomHideUserCard);
        }
        userProfileEvent.addProfileShowExtraLog("comment_enter_position", "comment_user");
        userProfileEvent.mClickFromMessage = message;
        return userProfileEvent;
    }
}
