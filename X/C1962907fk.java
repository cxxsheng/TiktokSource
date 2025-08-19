package X;

/* renamed from: X.07fk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1962907fk {
    /* JADX WARN: Removed duplicated region for block: B:13:0x0053  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0091  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static android.content.Intent LIZ(android.media.projection.MediaProjectionManager r11) {
        /*
            java.lang.String r0 = "projectionManager"
            r8 = r11
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
            int r3 = android.os.Build.VERSION.SDK_INT
            r0 = 34
            r2 = -1065260499(0xffffffffc0816a2d, float:-4.044211)
            r1 = 0
            r5 = 102100(0x18ed4, float:1.43073E-40)
            if (r3 < r0) goto L58
            android.media.projection.MediaProjectionConfig r3 = android.media.projection.MediaProjectionConfig.createConfigForDefaultDisplay()
            boolean r0 = com.bytedance.helios.statichook.api.HeliosOptimize.shouldSkip(r5, r8)
            if (r0 != 0) goto L53
            r0 = 1
            java.lang.Object[] r9 = new java.lang.Object[r0]
            r9[r1] = r3
            boolean r0 = com.bytedance.helios.statichook.api.HeliosOptimize.shouldSkip(r5, r8, r9)
            if (r0 != 0) goto L53
            com.bytedance.helios.statichook.api.HeliosApiHook r4 = new com.bytedance.helios.statichook.api.HeliosApiHook
            r4.<init>()
            com.bytedance.helios.statichook.api.ExtraInfo r11 = new com.bytedance.helios.statichook.api.ExtraInfo
            java.lang.String r0 = "(Landroid/media/projection/MediaProjectionConfig;)Landroid/content/Intent;"
            r11.<init>(r1, r0)
            r11.setHashTokenValue(r2)
            r11.psm = r1
            java.lang.String r6 = "android/media/projection/MediaProjectionManager"
            java.lang.String r7 = "createScreenCaptureIntent"
            java.lang.String r10 = "android.content.Intent"
            com.bytedance.helios.statichook.api.Result r1 = r4.preInvoke(r5, r6, r7, r8, r9, r10, r11)
            boolean r0 = r1.isIntercept()
            if (r0 == 0) goto L53
            java.lang.Object r0 = r1.getReturnValue()
            android.content.Intent r0 = (android.content.Intent) r0
        L4f:
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            return r0
        L53:
            android.content.Intent r0 = r8.createScreenCaptureIntent(r3)
            goto L4f
        L58:
            boolean r0 = com.bytedance.helios.statichook.api.HeliosOptimize.shouldSkip(r5, r8)
            if (r0 != 0) goto L91
            java.lang.Object[] r9 = new java.lang.Object[r1]
            boolean r0 = com.bytedance.helios.statichook.api.HeliosOptimize.shouldSkip(r5, r8, r9)
            if (r0 != 0) goto L91
            com.bytedance.helios.statichook.api.HeliosApiHook r4 = new com.bytedance.helios.statichook.api.HeliosApiHook
            r4.<init>()
            com.bytedance.helios.statichook.api.ExtraInfo r11 = new com.bytedance.helios.statichook.api.ExtraInfo
            java.lang.String r0 = "()Landroid/content/Intent;"
            r11.<init>(r1, r0)
            r11.setHashTokenValue(r2)
            r11.psm = r1
            java.lang.String r6 = "android/media/projection/MediaProjectionManager"
            java.lang.String r7 = "createScreenCaptureIntent"
            java.lang.String r10 = "android.content.Intent"
            com.bytedance.helios.statichook.api.Result r1 = r4.preInvoke(r5, r6, r7, r8, r9, r10, r11)
            boolean r0 = r1.isIntercept()
            if (r0 == 0) goto L91
            java.lang.Object r0 = r1.getReturnValue()
            android.content.Intent r0 = (android.content.Intent) r0
        L8d:
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            return r0
        L91:
            android.content.Intent r0 = r8.createScreenCaptureIntent()
            goto L8d
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1962907fk.LIZ(android.media.projection.MediaProjectionManager):android.content.Intent");
    }
}
