package X;

/* renamed from: X.0H65, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0H65 {
    /* JADX WARN: Removed duplicated region for block: B:18:0x006c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean LIZ(android.app.Activity r12) {
        /*
            r0 = 1
            if (r12 != 0) goto L4
            return r0
        L4:
            android.content.ComponentName r7 = r12.getCallingActivity()
            if (r7 != 0) goto Lb
            return r0
        Lb:
            r3 = 101322(0x18bca, float:1.41982E-40)
            boolean r1 = com.bytedance.helios.statichook.api.HeliosOptimize.shouldSkip(r3, r7)
            if (r1 != 0) goto L6c
            r2 = 0
            java.lang.Object[] r8 = new java.lang.Object[r2]
            boolean r1 = com.bytedance.helios.statichook.api.HeliosOptimize.shouldSkip(r3, r7, r8)
            if (r1 != 0) goto L6c
            com.bytedance.helios.statichook.api.HeliosApiHook r3 = new com.bytedance.helios.statichook.api.HeliosApiHook
            r3.<init>()
            com.bytedance.helios.statichook.api.ExtraInfo r10 = new com.bytedance.helios.statichook.api.ExtraInfo
            java.lang.String r1 = "()Ljava/lang/String;"
            r10.<init>(r2, r1)
            r1 = -361085085(0xffffffffea7a4763, float:-7.564214E25)
            r10.setHashTokenValue(r1)
            r10.psm = r0
            r4 = 101322(0x18bca, float:1.41982E-40)
            java.lang.String r5 = "android/content/ComponentName"
            java.lang.String r6 = "getPackageName"
            java.lang.String r9 = "java.lang.String"
            com.bytedance.helios.statichook.api.Result r2 = r3.preInvoke(r4, r5, r6, r7, r8, r9, r10)
            boolean r1 = r2.isIntercept()
            if (r1 == 0) goto L59
            java.lang.String r5 = "android/content/ComponentName"
            java.lang.String r6 = "getPackageName"
            java.lang.Object r9 = r2.getReturnValue()
            r11 = 0
            r3.postInvoke(r4, r5, r6, r7, r8, r9, r10, r11)
            java.lang.Object r1 = r2.getReturnValue()
            java.lang.String r1 = (java.lang.String) r1
        L56:
            if (r1 != 0) goto L71
            return r0
        L59:
            java.lang.String r1 = r7.getPackageName()
            java.lang.String r5 = "android/content/ComponentName"
            java.lang.String r6 = "getPackageName"
            r3 = r3
            r4 = r4
            r7 = r7
            r8 = r8
            r9 = r1
            r10 = r10
            r11 = r0
            r3.postInvoke(r4, r5, r6, r7, r8, r9, r10, r11)
            goto L56
        L6c:
            java.lang.String r1 = r7.getPackageName()
            goto L56
        L71:
            java.lang.String r0 = r12.getPackageName()
            boolean r0 = r1.equals(r0)
            r0 = r0 ^ 1
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0H65.LIZ(android.app.Activity):boolean");
    }
}
