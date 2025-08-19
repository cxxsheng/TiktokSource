package X;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0z54, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1886430z54 {
    public static final boolean LIZJ(Integer num, List list) {
        Intrinsics.checkNotNullParameter(list, "<this>");
        if (!(!list.isEmpty())) {
            return false;
        }
        for (Object obj : list) {
            if (((C027Q) obj).LIZ(num)) {
                if (obj != null) {
                    return true;
                }
                return false;
            }
        }
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x0024, code lost:
    
        return true;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final boolean LIZ(java.util.List<X.C1886420z53> r4, X.C1886380z4z r5, X.InterfaceC1886640z5P r6) {
        /*
            r3 = 0
            if (r4 == 0) goto L25
            boolean r0 = r4.isEmpty()
            if (r0 != 0) goto L25
            java.util.Iterator r2 = r4.iterator()
        Ld:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto L24
            java.lang.Object r1 = r2.next()
            r0 = r1
            X.0z53 r0 = (X.C1886420z53) r0
            boolean r0 = r0.LIZ(r5, r6)
            r0 = r0 ^ 1
            if (r0 == 0) goto Ld
            if (r1 != 0) goto L25
        L24:
            r3 = 1
        L25:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1886430z54.LIZ(java.util.List, X.0z4z, X.0z5P):boolean");
    }

    public static final boolean LIZIZ(InterfaceC404310FmU interfaceC404310FmU, C1886380z4z c1886380z4z, InterfaceC1886640z5P interfaceC1886640z5P) {
        Intrinsics.checkNotNullParameter(interfaceC404310FmU, "<this>");
        if (Intrinsics.areEqual(interfaceC404310FmU.LIZ(), Boolean.TRUE)) {
            return true;
        }
        if (Intrinsics.areEqual(interfaceC404310FmU.LJ(), "and")) {
            return LIZ(interfaceC404310FmU.LIZJ(), c1886380z4z, interfaceC1886640z5P);
        }
        if (Intrinsics.areEqual(interfaceC404310FmU.LJ(), "or")) {
            List<C1886420z53> listLIZJ = interfaceC404310FmU.LIZJ();
            if (listLIZJ != null && !listLIZJ.isEmpty()) {
                for (Object obj : listLIZJ) {
                    if (((C1886420z53) obj).LIZ(c1886380z4z, interfaceC1886640z5P)) {
                        if (obj != null) {
                            return true;
                        }
                        return false;
                    }
                }
                return false;
            }
            return false;
        }
        return LIZ(interfaceC404310FmU.LIZJ(), c1886380z4z, interfaceC1886640z5P);
    }
}
