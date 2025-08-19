package X;

import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0dwd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1073960dwd {
    public static final C1073960dwd LIZ = new C1073960dwd();

    public static void LIZ(int i, int i2, String eventType, String aid, String uid) {
        String str;
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        Intrinsics.checkNotNullParameter(aid, "aid");
        Intrinsics.checkNotNullParameter(uid, "uid");
        HashMap map = new HashMap();
        map.put("enter_from", eventType);
        map.put("group_id", aid);
        map.put("author_id", uid);
        String str2 = "";
        if (i != 1) {
            if (i != 2) {
                str = "";
            } else {
                str = "comment_box";
            }
        } else {
            str = "emoji_box";
        }
        map.put("show_type", str);
        if (i2 != 0) {
            if (i2 == 1) {
                str2 = "quick_emoji";
            }
        } else if (i == 2) {
            str2 = "quick_comment_box";
        } else {
            str2 = "quick_emoji_comment_box";
        }
        map.put("click_position", str2);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("follow_comment_section_click", map, "com.ss.android.ugc.aweme.feed.bottominput.FollowFastCommentMobHelper", "com.ss.android.ugc.aweme.feed.bottominput.FollowFastCommentMobHelper", "logBottomInputClick", "(IILjava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "0");
    }
}
