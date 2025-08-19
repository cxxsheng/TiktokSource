package X;

import android.net.Uri;
import android.os.Bundle;
import android.os.SystemClock;
import com.ss.android.ugc.aweme.trade.goods.view.GoodsDetailDialogFragment;

/* renamed from: X.0pKv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1511860pKv {
    public static GoodsDetailDialogFragment LIZ(Uri uri, Long l, String str, String str2, int i) {
        String string;
        long jElapsedRealtime;
        if ((i & 2) != 0) {
            l = null;
        }
        if ((i & 16) != 0) {
            str = null;
        }
        if ((i & 64) != 0) {
            str2 = null;
        }
        GoodsDetailDialogFragment goodsDetailDialogFragment = new GoodsDetailDialogFragment();
        Bundle bundle = new Bundle();
        if (uri != null) {
            string = uri.toString();
        } else {
            string = null;
        }
        bundle.putString("router_uri", string);
        if (l != null) {
            jElapsedRealtime = l.longValue();
        } else {
            jElapsedRealtime = SystemClock.elapsedRealtime();
        }
        bundle.putLong("launch_timestamps", jElapsedRealtime);
        bundle.putString("dito_trace_session_id", str);
        bundle.putString("extra_json_str", str2);
        goodsDetailDialogFragment.setArguments(bundle);
        goodsDetailDialogFragment.e = true;
        goodsDetailDialogFragment.f = null;
        goodsDetailDialogFragment.w = null;
        return goodsDetailDialogFragment;
    }
}
