package X;

/* renamed from: X.0xPc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1822290xPc {
    public static final /* synthetic */ int LIZ = 0;

    /* JADX WARN: Removed duplicated region for block: B:6:0x000f A[PHI: r10
      0x000f: PHI (r10v1 android.app.Activity) = (r10v0 android.app.Activity), (r10v2 android.app.Activity) binds: [B:3:0x0005, B:5:0x000d] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.util.List LIZ(android.app.Activity r10) {
        /*
            java.util.ArrayList r5 = new java.util.ArrayList
            r5.<init>()
            if (r10 != 0) goto Lf
            com.bytedance.android.xr.impl.XrPerfMonitorImpl r0 = com.bytedance.android.xr.impl.XrPerfMonitorImpl.LIZ
            android.app.Activity r10 = com.ss.android.ugc.aweme.utils.ActivityStack.getValidTopActivity()
            if (r10 == 0) goto Lad
        Lf:
            com.bytedance.android.xferrari.context.XQContext r9 = com.bytedance.android.xferrari.context.XQContext.INSTANCE
            X.0xAr r0 = r9.getMainProxy()
            r4 = 1
            r3 = 0
            if (r0 == 0) goto Lb1
            boolean r0 = r0.LJI(r10)
            if (r0 != r4) goto Lb1
            r8 = 1
        L20:
            X.0xAr r0 = r9.getMainProxy()
            if (r0 == 0) goto Lae
            boolean r0 = r0.LIZLLL(r10, r4)
            if (r0 != r4) goto Lae
            r7 = 1
        L2d:
            com.bytedance.android.xr.log.XrRtcLogger r6 = com.bytedance.android.xr.log.XrRtcLogger.LIZ
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "getForbidenRegions, isInFeedDetailPage = "
            r1.append(r0)
            r1.append(r8)
            java.lang.String r0 = ", isInMainFeedPage = "
            r1.append(r0)
            r1.append(r7)
            java.lang.String r2 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            r1 = 0
            java.lang.String r0 = "XrCallingForbiddenRegionManager"
            X.C1822560xQ3.LIZLLL(r6, r1, r0, r2, r4)
            if (r8 != 0) goto L51
            if (r7 == 0) goto Lad
        L51:
            com.bytedance.android.xr.floating.XrForbiddenRegion r6 = new com.bytedance.android.xr.floating.XrForbiddenRegion
            android.content.Context r0 = r9.getContextSecurity()
            java.lang.String r1 = "context"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r0, r1)
            android.content.Context r0 = r9.getContextSecurity()
            int r0 = X.C0W46.LIZ(r0)
            float r2 = (float) r0
            android.content.Context r0 = r9.getContextSecurity()
            int r0 = X.C0W46.LIZIZ(r0)
            float r0 = (float) r0
            float r2 = r2 - r0
            r0 = 1137180672(0x43c80000, float:400.0)
            java.lang.Float r0 = java.lang.Float.valueOf(r0)
            java.lang.Number r0 = X.C1814130xCS.LIZ(r0)
            float r0 = r0.floatValue()
            float r2 = r2 - r0
            android.content.Context r0 = r9.getContextSecurity()
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r0, r1)
            android.content.Context r0 = r9.getContextSecurity()
            int r0 = X.C0W46.LIZ(r0)
            float r1 = (float) r0
            android.content.Context r0 = r9.getContextSecurity()
            int r0 = X.C0W46.LIZIZ(r0)
            float r0 = (float) r0
            float r1 = r1 - r0
            r0 = 1114636288(0x42700000, float:60.0)
            java.lang.Float r0 = java.lang.Float.valueOf(r0)
            java.lang.Number r0 = X.C1814130xCS.LIZ(r0)
            float r0 = r0.floatValue()
            float r1 = r1 - r0
            r6.<init>(r3, r4, r2, r1)
            r5.add(r6)
        Lad:
            return r5
        Lae:
            r7 = 0
            goto L2d
        Lb1:
            r8 = 0
            goto L20
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1822290xPc.LIZ(android.app.Activity):java.util.List");
    }
}
