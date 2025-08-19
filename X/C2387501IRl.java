package X;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.feed.param.SearchDragSwipeParam;
import com.ss.android.ugc.aweme.feed.param.ShootParam;
import java.util.HashMap;

/* renamed from: X.1IRl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes49.dex */
public final class C2387501IRl {
    /* JADX WARN: Removed duplicated region for block: B:164:0x09f3  */
    /* JADX WARN: Removed duplicated region for block: B:186:0x0a5f  */
    /* JADX WARN: Removed duplicated region for block: B:197:0x0a8b  */
    /* JADX WARN: Removed duplicated region for block: B:204:0x0aa2  */
    /* JADX WARN: Removed duplicated region for block: B:207:0x0ac8  */
    /* JADX WARN: Removed duplicated region for block: B:210:0x0b7d  */
    /* JADX WARN: Removed duplicated region for block: B:213:0x0be0  */
    /* JADX WARN: Removed duplicated region for block: B:216:0x0c70  */
    /* JADX WARN: Removed duplicated region for block: B:219:0x0c8b  */
    /* JADX WARN: Removed duplicated region for block: B:230:0x0dd8  */
    /* JADX WARN: Removed duplicated region for block: B:233:0x0de6  */
    /* JADX WARN: Removed duplicated region for block: B:236:0x0def  */
    /* JADX WARN: Removed duplicated region for block: B:239:0x1262  */
    /* JADX WARN: Removed duplicated region for block: B:240:0x1265  */
    /* JADX WARN: Removed duplicated region for block: B:241:0x1268  */
    /* JADX WARN: Removed duplicated region for block: B:242:0x126b  */
    /* JADX WARN: Removed duplicated region for block: B:243:0x126e  */
    /* JADX WARN: Removed duplicated region for block: B:244:0x1272  */
    /* JADX WARN: Removed duplicated region for block: B:251:0x0a39 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:35:0x03e6  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LJII(com.ss.android.ugc.aweme.feed.param.FeedParam r307, android.content.Intent r308) {
        /*
            Method dump skipped, instructions count: 4730
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C2387501IRl.LJII(com.ss.android.ugc.aweme.feed.param.FeedParam, android.content.Intent):void");
    }

    public static HashMap<String, String> LJ(Intent intent) {
        HashMap<String, String> map = new HashMap<>();
        String stringExtra = intent.getStringExtra("share_user_id");
        String stringExtra2 = intent.getStringExtra("extra_request_source");
        map.put("share_user_id", stringExtra);
        map.put("extra_request_source", stringExtra2);
        return map;
    }

    public static boolean LJFF(Intent intent) {
        Bundle extras;
        if (intent != null && (extras = intent.getExtras()) != null) {
            Object obj = extras.get("need_show_new_product_card_style");
            if (obj instanceof Boolean) {
                return ((Boolean) obj).booleanValue();
            }
            if (obj instanceof String) {
                return Boolean.parseBoolean((String) obj);
            }
            return false;
        }
        return false;
    }

    public static String LJIIIIZZ(Intent intent) {
        if (intent != null) {
            String stringExtra = intent.getStringExtra("source_btm_token");
            if (!TextUtils.isEmpty(stringExtra)) {
                return stringExtra;
            }
            String stringExtra2 = intent.getStringExtra("uri_string");
            if (!TextUtils.isEmpty(stringExtra2)) {
                return Uri.parse(stringExtra2).getQueryParameter("source_btm_token");
            }
            return null;
        }
        return null;
    }

    public static void LIZ(FeedParam feedParam, Intent intent) {
        feedParam.setMLChannelBackInsertEnable(intent.getBooleanExtra("back_ml_channel_force_insert_enable", false));
    }

    public static String LJI(String str, String str2) {
        if (TextUtils.equals(str, "page_challenge_mention")) {
            if (!TextUtils.isEmpty(str2)) {
                return str2;
            }
        } else if (str == null) {
            return str2;
        }
        return str;
    }

    public static void LIZIZ(FeedParam feedParam, Intent intent) {
        feedParam.setSearchDragSwipeParam(new SearchDragSwipeParam(intent.getBooleanExtra("search_drag_swipe_enable", false), intent.getIntExtra("search_drag_swipe_enter_position", -1), intent.getBooleanExtra("search_drag_swipe_is_two_column", false), intent.getBooleanExtra("search_drag_swipe_is_photo", false), intent.getBooleanExtra("search_drag_swipe_pre_scroll", false), intent.getBooleanExtra("search_drag_swipe_lazy_scroll", false)));
    }

    public static void LIZJ(FeedParam feedParam, Intent intent) {
        feedParam.setShootParam(new ShootParam(intent.getStringExtra("task_id"), intent.getStringExtra("task_name"), intent.getStringExtra("task_key"), intent.getStringExtra("shoot_way"), intent.getStringExtra("activity_extra_json"), intent.getStringExtra("activity_mob_json")));
    }

    public static void LIZLLL(FeedParam feedParam, Intent intent) {
        if (intent.getIntExtra("is_video_diary", 0) == 0) {
            feedParam.setIsVideoDiary(false);
            return;
        }
        feedParam.setIsVideoDiary(true);
        feedParam.setVideoDiaryUrl(intent.getStringExtra("video_diary_url"));
        feedParam.setMinCursor(intent.getStringExtra("min_cursor"));
        feedParam.setMaxCursor(intent.getStringExtra("max_cursor"));
        if (C546060LMz.LIZIZ(feedParam)) {
            feedParam.setFrom("from_scrollable_video_diary");
        } else {
            feedParam.setFrom("from_non_scrollable_video_diary");
        }
    }
}
