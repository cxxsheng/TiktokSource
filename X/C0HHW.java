package X;

/* renamed from: X.0HHW, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0HHW {
    /* JADX WARN: Removed duplicated region for block: B:11:0x0058  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final boolean LIZ(android.view.accessibility.AccessibilityManager r10) {
        /*
            java.lang.String r0 = "manager"
            r7 = r10
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            r3 = 101307(0x18bbb, float:1.41961E-40)
            boolean r0 = com.bytedance.helios.statichook.api.HeliosOptimize.shouldSkip(r3, r7)
            r2 = 1
            if (r0 != 0) goto L58
            java.lang.Object[] r8 = new java.lang.Object[r2]
            java.lang.Integer r0 = java.lang.Integer.valueOf(r2)
            r1 = 0
            r8[r1] = r0
            boolean r0 = com.bytedance.helios.statichook.api.HeliosOptimize.shouldSkip(r3, r7, r8)
            if (r0 != 0) goto L58
            com.bytedance.helios.statichook.api.HeliosApiHook r3 = new com.bytedance.helios.statichook.api.HeliosApiHook
            r3.<init>()
            com.bytedance.helios.statichook.api.ExtraInfo r10 = new com.bytedance.helios.statichook.api.ExtraInfo
            java.lang.String r0 = "(I)Ljava/util/List;"
            r10.<init>(r1, r0)
            r0 = 221746497(0xd379541, float:5.6570887E-31)
            r10.setHashTokenValue(r0)
            r10.psm = r1
            r4 = 101307(0x18bbb, float:1.41961E-40)
            java.lang.String r5 = "android/view/accessibility/AccessibilityManager"
            java.lang.String r6 = "getEnabledAccessibilityServiceList"
            java.lang.String r9 = "java.util.List"
            com.bytedance.helios.statichook.api.Result r1 = r3.preInvoke(r4, r5, r6, r7, r8, r9, r10)
            boolean r0 = r1.isIntercept()
            if (r0 == 0) goto L58
            java.lang.Object r0 = r1.getReturnValue()
            java.util.List r0 = (java.util.List) r0
        L4c:
            java.lang.String r1 = "getEnabledAccessibilityServiceList(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r1)
            boolean r0 = r0.isEmpty()
            r0 = r0 ^ 1
            return r0
        L58:
            java.util.List r0 = r7.getEnabledAccessibilityServiceList(r2)
            goto L4c
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0HHW.LIZ(android.view.accessibility.AccessibilityManager):boolean");
    }
}
