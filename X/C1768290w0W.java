package X;

import android.os.Trace;

/* renamed from: X.0w0W, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1768290w0W {
    public static boolean LIZ;

    public static void LIZIZ() {
        if (!LIZ) {
            return;
        }
        Trace.endSection();
    }

    public static void LIZ(String str) {
        if (!LIZ) {
            return;
        }
        Trace.beginSection(str);
    }
}
