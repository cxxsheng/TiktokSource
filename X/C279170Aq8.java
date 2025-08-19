package X;

import android.net.Uri;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.android.livelite.param.CoinTaskStatus;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Aq8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C279170Aq8 {
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException
     */
    public static void LIZ(FragmentActivity context, Uri uri, C280360As3 callback) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(uri, "uri");
        Intrinsics.checkNotNullParameter(callback, "callback");
        String queryParameter = uri.getQueryParameter("from_coin_task");
        HashMap map = new HashMap();
        String queryParameter2 = uri.getQueryParameter("enter_from_merge");
        if (queryParameter2 != null) {
            map.put("enter_from_merge", queryParameter2);
        }
        String queryParameter3 = uri.getQueryParameter("enter_method");
        if (queryParameter3 != null) {
            map.put("enter_method", queryParameter3);
        }
        String queryParameter4 = uri.getQueryParameter("gift_id");
        if (queryParameter4 != null) {
            map.put("gift_id", queryParameter4);
        }
        String queryParameter5 = uri.getQueryParameter("pop_type");
        if (queryParameter5 != null) {
            map.put("pop_type", queryParameter5);
        }
        String queryParameter6 = uri.getQueryParameter("force_is_draw");
        if (queryParameter6 != null) {
            map.put("force_is_draw", queryParameter6);
        }
        String queryParameter7 = uri.getQueryParameter("campaign_task_token");
        if (queryParameter7 != null) {
            map.put("campaign_task_token", queryParameter7);
        }
        String queryParameter8 = uri.getQueryParameter("campaign_task_timer_interval");
        if (queryParameter8 != null) {
            map.put("campaign_task_timer_interval", queryParameter8);
        }
        String queryParameter9 = uri.getQueryParameter("campaign_task_timer_left_times");
        if (queryParameter9 != null) {
            map.put("campaign_task_timer_left_times", queryParameter9);
        }
        String queryParameter10 = uri.getQueryParameter("toast_text");
        if (queryParameter10 != null) {
            map.put("toast_text", queryParameter10);
        }
        String queryParameter11 = uri.getQueryParameter("task_id");
        if (queryParameter11 != null) {
            map.put("task_id", queryParameter11);
        }
        String queryParameter12 = uri.getQueryParameter("activity_id");
        if (queryParameter12 != null) {
            map.put("activity_id", queryParameter12);
        }
        String queryParameter13 = uri.getQueryParameter("is_digg_task");
        if (queryParameter13 != null) {
            map.put("is_digg_task", queryParameter13);
        }
        String queryParameter14 = uri.getQueryParameter("ecom_live_params");
        if (queryParameter14 != null) {
            map.put("ecom_live_params", queryParameter14);
        }
        String queryParameter15 = uri.getQueryParameter("to_single_room");
        if (queryParameter15 != null) {
            map.put("to_single_room", queryParameter15);
        }
        if (queryParameter != null) {
            map.put("live.intent.extra.FROM_COIN_TASK", queryParameter);
            CoinTaskStatus coinTaskStatus = CoinTaskStatus.UNKNOWN;
            String queryParameter16 = uri.getQueryParameter("task_status");
            if (queryParameter16 != null) {
                CoinTaskStatus.Companion.getClass();
                switch (queryParameter16.hashCode()) {
                    case -2037316153:
                        if (queryParameter16.equals("duration_chest_first")) {
                            coinTaskStatus = CoinTaskStatus.WATCH_FIRST;
                            break;
                        }
                        break;
                    case -670705622:
                        if (queryParameter16.equals("duration_chest_everyday")) {
                            coinTaskStatus = CoinTaskStatus.WATCH_DAILY;
                            break;
                        }
                        break;
                    case 829188185:
                        if (queryParameter16.equals("send_gift_everyday")) {
                            coinTaskStatus = CoinTaskStatus.GIFT_DAILY;
                            break;
                        }
                        break;
                    case 1446312952:
                        if (queryParameter16.equals("send_gift_first")) {
                            coinTaskStatus = CoinTaskStatus.GIFT_FIRST;
                            break;
                        }
                        break;
                }
            }
            new WeakReference(context);
            C279090Aq0.LIZ(map, new C279140Aq5(coinTaskStatus));
            return;
        }
        C279090Aq0.LIZ(map, null);
    }
}
