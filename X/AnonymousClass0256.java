package X;

import android.text.TextUtils;
import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.0256, reason: invalid class name */
/* loaded from: classes.dex */
public final class AnonymousClass0256 {
    public static boolean LIZ(String str, String str2) {
        if (TextUtils.isEmpty(str2) || TextUtils.isEmpty(str) || str.length() < str2.length() || !str.endsWith(str2)) {
            return false;
        }
        if (!str2.equals(str)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(".");
            sb.append(str2);
            if (!str.endsWith(StringBuilderCache.release(sb))) {
                return false;
            }
        }
        return true;
    }
}
