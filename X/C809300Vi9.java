package X;

import android.net.Uri;
import android.text.TextUtils;

/* renamed from: X.0Vi9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C809300Vi9 {
    public static boolean LIZ(Uri uri) {
        String host = uri.getHost();
        String path = uri.getPath();
        if (TextUtils.equals(host, "chat") && TextUtils.equals(path, "/center")) {
            return true;
        }
        return false;
    }
}
