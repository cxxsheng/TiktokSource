package X;

/* renamed from: X.14F0, reason: invalid class name */
/* loaded from: classes36.dex */
public final class C14F0 {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0020 A[PHI: r5
      0x0020: PHI (r5v3 java.lang.String) = (r5v0 java.lang.String), (r5v4 java.lang.String) binds: [B:13:0x001e, B:11:0x001a] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:20:0x002b A[PHI: r5
      0x002b: PHI (r5v1 java.lang.String) = (r5v0 java.lang.String), (r5v3 java.lang.String), (r5v3 java.lang.String) binds: [B:13:0x001e, B:19:0x0029, B:17:0x0025] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0035  */
    /* JADX WARN: Type inference failed for: r3v2, types: [X.14F1] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static X.C14F1 LIZ(com.ss.ugc.aweme.BtnUnit r8) {
        /*
            java.lang.String r0 = "btnUnit"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
            com.ss.ugc.aweme.BtnTextInfo r0 = r8.content
            r3 = 0
            if (r0 == 0) goto L43
            java.lang.String r4 = r0.content
        Lc:
            com.ss.ugc.aweme.BtnActionInfo r2 = r8.clickAction
            if (r4 == 0) goto L3f
            if (r2 == 0) goto L3f
            X.14F1 r3 = new X.14F1
            com.ss.ugc.aweme.BtnContainerStyle r0 = r8.containerStyle
            if (r0 == 0) goto L1c
            java.lang.String r5 = r0.color
            if (r5 != 0) goto L20
        L1c:
            java.lang.String r5 = "#26FFFFFF"
            if (r0 == 0) goto L2b
        L20:
            int r1 = r0.gradientType
            if (r1 == 0) goto L40
            r0 = 1
            if (r1 != r0) goto L2b
            com.ss.android.ugc.aweme.feed.bottombtn.framework.constrant.BtnGradientType r6 = com.ss.android.ugc.aweme.feed.bottombtn.framework.constrant.BtnGradientType.CHANGE_COLOR
        L29:
            if (r6 != 0) goto L2d
        L2b:
            com.ss.android.ugc.aweme.feed.bottombtn.framework.constrant.BtnGradientType r6 = com.ss.android.ugc.aweme.feed.bottombtn.framework.constrant.BtnGradientType.NO_COLOR_CHANGE
        L2d:
            com.ss.ugc.aweme.BtnIconInfo r7 = r8.icon
            X.14Ed r8 = X.C20273314Ee.LIZ(r8)
            if (r8 != 0) goto L3c
            X.14Ed r8 = new X.14Ed
            com.ss.android.ugc.aweme.feed.bottombtn.framework.constrant.BtnExitType r0 = com.ss.android.ugc.aweme.feed.bottombtn.framework.constrant.BtnExitType.NONE
            r8.<init>(r2, r0)
        L3c:
            r3.<init>(r4, r5, r6, r7, r8)
        L3f:
            return r3
        L40:
            com.ss.android.ugc.aweme.feed.bottombtn.framework.constrant.BtnGradientType r6 = com.ss.android.ugc.aweme.feed.bottombtn.framework.constrant.BtnGradientType.NO_COLOR_CHANGE
            goto L29
        L43:
            r4 = r3
            goto Lc
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C14F0.LIZ(com.ss.ugc.aweme.BtnUnit):X.14F1");
    }
}
