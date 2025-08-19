package X;

import android.text.TextUtils;
import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.0Am9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C276700Am9 {
    public static boolean LIZ(String str, String str2) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        if (!TextUtils.equals(str, str2)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append('.');
            sb.append(str2);
            if (!str.endsWith(StringBuilderCache.release(sb))) {
                return false;
            }
        }
        return true;
    }
}
