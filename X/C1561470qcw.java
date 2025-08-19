package X;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0qcw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1561470qcw {
    public static long LIZ;
    public static final /* synthetic */ int LIZIZ = 0;

    public static void LIZIZ(C1572920qvP c1572920qvP, boolean z, Integer num, String str) {
        if (c1572920qvP == null) {
            return;
        }
        C1570200qr1 c1570200qr1LIZ = C1572940qvR.LIZ(C1572920qvP.LIZ(c1572920qvP, "show_result"));
        c1570200qr1LIZ.LJII = Integer.valueOf(!z ? 1 : 0);
        c1570200qr1LIZ.LJIIIIZZ = num;
        c1570200qr1LIZ.LJIIIZ = str;
        c1570200qr1LIZ.LIZIZ();
    }

    public static void LIZ(C1572920qvP logModel, boolean z, Integer num, String str) {
        Intrinsics.checkNotNullParameter(logModel, "logModel");
        C1570200qr1 c1570200qr1LIZ = C1572940qvR.LIZ(C1572920qvP.LIZ(logModel, "preload_result"));
        c1570200qr1LIZ.LJIILIIL.LIZJ("lynx", "preload_type");
        c1570200qr1LIZ.LJII = Integer.valueOf(!z ? 1 : 0);
        c1570200qr1LIZ.LJIIIIZZ = num;
        c1570200qr1LIZ.LJIIIZ = str;
        c1570200qr1LIZ.LJIIJ = Long.valueOf(System.currentTimeMillis() - LIZ);
        c1570200qr1LIZ.LIZIZ();
    }
}
