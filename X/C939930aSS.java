package X;

import java.util.ArrayList;
import kotlin.jvm.internal.AFLambdaS483S0000000_22;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0aSS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C939930aSS {
    public static final boolean LIZLLL(String ch_type, ArrayList<String> surport_ch_type) {
        Intrinsics.checkNotNullParameter(ch_type, "ch_type");
        Intrinsics.checkNotNullParameter(surport_ch_type, "surport_ch_type");
        if (!C948920agx.LJFF(surport_ch_type, ch_type)) {
            return false;
        }
        return true;
    }

    public static final boolean LIZJ(ArrayList b, String ch_type, Object a) {
        Intrinsics.checkNotNullParameter(ch_type, "ch_type");
        Intrinsics.checkNotNullParameter(a, "a");
        Intrinsics.checkNotNullParameter(b, "b");
        if (!LIZLLL(ch_type, C948920agx.LJIIJJI("doublearray", "intarray"))) {
            return false;
        }
        if (Intrinsics.areEqual(ch_type, "doublearray")) {
            double dLIZIZ = C939940aST.LIZIZ(a);
            Object obj = b.get(0);
            Intrinsics.checkNotNullExpressionValue(obj, "get(...)");
            double dLIZIZ2 = C939940aST.LIZIZ(obj);
            Object obj2 = b.get(b.size() - 1);
            Intrinsics.checkNotNullExpressionValue(obj2, "get(...)");
            double dLIZIZ3 = C939940aST.LIZIZ(obj2);
            if (dLIZIZ < dLIZIZ2 || dLIZIZ > dLIZIZ3) {
                return false;
            }
            return true;
        }
        if (!Intrinsics.areEqual(ch_type, "intarray")) {
            return false;
        }
        int iLIZLLL = C939940aST.LIZLLL(a);
        Object obj3 = b.get(0);
        Intrinsics.checkNotNullExpressionValue(obj3, "get(...)");
        int iLIZLLL2 = C939940aST.LIZLLL(obj3);
        Object obj4 = b.get(b.size() - 1);
        Intrinsics.checkNotNullExpressionValue(obj4, "get(...)");
        int iLIZLLL3 = C939940aST.LIZLLL(obj4);
        if (iLIZLLL < iLIZLLL2 || iLIZLLL > iLIZLLL3) {
            return false;
        }
        return true;
    }

    public static final boolean LIZ(ArrayList b, String ch_type, Object a) {
        Intrinsics.checkNotNullParameter(ch_type, "ch_type");
        Intrinsics.checkNotNullParameter(a, "a");
        Intrinsics.checkNotNullParameter(b, "b");
        if (!LIZLLL(ch_type, C948920agx.LJIIJJI("doublearray", "intarray", "stringarray"))) {
            return false;
        }
        int iHashCode = ch_type.hashCode();
        if (iHashCode != -1615941336) {
            if (iHashCode != -1508543256) {
                if (iHashCode == 566720458 && ch_type.equals("intarray")) {
                    return C948920agx.LJFF(C948920agx.LJIIIIZZ(b, AFLambdaS483S0000000_22.get$arr$(8)), Integer.valueOf(C939940aST.LIZLLL(a)));
                }
            } else if (ch_type.equals("stringarray")) {
                return C948920agx.LJFF(C948920agx.LJIIIIZZ(b, AFLambdaS483S0000000_22.get$arr$(9)), C939940aST.LJFF(a));
            }
        } else if (ch_type.equals("doublearray")) {
            return C948920agx.LJFF(C948920agx.LJIIIIZZ(b, AFLambdaS483S0000000_22.get$arr$(7)), Double.valueOf(C939940aST.LIZIZ(a)));
        }
        return false;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0030 A[ADDED_TO_REGION, RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final boolean LIZIZ(java.lang.Object r7, java.lang.Object r8, java.lang.String r9) {
        /*
            java.lang.String r0 = "ch_type"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r0)
            java.lang.String r0 = "a"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            java.lang.String r0 = "b"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
            java.lang.String r6 = "int"
            java.lang.String r4 = "long"
            java.lang.String r3 = "double"
            java.lang.String r2 = "string"
            java.lang.String r1 = "boolean"
            java.lang.String[] r0 = new java.lang.String[]{r6, r4, r3, r2, r1}
            java.util.ArrayList r0 = X.C948920agx.LJIIJJI(r0)
            boolean r0 = LIZLLL(r9, r0)
            r5 = 0
            if (r0 != 0) goto L29
            return r5
        L29:
            int r0 = r9.hashCode()
            switch(r0) {
                case -1325958191: goto L80;
                case -891985903: goto L6d;
                case 104431: goto L5b;
                case 3327612: goto L47;
                case 64711720: goto L31;
                default: goto L30;
            }
        L30:
            return r5
        L31:
            boolean r0 = r9.equals(r1)
            if (r0 == 0) goto L30
            java.lang.Boolean r7 = (java.lang.Boolean) r7
            boolean r1 = r7.booleanValue()
            java.lang.Boolean r8 = (java.lang.Boolean) r8
            boolean r0 = r8.booleanValue()
            if (r1 != r0) goto L46
            r5 = 1
        L46:
            return r5
        L47:
            boolean r0 = r9.equals(r4)
            if (r0 == 0) goto L30
            long r3 = X.C939940aST.LJ(r7)
            long r1 = X.C939940aST.LJ(r8)
            int r0 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r0 != 0) goto L5a
            r5 = 1
        L5a:
            return r5
        L5b:
            boolean r0 = r9.equals(r6)
            if (r0 == 0) goto L30
            int r1 = X.C939940aST.LIZLLL(r7)
            int r0 = X.C939940aST.LIZLLL(r8)
            if (r1 != r0) goto L6c
            r5 = 1
        L6c:
            return r5
        L6d:
            boolean r0 = r9.equals(r2)
            if (r0 == 0) goto L30
            java.lang.String r1 = X.C939940aST.LJFF(r7)
            java.lang.String r0 = X.C939940aST.LJFF(r8)
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            return r0
        L80:
            boolean r0 = r9.equals(r3)
            if (r0 == 0) goto L30
            double r3 = X.C939940aST.LIZIZ(r7)
            double r1 = X.C939940aST.LIZIZ(r8)
            int r0 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r0 != 0) goto L30
            r5 = 1
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C939930aSS.LIZIZ(java.lang.Object, java.lang.Object, java.lang.String):boolean");
    }
}
