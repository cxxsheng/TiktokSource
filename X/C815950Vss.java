package X;

import android.text.TextUtils;

/* renamed from: X.0Vss, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C815950Vss {
    public static String LIZ(String str) {
        if (TextUtils.isEmpty(str)) {
            str = String.valueOf(-1L);
        }
        if (!str.contains("_")) {
            return TextUtils.concat(str, "_", String.valueOf(0L)).toString();
        }
        return str;
    }
}
