package X;

import android.os.Bundle;
import android.text.TextUtils;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.feed.ArgumentsBuilder;
import com.bytedance.common.utility.StringUtils;

/* renamed from: X.072Y, reason: invalid class name */
/* loaded from: classes34.dex */
public final class C072Y {
    public static Bundle LJ(Bundle bundle) {
        Bundle bundle2 = new Bundle();
        int i = bundle.getInt("live.intent.extra.ITEM_TYPE", -1);
        if (i > 0) {
            bundle2.putInt("live.intent.extra.ITEM_TYPE", i);
            if (bundle.getLong("live.intent.extra.ITEM_ID", -1L) > 0) {
                bundle2.putLong("live.intent.extra.ITEM_ID", bundle.getLong("live.intent.extra.ITEM_ID", -1L));
            }
            if (!StringUtils.isEmpty(bundle.getString("live.intent.extra.VS_EPISODE"))) {
                bundle2.putString("live.intent.extra.VS_EPISODE", bundle.getString("live.intent.extra.VS_EPISODE"));
            }
            String string = bundle.getString("live.intent.extra.VS_VIDEO_ID");
            if (!TextUtils.isEmpty(string)) {
                bundle2.putString("live.intent.extra.VS_VIDEO_ID", string);
            }
            String string2 = bundle.getString("live.intent.extra.VIDEO_MODEL");
            if (!TextUtils.isEmpty(string2)) {
                bundle2.putString("live.intent.extra.VIDEO_MODEL", string2);
            }
            if (bundle.getLong("live.intent.extra.VS_SHOW_WATCH_RECORD", -1L) >= 0) {
                bundle2.getLong("live.intent.extra.VS_SHOW_WATCH_RECORD", bundle.getLong("live.intent.extra.VS_SHOW_WATCH_RECORD", -1L));
            }
            if (!StringUtils.isEmpty(bundle.getString("live.intent.extra.VS_FROM_EPISODE_ID"))) {
                bundle2.putString("live.intent.extra.VS_FROM_EPISODE_ID", bundle.getString("live.intent.extra.VS_FROM_EPISODE_ID"));
            }
            if (!StringUtils.isEmpty(bundle.getString("live.intent.extra.VS_FROM_MODULE_NAME"))) {
                bundle2.putString("live.intent.extra.VS_FROM_MODULE_NAME", bundle.getString("live.intent.extra.VS_FROM_MODULE_NAME"));
            }
            if (!StringUtils.isEmpty(bundle.getString("live.intent.extra.VS_EXTENSION_TYPE"))) {
                bundle2.putString("live.intent.extra.VS_EXTENSION_TYPE", bundle.getString("live.intent.extra.VS_EXTENSION_TYPE"));
            }
            if (bundle.getInt("live.intent.extra.SCREEN_ORIENTATION", -1) >= 0) {
                bundle2.putInt("live.intent.extra.SCREEN_ORIENTATION", bundle.getInt("live.intent.extra.SCREEN_ORIENTATION", 1));
            }
            if (bundle.containsKey("live.intent.extra.VS_JUMP_TO_EPISODE_FROM_EPISODE")) {
                bundle2.putBoolean("live.intent.extra.VS_JUMP_TO_EPISODE_FROM_EPISODE", bundle.getBoolean("live.intent.extra.VS_JUMP_TO_EPISODE_FROM_EPISODE", false));
            }
            if (!TextUtils.isEmpty(bundle.getString("live.intent.extra.VS_HAS_CHASE_RECORD", ""))) {
                bundle2.putString("live.intent.extra.VS_HAS_CHASE_RECORD", bundle.getString("live.intent.extra.VS_HAS_CHASE_RECORD", ""));
            }
            if (bundle.containsKey("live.intent.extra.VS_START_PLAY_POSITION")) {
                bundle2.putLong("live.intent.extra.VS_START_PLAY_POSITION", bundle.getLong("live.intent.extra.VS_START_PLAY_POSITION", -1L));
            }
            if (bundle.containsKey("vs.intent.extra.BACK_TO_CUSTOM_ACTIVITY_URL")) {
                bundle2.putString("vs.intent.extra.BACK_TO_CUSTOM_ACTIVITY_URL", bundle.getString("vs.intent.extra.BACK_TO_CUSTOM_ACTIVITY_URL", ""));
            }
            if (bundle.containsKey("vs.intent.extra.IS_SINGLE_ROOM")) {
                bundle2.putBoolean("vs.intent.extra.IS_SINGLE_ROOM", bundle.getBoolean("vs.intent.extra.IS_SINGLE_ROOM", false));
            }
            if (bundle.containsKey("live.intent.extra.EXTRA_VS_CAMERA_ID")) {
                bundle2.putLong("live.intent.extra.EXTRA_VS_CAMERA_ID", bundle.getLong("live.intent.extra.EXTRA_VS_CAMERA_ID", -1L));
            }
            if (bundle.containsKey("live.intent.extra.VS_SEND_SHOW_EVENT_INSIDE")) {
                bundle2.putBoolean("live.intent.extra.VS_SEND_SHOW_EVENT_INSIDE", bundle.getBoolean("live.intent.extra.VS_SEND_SHOW_EVENT_INSIDE", false));
            }
            if (bundle.containsKey("live.intent.extra.VS_AUTO_FROM_FIRST_SHOW")) {
                bundle2.putInt("live.intent.extra.VS_AUTO_FROM_FIRST_SHOW", bundle.getInt("live.intent.extra.VS_AUTO_FROM_FIRST_SHOW", -1));
            }
            if (bundle.containsKey("search_params")) {
                bundle2.putString("search_params", bundle.getString("search_params"));
            }
            if (bundle.containsKey("carry_search_params")) {
                bundle2.putString("carry_search_params", bundle.getString("carry_search_params"));
            }
            if (bundle.containsKey("pop_type")) {
                bundle2.putString("pop_type", bundle.getString("pop_type"));
            }
            if (bundle.containsKey("log_params")) {
                bundle2.putString("log_params", bundle.getString("log_params"));
            }
            if (bundle.containsKey("vs_panel_url")) {
                bundle2.putString("vs_panel_url", bundle.getString("vs_panel_url"));
            }
            if (bundle.containsKey("live.intent.extra.EXTRA_VS_SCHEMA_PRE_REQUEST_STATUS")) {
                bundle2.putString("live.intent.extra.EXTRA_VS_SCHEMA_PRE_REQUEST_STATUS", bundle.getString("live.intent.extra.EXTRA_VS_SCHEMA_PRE_REQUEST_STATUS"));
            }
            if (bundle.containsKey("live.intent.extra.VS_START_HIGHLIGHT_POSITION")) {
                bundle2.putLong("live.intent.extra.VS_START_HIGHLIGHT_POSITION", bundle.getLong("live.intent.extra.VS_START_HIGHLIGHT_POSITION"));
            }
            if (bundle.containsKey("multitab_select_tabid")) {
                bundle2.putLong("multitab_select_tabid", bundle.getLong("multitab_select_tabid"));
            }
            if (bundle.containsKey("show_msg_board")) {
                bundle2.putLong("show_msg_board", bundle.getLong("show_msg_board"));
            }
            if (bundle.containsKey("collection_id")) {
                bundle2.putString("collection_id", bundle.getString("collection_id"));
            }
            if (bundle.containsKey("live.intent.extra.VS_START_HIGHLIGHT_STANDARD")) {
                bundle2.putBoolean("live.intent.extra.VS_START_HIGHLIGHT_STANDARD", bundle.getBoolean("live.intent.extra.VS_START_HIGHLIGHT_STANDARD"));
            }
            if (bundle.containsKey("live.intent.extra.VS_START_PLAY_DESCRIPTION")) {
                bundle2.putString("live.intent.extra.VS_START_PLAY_DESCRIPTION", bundle.getString("live.intent.extra.VS_START_PLAY_DESCRIPTION"));
            }
            if (bundle.containsKey("live.intent.extra.VS_START_POSITION_FIRST")) {
                bundle2.putBoolean("live.intent.extra.VS_START_POSITION_FIRST", bundle.getBoolean("live.intent.extra.VS_START_POSITION_FIRST"));
            }
        }
        return bundle2;
    }

    public static Bundle LIZ(long j, String str, Bundle bundle) {
        Bundle bundle2 = new Bundle();
        bundle2.putLong("live.intent.extra.ROOM_ID", j);
        bundle2.putString("live.intent.extra.ENTER_LIVE_SOURCE", str);
        bundle2.putBundle("live.intent.extra.ENTER_LIVE_EXTRA", bundle);
        if (bundle != null) {
            bundle2.putBundle("live.intent.extra.BACK_PRE_ROOM_EXTRA", bundle.getBundle("live.intent.extra.BACK_PRE_ROOM_EXTRA"));
        }
        return bundle2;
    }

    public static Bundle LIZJ(Room room, String str, Bundle bundle) {
        Bundle bundle2 = new Bundle();
        bundle2.putString("live.intent.extra.ENTER_LIVE_SOURCE", str);
        bundle2.putBundle("live.intent.extra.ENTER_LIVE_EXTRA", bundle);
        bundle2.putBundle("live.intent.extra.EXTRA_ROOM_ARGS", ArgumentsBuilder.LIZJ(room));
        return bundle2;
    }

    public static Bundle LIZIZ(Bundle bundle, long j, String str, Bundle bundle2) {
        if (bundle == null) {
            bundle = new Bundle();
        }
        bundle.putLong("live.intent.extra.ROOM_ID", j);
        bundle.putString("live.intent.extra.ENTER_LIVE_SOURCE", str);
        Bundle bundleLIZ = C276370Alc.LIZ(bundle);
        if (bundleLIZ != null) {
            bundleLIZ.putAll(bundle2);
            bundle2 = bundleLIZ;
        }
        bundle.putBundle("live.intent.extra.ENTER_LIVE_EXTRA", bundle2);
        return bundle;
    }

    public static Bundle LIZLLL(int i, String str, String str2, int i2, boolean z, Bundle bundle) {
        Bundle bundle2 = new Bundle();
        bundle2.putBoolean("live.intent.extra.IS_MULTI", true);
        bundle2.putInt("live.intent.extra.POSITION", i);
        bundle2.putString("live.intent.extra.ENTER_LIVE_SOURCE", str);
        bundle2.putString("live.intent.extra.EXTRA_ENTER_FEED_STYLE", str2);
        bundle2.putInt("live.intent.extra.SWIPE_SWITCH_MASK", i2);
        bundle2.putBundle("live.intent.extra.ENTER_LIVE_EXTRA", bundle);
        bundle2.putBoolean("live.intent.extra.DISLIKE_ENABLED", z);
        return bundle2;
    }
}
