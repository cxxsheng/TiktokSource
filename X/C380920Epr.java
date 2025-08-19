package X;

import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Epr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C380920Epr {
    /* JADX WARN: Removed duplicated region for block: B:20:0x0035 A[PHI: r2
      0x0035: PHI (r2v1 boolean) = (r2v0 boolean), (r2v3 boolean) binds: [B:19:0x0033, B:10:0x0016] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static X.C380910Epq LIZIZ(java.lang.String r3, java.lang.String r4, java.lang.String r5) {
        /*
            java.lang.String r0 = "source"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            if (r4 == 0) goto L32
            int r0 = r4.length()
            if (r0 == 0) goto L32
            if (r3 == 0) goto L15
            int r0 = r3.length()
            if (r0 != 0) goto L32
        L15:
            r2 = 1
            if (r4 == 0) goto L35
            r3 = r4
        L19:
            int r0 = r3.length()
            if (r0 <= 0) goto L2d
            java.util.List r1 = kotlin.collections.CollectionsKt.listOf(r3)
        L23:
            X.0Epo r0 = new X.0Epo
            r0.<init>(r1, r2, r5)
            X.0Epq r0 = r0.LIZ()
            return r0
        L2d:
            java.util.List r1 = kotlin.collections.CollectionsKt.emptyList()
            goto L23
        L32:
            r2 = 0
            if (r3 != 0) goto L19
        L35:
            java.lang.String r3 = ""
            goto L19
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C380920Epr.LIZIZ(java.lang.String, java.lang.String, java.lang.String):X.0Epq");
    }

    public static C380910Epq LIZ(List list, Function1 function1, String source, List list2) {
        Intrinsics.checkNotNullParameter(source, "source");
        boolean z = false;
        if (list2 != null && !list2.isEmpty() && (list == null || list.isEmpty())) {
            z = true;
            list = list2;
        }
        if (list == null) {
            list = CollectionsKt__CollectionsKt.emptyList();
        }
        C380890Epo c380890Epo = new C380890Epo(list, z, source);
        if (function1 != null) {
            function1.invoke(c380890Epo);
        }
        return c380890Epo.LIZ();
    }
}
