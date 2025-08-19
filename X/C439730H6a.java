package X;

/* renamed from: X.0H6a, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C439730H6a {
    /* JADX WARN: Removed duplicated region for block: B:13:0x0067  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean LIZ(android.content.Context r11, android.content.Intent r12) {
        /*
            java.lang.String r0 = "context"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r11, r0)
            java.lang.String r0 = "intent"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r12, r0)
            android.content.pm.PackageManager r8 = r11.getPackageManager()
            java.lang.String r0 = "getPackageManager(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r8, r0)
            r4 = 101311(0x18bbf, float:1.41967E-40)
            boolean r0 = com.bytedance.helios.statichook.api.HeliosOptimize.shouldSkip(r4, r8)
            r3 = 1
            r1 = 0
            r2 = 65536(0x10000, float:9.18355E-41)
            if (r0 != 0) goto L67
            r0 = 2
            java.lang.Object[] r9 = new java.lang.Object[r0]
            r9[r1] = r12
            java.lang.Integer r0 = java.lang.Integer.valueOf(r2)
            r9[r3] = r0
            boolean r0 = com.bytedance.helios.statichook.api.HeliosOptimize.shouldSkip(r4, r8, r9)
            if (r0 != 0) goto L67
            com.bytedance.helios.statichook.api.HeliosApiHook r4 = new com.bytedance.helios.statichook.api.HeliosApiHook
            r4.<init>()
            com.bytedance.helios.statichook.api.ExtraInfo r11 = new com.bytedance.helios.statichook.api.ExtraInfo
            java.lang.String r0 = "(Landroid/content/Intent;I)Ljava/util/List;"
            r11.<init>(r1, r0)
            r0 = -1262311716(0xffffffffb4c2a6dc, float:-3.6256722E-7)
            r11.setHashTokenValue(r0)
            r11.psm = r1
            r5 = 101311(0x18bbf, float:1.41967E-40)
            java.lang.String r6 = "android/content/pm/PackageManager"
            java.lang.String r7 = "queryIntentActivities"
            java.lang.String r10 = "java.util.List"
            com.bytedance.helios.statichook.api.Result r1 = r4.preInvoke(r5, r6, r7, r8, r9, r10, r11)
            boolean r0 = r1.isIntercept()
            if (r0 == 0) goto L67
            java.lang.Object r0 = r1.getReturnValue()
            java.util.List r0 = (java.util.List) r0
        L5f:
            int r0 = r0.size()
            if (r0 > 0) goto L66
            r3 = 0
        L66:
            return r3
        L67:
            java.util.List r0 = r8.queryIntentActivities(r12, r2)
            goto L5f
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C439730H6a.LIZ(android.content.Context, android.content.Intent):boolean");
    }
}
