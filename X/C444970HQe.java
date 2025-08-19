package X;

import android.text.TextUtils;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;

/* renamed from: X.0HQe, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C444970HQe {
    public static boolean LIZ() throws NumberFormatException {
        String property = System.getProperty("http.proxyHost");
        String property2 = System.getProperty("http.proxyPort");
        if (property2 == null) {
            property2 = GeckoXAdapter.INVALID_BUCKET_ID;
        }
        int i = Integer.parseInt(property2);
        if (!TextUtils.isEmpty(property) && i != -1) {
            return true;
        }
        return false;
    }
}
