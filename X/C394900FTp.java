package X;

/* renamed from: X.0FTp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C394900FTp {
    /* JADX WARN: Removed duplicated region for block: B:20:0x0094  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void LIZ(android.view.View r16, java.lang.CharSequence r17) {
        /*
            java.lang.String r0 = "<this>"
            r3 = r16
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r0)
            java.lang.String r0 = "text"
            r6 = r17
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            android.content.Context r1 = r3.getContext()
            java.lang.String r2 = "getContext(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r2)
            java.lang.String r0 = "accessibility"
            java.lang.Object r14 = r1.getSystemService(r0)
            boolean r0 = r14 instanceof android.view.accessibility.AccessibilityManager
            if (r0 == 0) goto L93
            android.view.accessibility.AccessibilityManager r14 = (android.view.accessibility.AccessibilityManager) r14
            r4 = 1
            r9 = 0
            if (r14 == 0) goto L93
            r1 = 101307(0x18bbb, float:1.41961E-40)
            boolean r0 = com.bytedance.helios.statichook.api.HeliosOptimize.shouldSkip(r1, r14)
            if (r0 != 0) goto L94
            java.lang.Object[] r15 = new java.lang.Object[r4]
            java.lang.Integer r0 = java.lang.Integer.valueOf(r4)
            r15[r9] = r0
            boolean r0 = com.bytedance.helios.statichook.api.HeliosOptimize.shouldSkip(r1, r14, r15)
            if (r0 != 0) goto L94
            com.bytedance.helios.statichook.api.HeliosApiHook r10 = new com.bytedance.helios.statichook.api.HeliosApiHook
            r10.<init>()
            com.bytedance.helios.statichook.api.ExtraInfo r1 = new com.bytedance.helios.statichook.api.ExtraInfo
            java.lang.String r0 = "(I)Ljava/util/List;"
            r1.<init>(r9, r0)
            r0 = 399964444(0x17d6f91c, float:1.389231E-24)
            r1.setHashTokenValue(r0)
            r1.psm = r9
            r11 = 101307(0x18bbb, float:1.41961E-40)
            java.lang.String r12 = "android/view/accessibility/AccessibilityManager"
            java.lang.String r13 = "getEnabledAccessibilityServiceList"
            java.lang.String r16 = "java.util.List"
            r17 = r1
            com.bytedance.helios.statichook.api.Result r1 = r10.preInvoke(r11, r12, r13, r14, r15, r16, r17)
            boolean r0 = r1.isIntercept()
            if (r0 == 0) goto L94
            java.lang.Object r0 = r1.getReturnValue()
            java.util.List r0 = (java.util.List) r0
        L6d:
            if (r0 == 0) goto L93
            boolean r0 = r0.isEmpty()
            if (r0 != 0) goto L93
            com.bytedance.dux.toast.DuxToastV2 r4 = com.bytedance.dux.toast.DuxToastV2.INSTANCE
            android.content.Context r5 = r3.getContext()
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r5, r2)
            r7 = 0
            r13 = 252(0xfc, float:3.53E-43)
            r8 = r7
            r10 = r9
            r11 = r7
            r12 = r9
            r14 = r7
            com.bytedance.dux.toast.IDuxToastOperation r2 = com.bytedance.dux.toast.DuxToastV2.makeShowSystemToast$default(r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14)
            if (r2 == 0) goto L93
            r1 = 3000(0xbb8, float:4.204E-42)
            r0 = 17
            r2.makeShow(r1, r0)
        L93:
            return
        L94:
            java.util.List r0 = r14.getEnabledAccessibilityServiceList(r4)
            goto L6d
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C394900FTp.LIZ(android.view.View, java.lang.CharSequence):void");
    }
}
