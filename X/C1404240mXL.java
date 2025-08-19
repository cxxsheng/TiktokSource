package X;

import android.os.BaseBundle;
import com.bytedance.ies.popviewmanager.PopViewManager;
import com.ss.android.ugc.aweme.closefriends.relation.sk2.CloseFriendsRelationService;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0mXL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1404240mXL {
    public static final /* synthetic */ int LIZ = 0;

    public static boolean LIZ() {
        String string;
        if (C118W.LIZIZ.LJII()) {
            return true;
        }
        BaseBundle baseBundle = (BaseBundle) PopViewManager.LIZLLL("CloseFriendsFeedTrigger");
        if (C8284035j.LIZ()) {
            if (baseBundle != null) {
                string = baseBundle.getString("cf_enter_from");
            } else {
                string = null;
            }
            if (string == null || (!Intrinsics.areEqual(string, "online_board") && !Intrinsics.areEqual(string, "message_pull_down") && !Intrinsics.areEqual(string, "message_icon_aggregate_feed_click") && !Intrinsics.areEqual(string, "message") && !Intrinsics.areEqual(string, "message_icon_click") && !Intrinsics.areEqual(string, "message_circle") && !Intrinsics.areEqual(string, "homepage_familiar_online_board") && !Intrinsics.areEqual(string, "homepage_familiar_pull_down") && !Intrinsics.areEqual(string, "homepage_familiar_aggregate_feed_click") && !Intrinsics.areEqual(string, "homepage_familiar") && !Intrinsics.areEqual(string, "homepage_familiar_icon_click") && !Intrinsics.areEqual(string, "homepage_familiar_circle") && !Intrinsics.areEqual(string, "close_friends_accepttance") && !Intrinsics.areEqual(string, "close_friends_invitation") && !Intrinsics.areEqual(string, "widget") && !Intrinsics.areEqual(string, "personal_homepage_tab_button") && !Intrinsics.areEqual(string, "personal_homepage") && !Intrinsics.areEqual(string, "personal_homepage_tab") && !Intrinsics.areEqual(string, "others_homepage_tab") && !Intrinsics.areEqual(string, "direct_shoot_now_tab") && !Intrinsics.areEqual(string, "my_notes_cell") && !Intrinsics.areEqual(string, "moment_memory_anchor_page") && !Intrinsics.areEqual(string, "flash_mob_page_memory") && !Intrinsics.areEqual(string, "notification_notice_circle"))) {
                return false;
            }
        }
        if (!C1119910f8k.LIZIZ && C8284035j.LIZ() && !CloseFriendsRelationService.LIZIZ.LIZ()) {
            return true;
        }
        return false;
    }
}
