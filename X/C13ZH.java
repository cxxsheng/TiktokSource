package X;

import android.text.TextUtils;

/* renamed from: X.13ZH, reason: invalid class name */
/* loaded from: classes36.dex */
public final class C13ZH {
    public static int LIZ(String str) {
        if (TextUtils.isEmpty(str)) {
            return -1;
        }
        if (str.startsWith("http:")) {
            return 1;
        }
        if (str.startsWith("https:")) {
            return 2;
        }
        if (str.startsWith("mdl:")) {
            return 3;
        }
        if (!str.startsWith("/")) {
            return -1;
        }
        return 4;
    }
}
