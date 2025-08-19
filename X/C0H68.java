package X;

import java.util.Arrays;
import java.util.List;

/* renamed from: X.0H68, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0H68 implements C0HA0 {
    @Override // X.C0HA0
    public final List<String> LIZ() {
        return Arrays.asList("com.anddoes.launcher");
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0090  */
    @Override // X.C0HA0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZIZ(android.content.ComponentName r16, int r17, android.content.Context r18) throws com.ss.android.newmedia.redbadge.RedBadgerException {
        /*
            r15 = this;
            r2 = r17
            r1 = r18
            if (r1 == 0) goto Lc4
            r10 = r16
            if (r10 == 0) goto Lc4
            r5 = 0
            if (r2 >= 0) goto Le
            r2 = 0
        Le:
            android.content.Intent r0 = new android.content.Intent
            java.lang.String r3 = "com.anddoes.launcher.COUNTER_CHANGED"
            r0.<init>(r3)
            r4 = 101322(0x18bca, float:1.41982E-40)
            boolean r3 = com.bytedance.helios.statichook.api.HeliosOptimize.shouldSkip(r4, r10)
            if (r3 != 0) goto L90
            java.lang.Object[] r11 = new java.lang.Object[r5]
            boolean r3 = com.bytedance.helios.statichook.api.HeliosOptimize.shouldSkip(r4, r10, r11)
            if (r3 != 0) goto L90
            com.bytedance.helios.statichook.api.HeliosApiHook r6 = new com.bytedance.helios.statichook.api.HeliosApiHook
            r6.<init>()
            com.bytedance.helios.statichook.api.ExtraInfo r13 = new com.bytedance.helios.statichook.api.ExtraInfo
            java.lang.String r3 = "()Ljava/lang/String;"
            r13.<init>(r5, r3)
            r3 = 1088124161(0x40db7501, float:6.8580327)
            r13.setHashTokenValue(r3)
            r3 = 1
            r13.psm = r3
            r7 = 101322(0x18bca, float:1.41982E-40)
            java.lang.String r8 = "android/content/ComponentName"
            java.lang.String r9 = "getPackageName"
            java.lang.String r12 = "java.lang.String"
            com.bytedance.helios.statichook.api.Result r4 = r6.preInvoke(r7, r8, r9, r10, r11, r12, r13)
            boolean r3 = r4.isIntercept()
            if (r3 == 0) goto L83
            java.lang.String r8 = "android/content/ComponentName"
            java.lang.String r9 = "getPackageName"
            java.lang.Object r12 = r4.getReturnValue()
            r14 = 0
            r6.postInvoke(r7, r8, r9, r10, r11, r12, r13, r14)
            java.lang.Object r12 = r4.getReturnValue()
            java.lang.String r12 = (java.lang.String) r12
        L60:
            java.lang.String r3 = "package"
            r0.putExtra(r3, r12)
            java.lang.String r3 = "count"
            r0.putExtra(r3, r2)
            java.lang.String r3 = "badgecount"
            r0.putExtra(r3, r2)
            java.lang.String r3 = "class"
            java.lang.String r2 = r10.getClassName()
            r0.putExtra(r3, r2)
            r1.sendBroadcast(r0)
            boolean r2 = X.C0H6E.LIZ(r1, r0)
            if (r2 == 0) goto Lb3
            goto L95
        L83:
            java.lang.String r12 = r10.getPackageName()
            java.lang.String r8 = "android/content/ComponentName"
            java.lang.String r9 = "getPackageName"
            r14 = 1
            r6.postInvoke(r7, r8, r9, r10, r11, r12, r13, r14)
            goto L60
        L90:
            java.lang.String r12 = r10.getPackageName()
            goto L60
        L95:
            r1.sendBroadcast(r0)     // Catch: java.lang.Throwable -> L99
            goto Lb2
        L99:
            r4 = move-exception
            java.lang.String r3 = "java/lang/Throwable"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.s.a.new3.redbadge.im.ApexHomeBadger"
            java.lang.String r0 = "executeBadge"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r4)
            com.ss.android.newmedia.redbadge.RedBadgerException r1 = new com.ss.android.newmedia.redbadge.RedBadgerException
            java.lang.String r0 = r4.getMessage()
            r1.<init>(r0)
            throw r1
        Lb2:
            return
        Lb3:
            com.ss.android.newmedia.redbadge.RedBadgerException r2 = new com.ss.android.newmedia.redbadge.RedBadgerException
            java.lang.String r1 = "unable to resolve intent: "
            java.lang.String r0 = r0.toString()
            java.lang.String r0 = O.O.C(r1, r0)
            r2.<init>(r0)
            throw r2
        Lc4:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0H68.LIZIZ(android.content.ComponentName, int, android.content.Context):void");
    }
}
