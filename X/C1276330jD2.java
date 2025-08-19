package X;

import android.os.PerformanceHintManager;

/* renamed from: X.0jD2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1276330jD2 {
    public static C1276330jD2 LIZJ;
    public PerformanceHintManager.Session LIZ;
    public PerformanceHintManager.Session LIZIZ;

    public static C1276330jD2 LIZ() {
        if (LIZJ == null) {
            synchronized (C1276330jD2.class) {
                if (LIZJ == null) {
                    LIZJ = new C1276330jD2();
                }
            }
        }
        return LIZJ;
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x005a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZIZ(int r19, android.content.Context r20) {
        /*
            r18 = this;
            int r0 = android.os.Build.VERSION.SDK_INT
            r2 = 0
            java.lang.String r6 = ","
            java.lang.String r5 = "performance_hint"
            r7 = 31
            r13 = 1
            r3 = r20
            r8 = r19
            r4 = r18
            if (r0 < r7) goto L5e
            android.os.PerformanceHintManager$Session r0 = r4.LIZIZ
            if (r0 != 0) goto L56
            com.bytedance.ies.abmock.ABManager r12 = com.bytedance.ies.abmock.ABManager.getInstance()
            java.lang.String r14 = "douyin_adpf_power_prefer_hint_ab"
            r15 = 31744(0x7c00, float:4.4483E-41)
            java.lang.Class<X.0jDE> r16 = X.C1276450jDE.class
            r17 = 0
            java.lang.Object r12 = r12.getValueSafely(r13, r14, r15, r16, r17)
            X.0jDE r12 = (X.C1276450jDE) r12
            if (r12 == 0) goto L56
            boolean r0 = r12.LIZ
            if (r0 == 0) goto L56
            java.lang.Object r10 = r3.getSystemService(r5)
            android.os.PerformanceHintManager r10 = (android.os.PerformanceHintManager) r10
            java.lang.String r0 = r12.LIZIZ
            if (r0 == 0) goto L5e
            java.lang.String[] r11 = r0.split(r6)
            int r0 = r11.length
            int[] r9 = new int[r0]
            r1 = 0
        L40:
            int r0 = r11.length
            if (r1 >= r0) goto L4e
            r0 = r11[r1]
            int r0 = com.bytedance.sysoptimizer.perflock.TaskScheduler.getThreadTid(r3, r0, r13)
            r9[r1] = r0
            int r1 = r1 + 1
            goto L40
        L4e:
            long r0 = r12.LIZJ
            android.os.PerformanceHintManager$Session r0 = r10.createHintSession(r9, r0)
            r4.LIZIZ = r0
        L56:
            android.os.PerformanceHintManager$Session r9 = r4.LIZIZ
            if (r9 == 0) goto L5e
            long r0 = (long) r8
            r9.updateTargetWorkDuration(r0)
        L5e:
            int r0 = android.os.Build.VERSION.SDK_INT
            if (r0 < r7) goto Lad
            android.os.PerformanceHintManager$Session r0 = r4.LIZ
            if (r0 != 0) goto La5
            com.bytedance.ies.abmock.ABManager r12 = com.bytedance.ies.abmock.ABManager.getInstance()
            java.lang.String r14 = "douyin_adpf_performance_prefer_hint_ab"
            r15 = 31744(0x7c00, float:4.4483E-41)
            java.lang.Class<X.0jDE> r16 = X.C1276450jDE.class
            r17 = 0
            java.lang.Object r9 = r12.getValueSafely(r13, r14, r15, r16, r17)
            X.0jDE r9 = (X.C1276450jDE) r9
            if (r9 == 0) goto La5
            boolean r0 = r9.LIZ
            if (r0 == 0) goto La5
            java.lang.Object r7 = r3.getSystemService(r5)
            android.os.PerformanceHintManager r7 = (android.os.PerformanceHintManager) r7
            java.lang.String r0 = r9.LIZIZ
            if (r0 == 0) goto Lad
            java.lang.String[] r1 = r0.split(r6)
            int r0 = r1.length
            int[] r5 = new int[r0]
        L8f:
            int r0 = r1.length
            if (r2 >= r0) goto L9d
            r0 = r1[r2]
            int r0 = com.bytedance.sysoptimizer.perflock.TaskScheduler.getThreadTid(r3, r0, r13)
            r5[r2] = r0
            int r2 = r2 + 1
            goto L8f
        L9d:
            long r0 = r9.LIZJ
            android.os.PerformanceHintManager$Session r0 = r7.createHintSession(r5, r0)
            r4.LIZ = r0
        La5:
            android.os.PerformanceHintManager$Session r2 = r4.LIZ
            if (r2 == 0) goto Lad
            long r0 = (long) r8
            r2.updateTargetWorkDuration(r0)
        Lad:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1276330jD2.LIZIZ(int, android.content.Context):void");
    }
}
