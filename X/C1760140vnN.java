package X;

/* renamed from: X.0vnN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1760140vnN {
    /* JADX WARN: Removed duplicated region for block: B:19:0x0051  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0085  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x008d  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0087 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0089 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0010 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean LIZ(com.ss.android.ugc.aweme.ml.infra.PortraitFilterConfig r8) {
        /*
            java.lang.String r0 = "config"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
            java.util.List r0 = r8.getConditions()
            r3 = 0
            if (r0 == 0) goto Lbd
            java.util.Iterator r7 = r0.iterator()
        L10:
            boolean r0 = r7.hasNext()
            r6 = 1
            if (r0 == 0) goto L8f
            java.lang.Object r5 = r7.next()
            com.ss.android.ugc.aweme.ml.infra.PortraitConditionItem r5 = (com.ss.android.ugc.aweme.ml.infra.PortraitConditionItem) r5
            X.0vnN r0 = com.ss.android.ugc.aweme.ml.infra.PortraitFilterConfig.Companion
            r0.getClass()
            X.12rW r0 = com.ss.android.portrait.api.PortraitCenterService.LJIIJ
            r0.getClass()
            com.ss.android.portrait.api.PortraitCenterService r1 = X.C19929112rW.LIZ()
            java.lang.String r0 = r5.getName()
            java.lang.String r2 = r1.LIZJ(r0)
            java.util.List r0 = r5.getInCondition()
            if (r0 == 0) goto L8d
            if (r2 == 0) goto L8b
            boolean r0 = r0.contains(r2)
            if (r0 == 0) goto L8b
            r1 = 1
        L42:
            boolean r0 = r5.getReverse()
            if (r0 == 0) goto L4b
            if (r1 != 0) goto L8d
            r1 = 1
        L4b:
            java.util.List r4 = r5.getRangeCondition()
            if (r4 == 0) goto L87
            if (r2 == 0) goto L85
            r0 = 0
            float r2 = X.C1760160vnP.LIZIZ(r0, r2)
            int r1 = r4.size()
            r0 = 2
            if (r1 < r0) goto L85
            java.lang.Object r0 = r4.get(r3)
            java.lang.Number r0 = (java.lang.Number) r0
            float r0 = r0.floatValue()
            int r0 = (r2 > r0 ? 1 : (r2 == r0 ? 0 : -1))
            if (r0 < 0) goto L85
            java.lang.Object r0 = r4.get(r6)
            java.lang.Number r0 = (java.lang.Number) r0
            float r0 = r0.floatValue()
            int r0 = (r2 > r0 ? 1 : (r2 == r0 ? 0 : -1))
            if (r0 > 0) goto L85
            r1 = 1
        L7c:
            boolean r0 = r5.getReverse()
            if (r0 == 0) goto L87
            if (r1 != 0) goto L89
            goto L10
        L85:
            r1 = 0
            goto L7c
        L87:
            if (r1 != 0) goto L10
        L89:
            r1 = 1
            goto L90
        L8b:
            r1 = 0
            goto L42
        L8d:
            r1 = 0
            goto L4b
        L8f:
            r1 = 0
        L90:
            boolean r0 = r8.getReverse()
            if (r0 == 0) goto Lbb
            if (r1 != 0) goto L99
            r3 = 1
        L99:
            java.lang.StringBuilder r2 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "pass final pass:"
            r2.append(r0)
            r1 = r3 ^ 1
            r2.append(r1)
            java.lang.String r0 = " fail:"
            r2.append(r0)
            r2.append(r3)
            java.lang.String r0 = " config:"
            r2.append(r0)
            r2.append(r8)
            com.bytedance.memoryx.StringBuilderCache.release(r2)
            return r1
        Lbb:
            r3 = r1
            goto L99
        Lbd:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1760140vnN.LIZ(com.ss.android.ugc.aweme.ml.infra.PortraitFilterConfig):boolean");
    }
}
