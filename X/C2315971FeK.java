package X;

import android.content.Context;

/* renamed from: X.1FeK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2315971FeK {
    public static C2314971Fci LIZ(Object obj) {
        if (C2314971Fci.LIZJ == null && obj != null && (obj instanceof Context)) {
            synchronized (C2314971Fci.LIZIZ) {
                if (C2314971Fci.LIZJ == null) {
                    C2314971Fci.LIZJ = new C2314971Fci(obj);
                }
            }
        }
        return C2314971Fci.LIZJ;
    }
}
