package X;

import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0NL2, reason: invalid class name */
/* loaded from: classes7.dex */
public final class C0NL2 {
    public static final boolean LIZ(C0NPE c0npe) {
        Intrinsics.checkNotNullParameter(c0npe, "<this>");
        if ((c0npe instanceof C0NL0) || c0npe.b != null) {
            return true;
        }
        return false;
    }

    public static final void LIZIZ(C0NPE c0npe, int i) {
        Intrinsics.checkNotNullParameter(c0npe, "<this>");
        C606080Nj9 c606080Nj9 = c0npe.g;
        C605410Ni4<Map<String, String>> c605410Ni4 = C597380NOj.LIZ;
        c606080Nj9.LIZLLL(C597380NOj.LJ, Integer.valueOf(i));
        if (c0npe instanceof C0NL0) {
            C0NL0 c0nl0 = (C0NL0) c0npe;
            LIZIZ(c0nl0.j, i);
            LIZIZ(c0nl0.k, i + 1);
        }
    }
}
