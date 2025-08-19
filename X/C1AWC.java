package X;

import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeLiteStruct;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.utils.AwemeUtils;
import com.ss.ugc.aweme.AwemeLiteInteractionStruct;

/* renamed from: X.1AWC, reason: invalid class name */
/* loaded from: classes42.dex */
public final class C1AWC {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(int i, Aweme aweme, boolean z) {
        String aid;
        int i2;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        if (aweme == null || (aid = aweme.getAid()) == null) {
            aid = "";
        }
        eventMapBuilderNewBuilder.appendParam("item_id", aid);
        if (z) {
            i2 = 1;
        } else {
            i2 = 0;
        }
        eventMapBuilderNewBuilder.appendParam("is_success", i2);
        eventMapBuilderNewBuilder.appendParam("error_code", i);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("comment_board_fetch_gold_like_list", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.incentive_social.goldlike.GoldLikeEvent", "com.ss.android.ugc.incentive_social.goldlike.GoldLikeEvent", "fetchGoldLikeListEvent", "(Lcom/ss/android/ugc/aweme/feed/model/Aweme;ZI)V", "0");
    }

    public static void LJI(int i, Aweme aweme, boolean z) {
        String aid;
        int i2;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        if (aweme == null || (aid = aweme.getAid()) == null) {
            aid = "";
        }
        eventMapBuilderNewBuilder.appendParam("item_id", aid);
        if (z) {
            i2 = 1;
        } else {
            i2 = 0;
        }
        eventMapBuilderNewBuilder.appendParam("is_success", i2);
        eventMapBuilderNewBuilder.appendParam("error_code", i);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("request_gold_like", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.incentive_social.goldlike.GoldLikeEvent", "com.ss.android.ugc.incentive_social.goldlike.GoldLikeEvent", "requestGoldLikeListEvent", "(Lcom/ss/android/ugc/aweme/feed/model/Aweme;ZI)V", "0");
    }

    public static void LIZIZ(String str, Aweme aweme, String str2) {
        int i;
        AwemeLiteStruct liteInfoV2;
        AwemeLiteInteractionStruct awemeLiteInteractionStruct;
        String aid;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        AwemeUtils.LIZ.getClass();
        eventMapBuilderNewBuilder.appendParam("enter_from", AwemeUtils.LIZ());
        String str3 = "";
        if (str == null) {
            str = "";
        }
        eventMapBuilderNewBuilder.appendParam("author_id", str);
        if (aweme != null && (aid = aweme.getAid()) != null) {
            str3 = aid;
        }
        eventMapBuilderNewBuilder.appendParam("item_id", str3);
        eventMapBuilderNewBuilder.appendParam("is_from_task_list", AwemeUtils.LJ() ? 1 : 0);
        eventMapBuilderNewBuilder.appendParam("show_location", str2);
        if (aweme != null && (liteInfoV2 = aweme.getLiteInfoV2()) != null && (awemeLiteInteractionStruct = liteInfoV2.awemeLiteInteractionInfo) != null) {
            i = awemeLiteInteractionStruct.giftType;
        } else {
            i = -1;
        }
        eventMapBuilderNewBuilder.appendParam("type", i);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("gold_coins_like_click", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.incentive_social.goldlike.GoldLikeEvent", "com.ss.android.ugc.incentive_social.goldlike.GoldLikeEvent", "goldCoinsLikeClickEvent", "(Ljava/lang/String;Lcom/ss/android/ugc/aweme/feed/model/Aweme;Ljava/lang/String;)V", "0");
    }

    public static void LJ(String str, Aweme aweme, String str2) {
        int i;
        AwemeLiteStruct liteInfoV2;
        AwemeLiteInteractionStruct awemeLiteInteractionStruct;
        String aid;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        AwemeUtils.LIZ.getClass();
        eventMapBuilderNewBuilder.appendParam("enter_from", AwemeUtils.LIZ());
        String str3 = "";
        if (str == null) {
            str = "";
        }
        eventMapBuilderNewBuilder.appendParam("author_id", str);
        if (aweme != null && (aid = aweme.getAid()) != null) {
            str3 = aid;
        }
        eventMapBuilderNewBuilder.appendParam("item_id", str3);
        eventMapBuilderNewBuilder.appendParam("is_from_task_list", AwemeUtils.LJ() ? 1 : 0);
        eventMapBuilderNewBuilder.appendParam("show_location", str2);
        if (aweme != null && (liteInfoV2 = aweme.getLiteInfoV2()) != null && (awemeLiteInteractionStruct = liteInfoV2.awemeLiteInteractionInfo) != null) {
            i = awemeLiteInteractionStruct.giftType;
        } else {
            i = -1;
        }
        eventMapBuilderNewBuilder.appendParam("type", i);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("gold_coins_like_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.incentive_social.goldlike.GoldLikeEvent", "com.ss.android.ugc.incentive_social.goldlike.GoldLikeEvent", "goldCoinsLikeShowEvent", "(Ljava/lang/String;Lcom/ss/android/ugc/aweme/feed/model/Aweme;Ljava/lang/String;)V", "0");
    }

    public static void LIZLLL(String str, int i, Aweme aweme, String str2) {
        int i2;
        AwemeLiteStruct liteInfoV2;
        AwemeLiteInteractionStruct awemeLiteInteractionStruct;
        String aid;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        AwemeUtils.LIZ.getClass();
        eventMapBuilderNewBuilder.appendParam("enter_from", AwemeUtils.LIZ());
        String str3 = "";
        if (str == null) {
            str = "";
        }
        eventMapBuilderNewBuilder.appendParam("author_id", str);
        if (aweme != null && (aid = aweme.getAid()) != null) {
            str3 = aid;
        }
        eventMapBuilderNewBuilder.appendParam("item_id", str3);
        eventMapBuilderNewBuilder.appendParam("is_first_show", i);
        eventMapBuilderNewBuilder.appendParam("is_from_task_list", AwemeUtils.LJ() ? 1 : 0);
        eventMapBuilderNewBuilder.appendParam("show_location", str2);
        if (aweme != null && (liteInfoV2 = aweme.getLiteInfoV2()) != null && (awemeLiteInteractionStruct = liteInfoV2.awemeLiteInteractionInfo) != null) {
            i2 = awemeLiteInteractionStruct.giftType;
        } else {
            i2 = -1;
        }
        eventMapBuilderNewBuilder.appendParam("type", i2);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("gold_coins_like_confirm_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.incentive_social.goldlike.GoldLikeEvent", "com.ss.android.ugc.incentive_social.goldlike.GoldLikeEvent", "goldCoinsLikeConfirmShowEvent", "(Ljava/lang/String;Lcom/ss/android/ugc/aweme/feed/model/Aweme;ILjava/lang/String;)V", "0");
    }

    public static void LIZJ(int i, String str, String str2, Aweme aweme, int i2, String str3) {
        int i3;
        AwemeLiteStruct liteInfoV2;
        AwemeLiteInteractionStruct awemeLiteInteractionStruct;
        String aid;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        AwemeUtils.LIZ.getClass();
        eventMapBuilderNewBuilder.appendParam("enter_from", AwemeUtils.LIZ());
        String str4 = "";
        if (str == null) {
            str = "";
        }
        eventMapBuilderNewBuilder.appendParam("author_id", str);
        if (aweme != null && (aid = aweme.getAid()) != null) {
            str4 = aid;
        }
        eventMapBuilderNewBuilder.appendParam("item_id", str4);
        eventMapBuilderNewBuilder.appendParam("click_location", str2);
        eventMapBuilderNewBuilder.appendParam("is_first_show", i);
        eventMapBuilderNewBuilder.appendParam("not_prompt_again", i2);
        eventMapBuilderNewBuilder.appendParam("is_from_task_list", AwemeUtils.LJ() ? 1 : 0);
        eventMapBuilderNewBuilder.appendParam("show_location", str3);
        if (aweme != null && (liteInfoV2 = aweme.getLiteInfoV2()) != null && (awemeLiteInteractionStruct = liteInfoV2.awemeLiteInteractionInfo) != null) {
            i3 = awemeLiteInteractionStruct.giftType;
        } else {
            i3 = -1;
        }
        eventMapBuilderNewBuilder.appendParam("type", i3);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("gold_coins_like_confirm_click", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.incentive_social.goldlike.GoldLikeEvent", "com.ss.android.ugc.incentive_social.goldlike.GoldLikeEvent", "goldCoinsLikeConfirmClickEvent", "(Ljava/lang/String;Lcom/ss/android/ugc/aweme/feed/model/Aweme;Ljava/lang/String;IILjava/lang/String;)V", "0");
    }

    public static void LJFF(Aweme aweme, User user, boolean z, boolean z2, String str, String str2, String str3) {
        String aid;
        String uid;
        String aid2;
        String authorUid;
        String uid2;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        StringBuilder sb = new StringBuilder();
        String str4 = "";
        if (aweme == null || (aid = aweme.getAid()) == null) {
            aid = "";
        }
        sb.append(aid);
        sb.append('_');
        if (user == null || (uid = user.getUid()) == null) {
            uid = "";
        }
        sb.append(uid);
        eventMapBuilderNewBuilder.appendParam("cell_id", sb.toString());
        AwemeUtils.LIZ.getClass();
        eventMapBuilderNewBuilder.appendParam("enter_from", AwemeUtils.LIZ());
        if (str == null) {
            str = "";
        }
        eventMapBuilderNewBuilder.appendParam("from_page", str);
        if (str3 == null) {
            str3 = "";
        }
        eventMapBuilderNewBuilder.appendParam("tab_name", str3);
        eventMapBuilderNewBuilder.appendParam("is_author", z ? 1 : 0);
        if (aweme == null || (aid2 = aweme.getAid()) == null) {
            aid2 = "";
        }
        eventMapBuilderNewBuilder.appendParam("item_id", aid2);
        if (aweme == null || (authorUid = aweme.getAuthorUid()) == null) {
            authorUid = "";
        }
        eventMapBuilderNewBuilder.appendParam("author_id", authorUid);
        eventMapBuilderNewBuilder.appendParam("cell_list_content", str2);
        eventMapBuilderNewBuilder.appendParam("is_success", z2 ? 1 : 0);
        if (user != null && (uid2 = user.getUid()) != null) {
            str4 = uid2;
        }
        eventMapBuilderNewBuilder.appendParam("cell_user_id", str4);
        eventMapBuilderNewBuilder.appendParam("click_location", "right_button");
        eventMapBuilderNewBuilder.appendParam("left_cell_list_content", "null");
        TrackerAttributionWrapper.mobClickHelperOnEventV3("comment_board_cell_click", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.incentive_social.goldlike.GoldLikeEvent", "com.ss.android.ugc.incentive_social.goldlike.GoldLikeEvent", "goldLikeCommentBoardCellClickEvent", "(Lcom/ss/android/ugc/aweme/feed/model/Aweme;Lcom/ss/android/ugc/aweme/profile/model/User;ZZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "0");
    }
}
