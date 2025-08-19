package X;

import android.app.Fragment;
import androidx.collection.RenamedSparseArrayCompat;

/* renamed from: X.1Drf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public final class FragmentC2273281Drf extends Fragment {
    public final RenamedSparseArrayCompat<C2273291Drg> a = new RenamedSparseArrayCompat<>();

    /* JADX WARN: Removed duplicated region for block: B:11:0x0057  */
    @Override // android.app.Fragment
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onRequestPermissionsResult(int r11, java.lang.String[] r12, int[] r13) {
        /*
            r10 = this;
            r2 = 102612(0x190d4, float:1.4379E-40)
            r6 = r10
            boolean r0 = com.bytedance.helios.statichook.api.HeliosOptimize.shouldSkip(r2, r6)
            if (r0 != 0) goto L57
            r0 = 3
            java.lang.Object[] r7 = new java.lang.Object[r0]
            java.lang.Integer r0 = java.lang.Integer.valueOf(r11)
            r1 = 0
            r7[r1] = r0
            r0 = 1
            r7[r0] = r12
            r0 = 2
            r7[r0] = r13
            boolean r0 = com.bytedance.helios.statichook.api.HeliosOptimize.shouldSkip(r2, r6, r7)
            if (r0 != 0) goto L57
            com.bytedance.helios.statichook.api.HeliosApiHook r2 = new com.bytedance.helios.statichook.api.HeliosApiHook
            r2.<init>()
            com.bytedance.helios.statichook.api.ExtraInfo r9 = new com.bytedance.helios.statichook.api.ExtraInfo
            java.lang.String r0 = "(I[Ljava/lang/String;[I)V"
            r9.<init>(r1, r0)
            r0 = -1742197160(0xffffffff98282e58, float:-2.1736889E-24)
            r9.setHashTokenValue(r0)
            r9.psm = r1
            r3 = 102612(0x190d4, float:1.4379E-40)
            java.lang.String r4 = "android/app/Fragment"
            java.lang.String r5 = "onRequestPermissionsResult"
            java.lang.String r8 = "void"
            com.bytedance.helios.statichook.api.Result r0 = r2.preInvoke(r3, r4, r5, r6, r7, r8, r9)
            boolean r0 = r0.isIntercept()
            if (r0 == 0) goto L57
        L47:
            androidx.collection.RenamedSparseArrayCompat<X.1Drg> r0 = r6.a
            java.lang.Object r2 = r0.get(r11)
            X.1Drg r2 = (X.C2273291Drg) r2
            androidx.collection.RenamedSparseArrayCompat<X.1Drg> r0 = r6.a
            r0.remove(r11)
            if (r2 == 0) goto L96
            goto L5b
        L57:
            super.onRequestPermissionsResult(r11, r12, r13)
            goto L47
        L5b:
            android.app.Activity r0 = r6.getActivity()     // Catch: java.lang.Exception -> L87
            boolean r0 = X.C197309121o.LJI(r0, r12, r13)     // Catch: java.lang.Exception -> L87
            if (r0 == 0) goto L6d
            X.1Dri r1 = r2.LIZJ     // Catch: java.lang.Exception -> L87
            java.lang.String[] r0 = r2.LIZ     // Catch: java.lang.Exception -> L87
            r1.LIZJ(r0)     // Catch: java.lang.Exception -> L87
            return
        L6d:
            android.app.Activity r0 = r6.getActivity()     // Catch: java.lang.Exception -> L87
            boolean r0 = X.C197309121o.LJFF(r0, r12)     // Catch: java.lang.Exception -> L87
            if (r0 == 0) goto L7f
            X.1Dri r1 = r2.LIZJ     // Catch: java.lang.Exception -> L87
            java.lang.String[] r0 = r2.LIZ     // Catch: java.lang.Exception -> L87
            r1.LIZLLL(r0)     // Catch: java.lang.Exception -> L87
            return
        L7f:
            X.1Dri r1 = r2.LIZJ     // Catch: java.lang.Exception -> L87
            java.lang.String[] r0 = r2.LIZ     // Catch: java.lang.Exception -> L87
            r1.LIZ(r0)     // Catch: java.lang.Exception -> L87
            return
        L87:
            r4 = move-exception
            java.lang.String r3 = "c.b.a.l.bro1.j.per9.jsb20"
            java.lang.String r2 = "oreper4res"
            java.lang.String r1 = "java/lang/Exception"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r4)
        L96:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.FragmentC2273281Drf.onRequestPermissionsResult(int, java.lang.String[], int[]):void");
    }
}
