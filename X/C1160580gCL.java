package X;

import com.ss.android.ugc.bytex.pthread.base.proxy.PthreadTimer;

/* renamed from: X.0gCL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1160580gCL {
    public static void LIZIZ() {
        C1160570gCK c1160570gCK = C1160810gCi.LIZ;
        if (C1160520gCF.LJ.LIZ()) {
            C1160630gCQ c1160630gCQ = c1160570gCK.LIZ;
            if (c1160630gCQ != null) {
                C1160650gCS c1160650gCS = C1160820gCj.LIZ;
                if (c1160650gCS.LIZLLL) {
                    c1160630gCQ.LJIIIZ = false;
                    if (c1160650gCS.LIZIZ != null && c1160650gCS.LJIIJ != null && c1160650gCS.LIZ != null && c1160650gCS.LIZLLL) {
                        C1160470gCA.LIZ("StepSensorManager", "real unRegisterPedometerListener");
                        c1160650gCS.LIZIZ.unregisterListener(c1160650gCS.LJIIJ, c1160650gCS.LIZ);
                        c1160650gCS.LIZLLL = false;
                        c1160650gCS.LJI = false;
                    }
                    PthreadTimer pthreadTimer = c1160630gCQ.LIZLLL;
                    if (pthreadTimer != null) {
                        pthreadTimer.cancel();
                    }
                    c1160630gCQ.LIZLLL = null;
                    c1160630gCQ.getClass();
                    c1160630gCQ.LJ = false;
                }
            }
            C1160470gCA.LIZ("PedometerManager", "unRegisterPedometerListener");
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x008c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZ() {
        /*
            X.0gCK r1 = X.C1160810gCi.LIZ
            X.0gCF r0 = X.C1160520gCF.LJ
            boolean r0 = r0.LIZ()
            if (r0 == 0) goto L8b
            X.0gCQ r1 = r1.LIZ
            if (r1 == 0) goto L84
            X.0gCS r5 = X.C1160820gCj.LIZ
            boolean r0 = r5.LIZLLL
            if (r0 != 0) goto L84
            r4 = 1
            r1.LJIIIZ = r4
            android.hardware.SensorManager r0 = r5.LIZIZ
            if (r0 == 0) goto L84
            X.0gCR r0 = r5.LJIIJ
            if (r0 == 0) goto L84
            android.hardware.Sensor r0 = r5.LIZ
            if (r0 == 0) goto L84
            boolean r0 = r5.LIZLLL
            if (r0 != 0) goto L84
            java.lang.String r1 = "StepSensorManager"
            java.lang.String r0 = "real registerPedometerListener"
            X.C1160470gCA.LIZ(r1, r0)
            android.hardware.SensorManager r11 = r5.LIZIZ
            X.0gCR r6 = r5.LJIIJ
            android.hardware.Sensor r3 = r5.LIZ
            r7 = 100700(0x1895c, float:1.41111E-40)
            boolean r0 = com.bytedance.helios.statichook.api.HeliosOptimize.shouldSkip(r7, r11)
            r2 = 0
            if (r0 != 0) goto L8c
            r0 = 3
            java.lang.Object[] r12 = new java.lang.Object[r0]
            r12[r2] = r6
            r12[r4] = r3
            r1 = 2
            java.lang.Integer r0 = java.lang.Integer.valueOf(r2)
            r12[r1] = r0
            boolean r0 = com.bytedance.helios.statichook.api.HeliosOptimize.shouldSkip(r7, r11, r12)
            if (r0 != 0) goto L8c
            com.bytedance.helios.statichook.api.HeliosApiHook r7 = new com.bytedance.helios.statichook.api.HeliosApiHook
            r7.<init>()
            com.bytedance.helios.statichook.api.ExtraInfo r14 = new com.bytedance.helios.statichook.api.ExtraInfo
            java.lang.String r0 = "(Landroid/hardware/SensorEventListener;Landroid/hardware/Sensor;I)Z"
            r14.<init>(r2, r0)
            r0 = 1990673540(0x76a74484, float:1.6962954E33)
            r14.setHashTokenValue(r0)
            r14.psm = r2
            r8 = 100700(0x1895c, float:1.41111E-40)
            java.lang.String r9 = "android/hardware/SensorManager"
            java.lang.String r10 = "registerListener"
            java.lang.String r13 = "boolean"
            com.bytedance.helios.statichook.api.Result r1 = r7.preInvoke(r8, r9, r10, r11, r12, r13, r14)
            boolean r0 = r1.isIntercept()
            if (r0 == 0) goto L8c
            java.lang.Object r0 = r1.getReturnValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            r0.booleanValue()
        L82:
            r5.LIZLLL = r4
        L84:
            java.lang.String r1 = "PedometerManager"
            java.lang.String r0 = "registerPedometerListener"
            X.C1160470gCA.LIZ(r1, r0)
        L8b:
            return
        L8c:
            r11.registerListener(r6, r3, r2)
            goto L82
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1160580gCL.LIZ():void");
    }
}
