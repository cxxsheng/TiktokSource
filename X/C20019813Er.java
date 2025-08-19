package X;

import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.13Er, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public class C20019813Er extends C20019913Es {
    public static final List<String> LJFF = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"&&", " and ", "||", " or ", "|", "&"});
    public final String LIZJ;
    public final C20019913Es LIZLLL;
    public final C20019913Es LJ;

    /* JADX WARN: Removed duplicated region for block: B:16:0x0029 A[RETURN] */
    @Override // X.C20019913Es
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LIZ(X.C19948512ue r5) {
        /*
            r4 = this;
            java.lang.String r2 = r4.LIZJ
            int r3 = r2.hashCode()
            r0 = 38
            r1 = 0
            if (r3 == r0) goto L5f
            r0 = 124(0x7c, float:1.74E-43)
            if (r3 == r0) goto L45
            r0 = 1216(0x4c0, float:1.704E-42)
            if (r3 == r0) goto L3c
            r0 = 3968(0xf80, float:5.56E-42)
            if (r3 == r0) goto L33
            r0 = 1063549(0x103a7d, float:1.49035E-39)
            if (r3 == r0) goto L2a
            r0 = 32551241(0x1f0b149, float:8.841647E-38)
            if (r3 != r0) goto L29
            java.lang.String r0 = " and "
            boolean r0 = r2.equals(r0)
            if (r0 != 0) goto L68
        L29:
            return r1
        L2a:
            java.lang.String r0 = " or "
            boolean r0 = r2.equals(r0)
            if (r0 != 0) goto L4e
            return r1
        L33:
            java.lang.String r0 = "||"
            boolean r0 = r2.equals(r0)
            if (r0 != 0) goto L4e
            return r1
        L3c:
            java.lang.String r0 = "&&"
            boolean r0 = r2.equals(r0)
            if (r0 != 0) goto L68
            return r1
        L45:
            java.lang.String r0 = "|"
            boolean r0 = r2.equals(r0)
            if (r0 != 0) goto L4e
            return r1
        L4e:
            X.13Es r0 = r4.LIZLLL
            boolean r0 = r0.LIZ(r5)
            if (r0 != 0) goto L78
            X.13Es r0 = r4.LJ
            boolean r0 = r0.LIZ(r5)
            if (r0 == 0) goto L29
            goto L78
        L5f:
            java.lang.String r0 = "&"
            boolean r0 = r2.equals(r0)
            if (r0 != 0) goto L68
            return r1
        L68:
            X.13Es r0 = r4.LIZLLL
            boolean r0 = r0.LIZ(r5)
            if (r0 == 0) goto L29
            X.13Es r0 = r4.LJ
            boolean r0 = r0.LIZ(r5)
            if (r0 == 0) goto L29
        L78:
            r1 = 1
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C20019813Er.LIZ(X.12ue):boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C20019813Er(String filter, String op, C20019913Es part1, C20019913Es part2) {
        super(filter);
        Intrinsics.checkNotNullParameter(filter, "filter");
        Intrinsics.checkNotNullParameter(op, "op");
        Intrinsics.checkNotNullParameter(part1, "part1");
        Intrinsics.checkNotNullParameter(part2, "part2");
        this.LIZJ = op;
        this.LIZLLL = part1;
        this.LJ = part2;
    }
}
