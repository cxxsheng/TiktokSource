package X;

import android.text.TextUtils;
import com.bytedance.retrofit2.client.Request;

/* renamed from: X.0jaA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1290670jaA {
    public static volatile String LIZ;

    public static boolean LIZ(Request request) {
        if (request == null) {
            return false;
        }
        String path = request.getPath();
        if (TextUtils.isEmpty(path)) {
            return false;
        }
        if (!path.contains("/aweme/v1/feed/") && !path.contains("/aweme/v2/feed/")) {
            return false;
        }
        return true;
    }

    public static boolean LIZIZ(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        if (!str.contains("/aweme/v1/feed/") && !str.contains("/aweme/v2/feed/")) {
            return false;
        }
        return true;
    }
}
