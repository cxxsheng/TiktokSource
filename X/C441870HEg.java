package X;

/* renamed from: X.0HEg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C441870HEg {
    public static String[] LIZ;

    /* JADX WARN: Removed duplicated region for block: B:17:0x0093  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0098  */
    /* JADX WARN: Type inference failed for: r13v0 */
    /* JADX WARN: Type inference failed for: r13v1, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r13v2 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.util.Map<java.lang.String, java.lang.Boolean> LIZ(android.content.Context r23) {
        /*
            java.util.HashMap r8 = new java.util.HashMap
            r8.<init>()
            java.lang.String[] r7 = X.C441870HEg.LIZ
            if (r7 == 0) goto L9a
            int r6 = r7.length
            r13 = 0
            r5 = 0
        Lc:
            if (r5 >= r6) goto L9a
            r4 = r7[r5]
            boolean r0 = android.text.TextUtils.isEmpty(r4)
            if (r0 != 0) goto L98
            int r3 = android.os.Process.myPid()
            int r2 = android.os.Process.myUid()
            r11 = 102607(0x190cf, float:1.43783E-40)
            r9 = r23
            boolean r0 = com.bytedance.helios.statichook.api.HeliosOptimize.shouldSkip(r11, r9)
            r14 = 1
            if (r0 != 0) goto L93
            r0 = 3
            java.lang.Object[] r10 = new java.lang.Object[r0]
            r10[r13] = r4
            java.lang.Integer r0 = java.lang.Integer.valueOf(r3)
            r10[r14] = r0
            r1 = 2
            java.lang.Integer r0 = java.lang.Integer.valueOf(r2)
            r10[r1] = r0
            boolean r0 = com.bytedance.helios.statichook.api.HeliosOptimize.shouldSkip(r11, r9, r10)
            if (r0 != 0) goto L93
            com.bytedance.helios.statichook.api.HeliosApiHook r15 = new com.bytedance.helios.statichook.api.HeliosApiHook
            r15.<init>()
            com.bytedance.helios.statichook.api.ExtraInfo r1 = new com.bytedance.helios.statichook.api.ExtraInfo
            java.lang.String r0 = "(Ljava/lang/String;II)I"
            r1.<init>(r13, r0)
            r12 = 37421326(0x23b010e, float:1.3738893E-37)
            java.lang.String r11 = java.lang.String.valueOf(r12)
            java.lang.String r0 = "auto_cert_"
            java.lang.String r0 = r0.concat(r11)
            r1.proxyCallerToken = r0
            r1.setHashTokenValue(r12)
            r1.psm = r13
            r16 = 102607(0x190cf, float:1.43783E-40)
            java.lang.String r17 = "android/content/Context"
            java.lang.String r18 = "checkPermission"
            java.lang.String r21 = "int"
            r19 = r9
            r20 = r10
            r22 = r1
            com.bytedance.helios.statichook.api.Result r1 = r15.preInvoke(r16, r17, r18, r19, r20, r21, r22)
            boolean r0 = r1.isIntercept()
            if (r0 == 0) goto L93
            java.lang.Object r0 = r1.getReturnValue()
            java.lang.Integer r0 = (java.lang.Integer) r0
            int r0 = r0.intValue()
        L85:
            if (r0 != 0) goto L98
        L87:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r14)
            r8.put(r4, r0)
            int r5 = r5 + 1
            r13 = 0
            goto Lc
        L93:
            int r0 = r9.checkPermission(r4, r3, r2)
            goto L85
        L98:
            r14 = 0
            goto L87
        L9a:
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C441870HEg.LIZ(android.content.Context):java.util.Map");
    }
}
