package X;

import android.util.SparseIntArray;
import kotlin.jvm.JvmStatic;

/* renamed from: X.10d3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C19329810d3 {
    public static final SparseIntArray LIZ = new SparseIntArray();

    @JvmStatic
    public static final int LIZIZ(String str) {
        int iHashCode = str.hashCode();
        if (iHashCode != -600094315) {
            if (iHashCode != 3143097) {
                if (iHashCode == 951526432 && str.equals("contact")) {
                    return 1;
                }
                return -1;
            }
            if (str.equals("find")) {
                return 0;
            }
            return -1;
        }
        if (str.equals("friends")) {
            return 2;
        }
        return -1;
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x001e  */
    @kotlin.jvm.JvmStatic
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void LIZ(int r4, java.lang.String r5) {
        /*
            java.lang.String r0 = "subScene"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            int r3 = LIZIZ(r5)
            r0 = -1
            if (r0 == r3) goto L1e
            android.util.SparseIntArray r2 = X.C19329810d3.LIZ
            int r0 = r2.indexOfKey(r3)
            if (r0 >= 0) goto L1e
            r1 = 1
            r2.put(r3, r1)
        L18:
            java.lang.String r0 = "fans"
            X.C1289380jY5.LJIIJJI(r1, r4, r0, r5)
            return
        L1e:
            r1 = 0
            goto L18
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C19329810d3.LIZ(int, java.lang.String):void");
    }
}
