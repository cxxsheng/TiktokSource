package X;

/* renamed from: X.0Hty, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C459910Hty {
    /* JADX WARN: Removed duplicated region for block: B:14:0x0073  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean LIZ() {
        /*
            android.app.ActivityManager$RunningAppProcessInfo r6 = new android.app.ActivityManager$RunningAppProcessInfo
            r6.<init>()
            android.app.ActivityManager.getMyMemoryState(r6)
            r1 = 10000003(0x989683, float:1.4012989E-38)
            boolean r0 = com.bytedance.helios.statichook.api.HeliosOptimize.shouldSkip(r1, r6)
            r10 = 0
            if (r0 != 0) goto L73
            java.lang.Object[] r7 = new java.lang.Object[r10]
            boolean r0 = com.bytedance.helios.statichook.api.HeliosOptimize.shouldSkip(r1, r6, r7)
            if (r0 != 0) goto L73
            com.bytedance.helios.statichook.api.HeliosApiHook r2 = new com.bytedance.helios.statichook.api.HeliosApiHook
            r2.<init>()
            com.bytedance.helios.statichook.api.ExtraInfo r9 = new com.bytedance.helios.statichook.api.ExtraInfo
            java.lang.String r0 = "I"
            r9.<init>(r10, r0)
            r0 = -1775703362(0xffffffff9628eabe, float:-1.3645003E-25)
            r9.setHashTokenValue(r0)
            r9.psm = r10
            r3 = 10000003(0x989683, float:1.4012989E-38)
            java.lang.String r4 = "android/app/ActivityManager$RunningAppProcessInfo"
            java.lang.String r5 = "importance"
            java.lang.String r8 = "int"
            com.bytedance.helios.statichook.api.Result r1 = r2.preInvoke(r3, r4, r5, r6, r7, r8, r9)
            boolean r0 = r1.isIntercept()
            if (r0 == 0) goto L5c
            java.lang.String r4 = "android/app/ActivityManager$RunningAppProcessInfo"
            java.lang.String r5 = "importance"
            java.lang.Object r8 = r1.getReturnValue()
            r2.postInvoke(r3, r4, r5, r6, r7, r8, r9, r10)
            java.lang.Object r0 = r1.getReturnValue()
            java.lang.Integer r0 = (java.lang.Integer) r0
            int r0 = r0.intValue()
        L56:
            r1 = 100
            if (r0 != r1) goto L5b
            r10 = 1
        L5b:
            return r10
        L5c:
            int r0 = r6.importance
            java.lang.String r13 = "android/app/ActivityManager$RunningAppProcessInfo"
            java.lang.String r14 = "importance"
            java.lang.Integer r17 = java.lang.Integer.valueOf(r0)
            r19 = 1
            r11 = r2
            r12 = r3
            r15 = r6
            r16 = r7
            r18 = r9
            r11.postInvoke(r12, r13, r14, r15, r16, r17, r18, r19)
            goto L56
        L73:
            int r0 = r6.importance
            goto L56
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C459910Hty.LIZ():boolean");
    }
}
