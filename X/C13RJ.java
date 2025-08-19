package X;

import android.text.TextUtils;

/* renamed from: X.13RJ, reason: invalid class name */
/* loaded from: classes36.dex */
public final class C13RJ {
    public static final String LIZIZ(int i) {
        return i != 0 ? i != 1 ? i == 2 ? "bytevc2" : "h264" : "bytevc1" : "h264";
    }

    public static final int LIZ(String str) {
        if (TextUtils.equals(str, "h264")) {
            return 0;
        }
        if (TextUtils.equals(str, "bytevc1")) {
            return 1;
        }
        if (!TextUtils.equals(str, "bytevc2")) {
            return 0;
        }
        return 2;
    }
}
