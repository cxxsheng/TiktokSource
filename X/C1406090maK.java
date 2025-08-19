package X;

import android.content.Intent;
import com.ss.android.ugc.aweme.closefriends.moment3.container.route.MomentFeedPageParam;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0maK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1406090maK {
    public static MomentFeedPageParam LIZ(Intent intent, Function0 provider) {
        boolean booleanExtra;
        Intrinsics.checkNotNullParameter(provider, "provider");
        MomentFeedPageParam momentFeedPageParam = (MomentFeedPageParam) provider.invoke();
        if (intent != null) {
            momentFeedPageParam.setShowShareAnimEnter(intent.getBooleanExtra("show_share_anim_enter", false));
            momentFeedPageParam.setShowShareAnimExit(intent.getBooleanExtra("show_share_anim_exit", false));
            momentFeedPageParam.setTransitionScene(intent.getIntExtra("transition_scene", 0));
            momentFeedPageParam.setPreviousPage(intent.getStringExtra("previous_page"));
            momentFeedPageParam.setEnterType(intent.getStringExtra("enter_type"));
            momentFeedPageParam.setUserId(intent.getStringExtra("user_id"));
            momentFeedPageParam.setUserTimeStamp(Long.valueOf(intent.getLongExtra("time_stamp", 0L)));
            momentFeedPageParam.setInsertedAwemeId(intent.getStringExtra("aweme_id"));
            String stringExtra = intent.getStringExtra("event_type");
            if (stringExtra == null) {
                stringExtra = "close_friends_moment";
            }
            momentFeedPageParam.setEventType(stringExtra);
            momentFeedPageParam.setPageType(intent.getIntExtra("page_type", 35000));
            momentFeedPageParam.setEnterFrom(intent.getStringExtra("enter_from"));
            momentFeedPageParam.setShootEnterFrom(intent.getStringExtra("shoot_enter_from"));
            momentFeedPageParam.setFromMomentTab(Boolean.valueOf(intent.getBooleanExtra("is_from_moment_tab", false)));
            momentFeedPageParam.setClickEntryTimeStamp(intent.getLongExtra("click_entry_time_stamp", System.currentTimeMillis()));
            momentFeedPageParam.setCommentCid(intent.getStringExtra("cid"));
            momentFeedPageParam.setCommentTab(intent.getStringExtra("comment_panel"));
            momentFeedPageParam.setCommentListTab(intent.getIntExtra("comment_list_tab", 0));
            momentFeedPageParam.setHeadCount(Integer.valueOf(intent.getIntExtra("head_count", 0)));
            momentFeedPageParam.setBackToMessage(intent.getStringExtra("is_back_to_message"));
            momentFeedPageParam.setCircleSource(intent.getStringExtra("circle_source"));
            momentFeedPageParam.setColorRingReadStatus(intent.getIntExtra("color_ring_status", 0));
            String stringExtra2 = intent.getStringExtra("open_visitor_panel");
            if (Intrinsics.areEqual(stringExtra2, "true")) {
                booleanExtra = true;
            } else if (Intrinsics.areEqual(stringExtra2, "false")) {
                booleanExtra = false;
            } else {
                booleanExtra = intent.getBooleanExtra("open_visitor_panel", false);
            }
            momentFeedPageParam.setShouldOpenVisitorPanel(booleanExtra);
            momentFeedPageParam.setFromDiggNotice(intent.getBooleanExtra("is_from_moment_digg_notice", false));
            String stringExtra3 = intent.getStringExtra("enter_method");
            if (stringExtra3 != null && stringExtra3.length() != 0) {
                momentFeedPageParam.setEnterMethodValue(stringExtra3);
            }
        }
        return momentFeedPageParam;
    }
}
