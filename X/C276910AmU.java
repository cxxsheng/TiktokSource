package X;

import android.os.Bundle;
import android.text.TextUtils;
import com.bytedance.android.livesdk.chatroom.RoomBundleUtilsKt;
import com.bytedance.ies.sdk.widgets.DataCenter;

/* renamed from: X.0AmU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C276910AmU {
    public static void LIZ(Bundle bundle, Bundle bundle2) {
        if (bundle2 != null && bundle2.getBoolean("live.intent.extra.FROM_NEW_STYLE", false)) {
            bundle.putBoolean("live.intent.extra.FROM_NEW_STYLE", bundle2.getBoolean("live.intent.extra.FROM_NEW_STYLE", false));
            bundle.putString("enter_from_live_source", bundle2.getString("enter_from_live_source"));
            bundle.putString("live.intent.extra.WINDOW_MODE", "full_screen");
            Bundle enterLiveExtra = RoomBundleUtilsKt.getEnterLiveExtra(bundle);
            if (!TextUtils.equals(enterLiveExtra.getString("enter_from_merge"), "vs_player_detail") || !TextUtils.equals(enterLiveExtra.getString("enter_method"), "vs_relevant_live_panel")) {
                bundle.putString("live.intent.extra.FEED_URL", bundle2.getString("live.intent.extra.FEED_URL", ""));
            }
        }
    }

    public static void LIZIZ(Bundle bundle, DataCenter dataCenter) {
        if (dataCenter != null) {
            Boolean bool = Boolean.FALSE;
            if (((Boolean) dataCenter.get("data_live_new_feed_style", (String) bool)).booleanValue()) {
                bundle.putBoolean("live.intent.extra.FROM_NEW_STYLE", ((Boolean) dataCenter.get("data_live_new_feed_style", (String) bool)).booleanValue());
                bundle.putString("enter_from_live_source", (String) dataCenter.get("data_live_first_enter_source", ""));
                bundle.putString("live.intent.extra.WINDOW_MODE", "full_screen");
                bundle.putString("live.intent.extra.FEED_URL", (String) dataCenter.get("data_live_new_feed_url", ""));
            }
        }
    }
}
