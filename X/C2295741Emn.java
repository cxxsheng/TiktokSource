package X;

import android.os.Trace;

/* renamed from: X.1Emn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public class C2295741Emn {
    public static boolean LIZJ() {
        return Trace.isEnabled();
    }

    public static void LIZ(String str, int i) {
        Trace.beginAsyncSection(str, i);
    }

    public static void LIZIZ(String str, int i) {
        Trace.endAsyncSection(str, i);
    }

    public static void LIZLLL(String str, long j) {
        Trace.setCounter(str, j);
    }
}
