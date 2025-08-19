package X;

/* renamed from: X.0MoO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C583850MoO {
    public static final /* synthetic */ int LIZ = 0;

    /* JADX WARN: Removed duplicated region for block: B:30:0x006a  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00c5  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00cd A[PHI: r1
      0x00cd: PHI (r1v5 java.lang.String) = (r1v4 java.lang.String), (r1v11 java.lang.String), (r1v11 java.lang.String) binds: [B:61:0x00ca, B:39:0x0085, B:41:0x008b] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static com.bytedance.android.shopping.api.mall.model.BackgroundWrapper LIZ(java.lang.String r10) {
        /*
            java.lang.String r8 = "1"
            java.lang.String r7 = "java/lang/Exception"
            java.lang.String r6 = "decski"
            java.lang.String r5 = "c.b.a.sh.ma.bac2.BackgroundUtil"
            com.google.gson.Gson r1 = new com.google.gson.Gson     // Catch: java.lang.Exception -> L16
            r1.<init>()     // Catch: java.lang.Exception -> L16
            java.lang.Class<com.bytedance.android.shopping.api.mall.model.SkinConfig> r0 = com.bytedance.android.shopping.api.mall.model.SkinConfig.class
            java.lang.Object r3 = r1.fromJson(r10, r0)     // Catch: java.lang.Exception -> L16
            com.bytedance.android.shopping.api.mall.model.SkinConfig r3 = (com.bytedance.android.shopping.api.mall.model.SkinConfig) r3     // Catch: java.lang.Exception -> L16
            goto L20
        L16:
            r0 = move-exception
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, r5, r6, r7, r8)
            com.bytedance.android.shopping.api.mall.model.SkinConfig r3 = new com.bytedance.android.shopping.api.mall.model.SkinConfig
            r0 = 0
            r3.<init>(r0, r0, r0)
        L20:
            r2 = 0
            if (r3 == 0) goto L2e
            java.lang.String r0 = r3.getExtra()
        L27:
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            if (r0 != 0) goto L6a
            goto L30
        L2e:
            r0 = r2
            goto L27
        L30:
            com.google.gson.Gson r4 = new com.google.gson.Gson     // Catch: java.lang.Exception -> L53
            r4.<init>()     // Catch: java.lang.Exception -> L53
            if (r3 == 0) goto L38
            goto L3a
        L38:
            r1 = r2
            goto L3e
        L3a:
            java.lang.String r1 = r3.getExtra()     // Catch: java.lang.Exception -> L53
        L3e:
            java.lang.Class<com.bytedance.android.shopping.api.mall.model.SkinExtraData> r0 = com.bytedance.android.shopping.api.mall.model.SkinExtraData.class
            java.lang.Object r0 = r4.fromJson(r1, r0)     // Catch: java.lang.Exception -> L53
            com.bytedance.android.shopping.api.mall.model.SkinExtraData r0 = (com.bytedance.android.shopping.api.mall.model.SkinExtraData) r0     // Catch: java.lang.Exception -> L53
            if (r0 == 0) goto L6a
            java.lang.Boolean r0 = r0.isDarkMode()     // Catch: java.lang.Exception -> L53
            if (r0 == 0) goto L6a
            boolean r4 = r0.booleanValue()     // Catch: java.lang.Exception -> L53
            goto L6b
        L53:
            r4 = move-exception
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r5, r6, r7, r8)
            com.bytedance.android.ec.hybrid.ECHybrid r0 = com.bytedance.android.ec.hybrid.ECHybrid.INSTANCE
            com.bytedance.android.ec.hybrid.hostapi.IHybridHostService r1 = r0.obtainECHostService()
            if (r1 == 0) goto L6a
            java.lang.String r0 = r4.getMessage()
            if (r0 != 0) goto L67
            java.lang.String r0 = ""
        L67:
            r1.ensureNotReachHere(r0)
        L6a:
            r4 = 0
        L6b:
            com.bytedance.android.shopping.api.mall.model.BackgroundWrapper r5 = new com.bytedance.android.shopping.api.mall.model.BackgroundWrapper
            com.bytedance.android.shopping.api.mall.model.BackgroundInfo r6 = new com.bytedance.android.shopping.api.mall.model.BackgroundInfo
            if (r3 == 0) goto Lc9
            com.bytedance.android.shopping.api.mall.model.SkinConfigStyle r0 = r3.getLight()
            if (r0 == 0) goto Lc9
            com.bytedance.android.shopping.api.mall.model.SkinConfigPage r0 = r0.getPageStyle()
            if (r0 == 0) goto Lc9
            java.lang.String r1 = r0.getBgColor()
        L81:
            com.bytedance.android.shopping.api.mall.model.SkinConfigStyle r0 = r3.getLight()
            if (r0 == 0) goto Lcd
            com.bytedance.android.shopping.api.mall.model.SkinConfigPage r0 = r0.getPageStyle()
            if (r0 == 0) goto Lcd
            java.lang.String r0 = r0.getBgUrl()
        L91:
            r6.<init>(r1, r0)
            com.bytedance.android.shopping.api.mall.model.BackgroundInfo r7 = new com.bytedance.android.shopping.api.mall.model.BackgroundInfo
            if (r3 == 0) goto Lc5
            com.bytedance.android.shopping.api.mall.model.SkinConfigStyle r0 = r3.getDark()
            if (r0 == 0) goto Lc5
            com.bytedance.android.shopping.api.mall.model.SkinConfigPage r0 = r0.getPageStyle()
            if (r0 == 0) goto Lc5
            java.lang.String r1 = r0.getBgColor()
        La8:
            com.bytedance.android.shopping.api.mall.model.SkinConfigStyle r0 = r3.getDark()
            if (r0 == 0) goto Lb8
            com.bytedance.android.shopping.api.mall.model.SkinConfigPage r0 = r0.getPageStyle()
            if (r0 == 0) goto Lb8
            java.lang.String r2 = r0.getBgUrl()
        Lb8:
            r7.<init>(r1, r2)
            r8 = 0
            java.lang.Boolean r10 = java.lang.Boolean.valueOf(r4)
            r9 = r8
            r5.<init>(r6, r7, r8, r9, r10)
            return r5
        Lc5:
            r1 = r2
            if (r3 == 0) goto Lb8
            goto La8
        Lc9:
            r1 = r2
            if (r3 == 0) goto Lcd
            goto L81
        Lcd:
            r0 = r2
            goto L91
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C583850MoO.LIZ(java.lang.String):com.bytedance.android.shopping.api.mall.model.BackgroundWrapper");
    }
}
