package X;

import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.profile.model.User;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1AWD, reason: invalid class name */
/* loaded from: classes42.dex */
public final class C1AWD {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZJ(int i, int i2, String str, String str2) {
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        if (str == null) {
            str = "";
        }
        eventMapBuilderNewBuilder.appendParam("aid", str);
        eventMapBuilderNewBuilder.appendParam("enter_from", str2);
        eventMapBuilderNewBuilder.appendParam("is_success", i);
        eventMapBuilderNewBuilder.appendParam("error_code", i2);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("send_gold_get_gift_panel", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.incentive_social.sendgold.SendGoldEvent", "com.ss.android.ugc.incentive_social.sendgold.SendGoldEvent", "getGiftPanelEvent", "(Ljava/lang/String;Ljava/lang/String;II)V", "0");
    }

    public static void LJFF(String str, String str2, String str3, String str4) {
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        if (str == null) {
            str = "";
        }
        eventMapBuilderNewBuilder.appendParam("enter_from", str);
        if (str2 == null) {
            str2 = "";
        }
        eventMapBuilderNewBuilder.appendParam("author_id", str2);
        if (str3 == null) {
            str3 = "";
        }
        eventMapBuilderNewBuilder.appendParam("item_id", str3);
        eventMapBuilderNewBuilder.appendParam("show_content", str4);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("send_gold_coins_dynamic_effect_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.incentive_social.sendgold.SendGoldEvent", "com.ss.android.ugc.incentive_social.sendgold.SendGoldEvent", "sendGoldCoinsEffectShow", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "0");
    }

    public static void LJI(int i, String str, String str2, String str3) {
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        if (str == null) {
            str = "";
        }
        eventMapBuilderNewBuilder.appendParam("enter_from", str);
        if (str2 == null) {
            str2 = "";
        }
        eventMapBuilderNewBuilder.appendParam("author_id", str2);
        if (str3 == null) {
            str3 = "";
        }
        eventMapBuilderNewBuilder.appendParam("item_id", str3);
        eventMapBuilderNewBuilder.appendParam("is_from_task_list", i);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("send_gold_coins_success", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.incentive_social.sendgold.SendGoldEvent", "com.ss.android.ugc.incentive_social.sendgold.SendGoldEvent", "sendGoldCoinsSuccessEvent", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;I)V", "0");
    }

    public static void LJII(String str, int i, int i2, Aweme aweme) {
        String aid;
        String authorUid;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("error_code", i2);
        eventMapBuilderNewBuilder.appendParam("is_from_task_list", i);
        if (aweme == null || (aid = aweme.getAid()) == null) {
            aid = "";
        }
        eventMapBuilderNewBuilder.appendParam("item_id", aid);
        if (aweme == null || (authorUid = aweme.getAuthorUid()) == null) {
            authorUid = "";
        }
        eventMapBuilderNewBuilder.appendParam("author_id", authorUid);
        if (str == null) {
            str = "";
        }
        eventMapBuilderNewBuilder.appendParam("enter_from", str);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("rd_send_gold_coins_failed", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.incentive_social.sendgold.SendGoldEvent", "com.ss.android.ugc.incentive_social.sendgold.SendGoldEvent", "sendGoldFailEvent", "(Lcom/ss/android/ugc/aweme/feed/model/Aweme;Ljava/lang/String;II)V", "0");
    }

    public static void LJ(int i, String str, String str2, String str3, String str4) {
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        if (str == null) {
            str = "";
        }
        eventMapBuilderNewBuilder.appendParam("enter_from", str);
        if (str2 == null) {
            str2 = "";
        }
        eventMapBuilderNewBuilder.appendParam("author_id", str2);
        if (str3 == null) {
            str3 = "";
        }
        eventMapBuilderNewBuilder.appendParam("item_id", str3);
        eventMapBuilderNewBuilder.appendParam("is_from_task_list", i);
        eventMapBuilderNewBuilder.appendParam("button_content", str4);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("send_gold_coins_click", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.incentive_social.sendgold.SendGoldEvent", "com.ss.android.ugc.incentive_social.sendgold.SendGoldEvent", "sendGoldCoinsClickEvent", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)V", "0");
    }

    public static void LIZ(int i, int i2, String str, String str2, String str3, boolean z) {
        int i3;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("aid", str);
        eventMapBuilderNewBuilder.appendParam("author_id", str2);
        if (str3 == null) {
            str3 = "";
        }
        eventMapBuilderNewBuilder.appendParam("enter_from", str3);
        if (z) {
            i3 = 1;
        } else {
            i3 = 0;
        }
        eventMapBuilderNewBuilder.appendParam("is_video_deleted", i3);
        eventMapBuilderNewBuilder.appendParam("is_success", i);
        eventMapBuilderNewBuilder.appendParam("error_code", i2);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("comment_board_fetch_gold_list", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.incentive_social.sendgold.SendGoldEvent", "com.ss.android.ugc.incentive_social.sendgold.SendGoldEvent", "commentBoardFetchGoldListEvent", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZII)V", "0");
    }

    public static void LIZIZ(String str, String str2, String str3, String str4, String str5, boolean z) {
        int i;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        if (str == null) {
            str = "";
        }
        eventMapBuilderNewBuilder.appendParam("aid", str);
        if (str2 == null) {
            str2 = "";
        }
        eventMapBuilderNewBuilder.appendParam("author_id", str2);
        if (str3 == null) {
            str3 = "";
        }
        eventMapBuilderNewBuilder.appendParam("gift_uid", str3);
        if (str4 == null) {
            str4 = "";
        }
        eventMapBuilderNewBuilder.appendParam("receive_gift_uid", str4);
        if (z) {
            i = 1;
        } else {
            i = 0;
        }
        eventMapBuilderNewBuilder.appendParam("is_video_deleted", i);
        eventMapBuilderNewBuilder.appendParam("cell_list_content", str5);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("comment_board_send_gold_network_fail", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.incentive_social.sendgold.SendGoldEvent", "com.ss.android.ugc.incentive_social.sendgold.SendGoldEvent", "commentBoardSendGoldNetworkFailEvent", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;)V", "0");
    }

    public static void LJIIIZ(Aweme aweme, C2184761AVr item, boolean z, String str, String cellListContent, String str2, String str3, String str4) {
        String uid;
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(item, "item");
        Intrinsics.checkNotNullParameter(cellListContent, "cellListContent");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        String strLIZLLL = item.LIZLLL();
        String str5 = "";
        if (strLIZLLL == null) {
            strLIZLLL = "";
        }
        eventMapBuilderNewBuilder.appendParam("cell_id", strLIZLLL);
        eventMapBuilderNewBuilder.appendParam("enter_from", str);
        eventMapBuilderNewBuilder.appendParam("from_page", str);
        if (str2 == null) {
            str2 = "";
        }
        eventMapBuilderNewBuilder.appendParam("tab_name", str2);
        eventMapBuilderNewBuilder.appendParam("is_author", z ? 1 : 0);
        String aid = aweme.getAid();
        if (aid == null) {
            aid = "";
        }
        eventMapBuilderNewBuilder.appendParam("item_id", aid);
        String authorUid = aweme.getAuthorUid();
        if (authorUid == null) {
            authorUid = "";
        }
        eventMapBuilderNewBuilder.appendParam("author_id", authorUid);
        eventMapBuilderNewBuilder.appendParam("cell_list_content", cellListContent);
        eventMapBuilderNewBuilder.appendParam("section", str3);
        User userLJFF = item.LJFF();
        if (userLJFF != null && (uid = userLJFF.getUid()) != null) {
            str5 = uid;
        }
        eventMapBuilderNewBuilder.appendParam("cell_user_id", str5);
        eventMapBuilderNewBuilder.appendParam("left_cell_list_content", str4);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("comment_board_cell_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.incentive_social.sendgold.SendGoldEvent", "com.ss.android.ugc.incentive_social.sendgold.SendGoldEvent", "sendGoldItemShowEvent", "(Lcom/ss/android/ugc/aweme/feed/model/Aweme;Lcom/ss/android/ugc/aweme/goldbooster_api/sendgold/model/GoldInteractionItem;ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "0");
    }

    public static void LIZLLL(String str, int i, String str2, String str3, String str4, int i2, int i3, String str5, String str6) {
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        if (str == null) {
            str = "";
        }
        eventMapBuilderNewBuilder.appendParam("enter_from", str);
        if (str2 == null) {
            str2 = "";
        }
        eventMapBuilderNewBuilder.appendParam("author_id", str2);
        if (str3 == null) {
            str3 = "";
        }
        eventMapBuilderNewBuilder.appendParam("item_id", str3);
        eventMapBuilderNewBuilder.appendParam("amount", i);
        eventMapBuilderNewBuilder.appendParam("previous_amount", i2);
        eventMapBuilderNewBuilder.appendParam("is_free", i3);
        if (str4 == null) {
            str4 = "";
        }
        eventMapBuilderNewBuilder.appendParam("click_location", str4);
        if (str5 == null) {
            str5 = "";
        }
        eventMapBuilderNewBuilder.appendParam("send_button_content", str5);
        if (str6 == null) {
            str6 = "";
        }
        eventMapBuilderNewBuilder.appendParam("send_type", str6);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("send_gold_coins_board_click", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.incentive_social.sendgold.SendGoldEvent", "com.ss.android.ugc.incentive_social.sendgold.SendGoldEvent", "sendGoldCoinsBoardClickEvent", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;IIILjava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "0");
    }

    public static void LJIIIIZZ(Aweme aweme, C2184761AVr c2184761AVr, boolean z, String str, String cellListContent, String str2, int i, String str3, String str4) {
        String strLIZLLL;
        String aid;
        String authorUid;
        String uid;
        User userLJFF;
        Intrinsics.checkNotNullParameter(cellListContent, "cellListContent");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        if (c2184761AVr == null || (strLIZLLL = c2184761AVr.LIZLLL()) == null) {
            strLIZLLL = "";
        }
        eventMapBuilderNewBuilder.appendParam("cell_id", strLIZLLL);
        eventMapBuilderNewBuilder.appendParam("enter_from", str);
        eventMapBuilderNewBuilder.appendParam("from_page", str);
        if (str2 == null) {
            str2 = "";
        }
        eventMapBuilderNewBuilder.appendParam("tab_name", str2);
        eventMapBuilderNewBuilder.appendParam("is_author", z ? 1 : 0);
        if (aweme == null || (aid = aweme.getAid()) == null) {
            aid = "";
        }
        eventMapBuilderNewBuilder.appendParam("item_id", aid);
        if (aweme == null || (authorUid = aweme.getAuthorUid()) == null) {
            authorUid = "";
        }
        eventMapBuilderNewBuilder.appendParam("author_id", authorUid);
        eventMapBuilderNewBuilder.appendParam("cell_list_content", cellListContent);
        eventMapBuilderNewBuilder.appendParam("is_success", i);
        if (c2184761AVr == null || (userLJFF = c2184761AVr.LJFF()) == null || (uid = userLJFF.getUid()) == null) {
            uid = "";
        }
        eventMapBuilderNewBuilder.appendParam("cell_user_id", uid);
        if (str3 == null) {
            str3 = "";
        }
        eventMapBuilderNewBuilder.appendParam("click_location", str3);
        if (str4 == null) {
            str4 = "null";
        }
        eventMapBuilderNewBuilder.appendParam("left_cell_list_content", str4);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("comment_board_cell_click", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.incentive_social.sendgold.SendGoldEvent", "com.ss.android.ugc.incentive_social.sendgold.SendGoldEvent", "sendGoldItemClickEvent", "(Lcom/ss/android/ugc/aweme/feed/model/Aweme;Lcom/ss/android/ugc/aweme/goldbooster_api/sendgold/model/GoldInteractionItem;ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;)V", "0");
    }
}
