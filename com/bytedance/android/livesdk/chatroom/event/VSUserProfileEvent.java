package com.bytedance.android.livesdk.chatroom.event;

import X.C074N;
import X.C074O;
import com.bytedance.android.live.base.model.user.User;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public final class VSUserProfileEvent extends UserProfileEvent {
    public C074O vsCommentReportModel;
    public static final C074N Companion = new Object() { // from class: X.074N
    };
    public static final List<String> VALID_CLICK_POS = CollectionsKt__CollectionsKt.mutableListOf("gift_area", "comment_area", "bottom_right", "upper_left");
    public static final List<String> CLICK_POS_JSB = CollectionsKt__CollectionsKt.mutableListOf("song_list_board_card", "song_list_board_multi_popup_card");

    public final C074O getVsCommentReportModel() {
        return this.vsCommentReportModel;
    }

    public final void setVsCommentReportModel(C074O c074o) {
        this.vsCommentReportModel = c074o;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VSUserProfileEvent(String userId) {
        super(userId);
        Intrinsics.checkNotNullParameter(userId, "userId");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public VSUserProfileEvent(User user) {
        Intrinsics.checkNotNullParameter(user, "user");
        String idStr = user.getIdStr();
        Intrinsics.checkNotNullExpressionValue(idStr, "getIdStr(...)");
        this(idStr);
        this.user = user;
        this.secUserId = user.getSecUid();
    }

    @JvmStatic
    public static final VSUserProfileEvent fromUserProfileEvent(UserProfileEvent event) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(event, "event");
        String userIdStr = event.getUserIdStr();
        Intrinsics.checkNotNullExpressionValue(userIdStr, "getUserIdStr(...)");
        VSUserProfileEvent vSUserProfileEvent = new VSUserProfileEvent(userIdStr);
        vSUserProfileEvent.user = event.user;
        vSUserProfileEvent.mClickUserPosition = event.mClickUserPosition;
        vSUserProfileEvent.isFromRecommendDialog = event.isFromRecommendDialog;
        vSUserProfileEvent.secUserId = event.secUserId;
        vSUserProfileEvent.interactLogLabel = event.interactLogLabel;
        vSUserProfileEvent.mEventModule = event.mEventModule;
        vSUserProfileEvent.mSource = event.mSource;
        vSUserProfileEvent.mReportSource = event.mReportSource;
        vSUserProfileEvent.mReportTypeForLog = event.mReportTypeForLog;
        vSUserProfileEvent.mCommentReportModel = event.mCommentReportModel;
        vSUserProfileEvent.order = event.order;
        vSUserProfileEvent.showSendGift = event.showSendGift;
        vSUserProfileEvent.setFallbackFromLynx(event.isFallbackFromLynx());
        vSUserProfileEvent.vsFollowPosition = event.vsFollowPosition;
        vSUserProfileEvent.toCommentCategory = event.toCommentCategory;
        vSUserProfileEvent.isFromUserNickname = event.isFromUserNickname;
        vSUserProfileEvent.toDiscussionBoardCommentId = event.toDiscussionBoardCommentId;
        vSUserProfileEvent.requestPage = event.requestPage;
        vSUserProfileEvent.reportType = event.reportType;
        return vSUserProfileEvent;
    }
}
