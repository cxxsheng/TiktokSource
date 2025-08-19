package X;

/* renamed from: X.0H7e, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C440030H7e {
    public static volatile String LIZ;

    /* JADX WARN: Removed duplicated region for block: B:35:0x00b0  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean LIZ(android.content.Context r11) {
        /*
            boolean r0 = X.C440580H9h.LIZ()
            if (r0 == 0) goto Lb
            boolean r0 = X.C709802j7.LIZJ(r11)
            return r0
        Lb:
            java.lang.String r0 = X.C440030H7e.LIZ
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            r10 = 0
            if (r0 != 0) goto L28
            java.lang.String r2 = X.C440030H7e.LIZ
        L16:
            java.lang.String r1 = r11.getPackageName()
            boolean r0 = android.text.TextUtils.isEmpty(r2)
            if (r0 != 0) goto Lb5
            boolean r0 = android.text.TextUtils.equals(r2, r1)
            if (r0 != 0) goto Lb5
            r0 = 0
            return r0
        L28:
            java.lang.String r0 = "activity"
            java.lang.Object r6 = r11.getSystemService(r0)
            android.app.ActivityManager r6 = (android.app.ActivityManager) r6
            r1 = 101303(0x18bb7, float:1.41956E-40)
            boolean r0 = com.bytedance.helios.statichook.api.HeliosOptimize.shouldSkip(r1, r6)
            if (r0 != 0) goto Lb0
            java.lang.Object[] r7 = new java.lang.Object[r10]
            boolean r0 = com.bytedance.helios.statichook.api.HeliosOptimize.shouldSkip(r1, r6, r7)
            if (r0 != 0) goto Lb0
            com.bytedance.helios.statichook.api.HeliosApiHook r2 = new com.bytedance.helios.statichook.api.HeliosApiHook
            r2.<init>()
            com.bytedance.helios.statichook.api.ExtraInfo r9 = new com.bytedance.helios.statichook.api.ExtraInfo
            java.lang.String r0 = "()Ljava/util/List;"
            r9.<init>(r10, r0)
            r0 = 1169681693(0x45b7ed1d, float:5885.639)
            r9.setHashTokenValue(r0)
            r9.psm = r10
            r3 = 101303(0x18bb7, float:1.41956E-40)
            java.lang.String r4 = "android/app/ActivityManager"
            java.lang.String r5 = "getRunningAppProcesses"
            java.lang.String r8 = "java.util.List"
            com.bytedance.helios.statichook.api.Result r1 = r2.preInvoke(r3, r4, r5, r6, r7, r8, r9)
            boolean r0 = r1.isIntercept()
            if (r0 == 0) goto La3
            java.lang.String r4 = "android/app/ActivityManager"
            java.lang.String r5 = "getRunningAppProcesses"
            java.lang.Object r8 = r1.getReturnValue()
            r2.postInvoke(r3, r4, r5, r6, r7, r8, r9, r10)
            java.lang.Object r8 = r1.getReturnValue()
            java.util.List r8 = (java.util.List) r8
        L79:
            if (r8 != 0) goto L81
            r0 = 0
        L7c:
            X.C440030H7e.LIZ = r0
            java.lang.String r2 = X.C440030H7e.LIZ
            goto L16
        L81:
            java.util.Iterator r3 = r8.iterator()
        L85:
            boolean r0 = r3.hasNext()
            if (r0 == 0) goto L9e
            java.lang.Object r2 = r3.next()
            android.app.ActivityManager$RunningAppProcessInfo r2 = (android.app.ActivityManager.RunningAppProcessInfo) r2
            int r1 = r2.pid
            int r0 = android.os.Process.myPid()
            if (r1 != r0) goto L85
            java.lang.String r0 = r2.processName
            if (r0 == 0) goto L85
            goto L7c
        L9e:
            java.lang.String r0 = r11.getPackageName()
            goto L7c
        La3:
            java.util.List r8 = r6.getRunningAppProcesses()
            java.lang.String r4 = "android/app/ActivityManager"
            java.lang.String r5 = "getRunningAppProcesses"
            r10 = 1
            r2.postInvoke(r3, r4, r5, r6, r7, r8, r9, r10)
            goto L79
        Lb0:
            java.util.List r8 = r6.getRunningAppProcesses()
            goto L79
        Lb5:
            r0 = 1
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C440030H7e.LIZ(android.content.Context):boolean");
    }
}
