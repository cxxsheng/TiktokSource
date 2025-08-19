package X;

import java.util.Arrays;
import java.util.List;

/* renamed from: X.0H69, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0H69 implements C0HA0 {
    @Override // X.C0HA0
    public final List<String> LIZ() {
        return Arrays.asList("com.asus.launcher", "com.lge.launcher", "com.lge.launcher2", "com.lge.launcher3");
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0096  */
    @Override // X.C0HA0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZIZ(android.content.ComponentName r23, int r24, android.content.Context r25) throws com.ss.android.newmedia.redbadge.RedBadgerException {
        /*
            r22 = this;
            r1 = r25
            r3 = r24
            if (r1 == 0) goto Lca
            r8 = r23
            if (r8 == 0) goto Lca
            r12 = 0
            if (r3 >= 0) goto Le
            r3 = 0
        Le:
            android.content.Intent r0 = new android.content.Intent
            java.lang.String r2 = "android.intent.action.BADGE_COUNT_UPDATE"
            r0.<init>(r2)
            java.lang.String r2 = "badge_count"
            r0.putExtra(r2, r3)
            r3 = 101322(0x18bca, float:1.41982E-40)
            boolean r2 = com.bytedance.helios.statichook.api.HeliosOptimize.shouldSkip(r3, r8)
            if (r2 != 0) goto L96
            java.lang.Object[] r9 = new java.lang.Object[r12]
            boolean r2 = com.bytedance.helios.statichook.api.HeliosOptimize.shouldSkip(r3, r8, r9)
            if (r2 != 0) goto L96
            com.bytedance.helios.statichook.api.HeliosApiHook r4 = new com.bytedance.helios.statichook.api.HeliosApiHook
            r4.<init>()
            com.bytedance.helios.statichook.api.ExtraInfo r11 = new com.bytedance.helios.statichook.api.ExtraInfo
            java.lang.String r2 = "()Ljava/lang/String;"
            r11.<init>(r12, r2)
            r2 = -1626906449(0xffffffff9f0760af, float:-2.8667337E-20)
            r11.setHashTokenValue(r2)
            r2 = 1
            r11.psm = r2
            r5 = 101322(0x18bca, float:1.41982E-40)
            java.lang.String r6 = "android/content/ComponentName"
            java.lang.String r7 = "getPackageName"
            java.lang.String r10 = "java.lang.String"
            com.bytedance.helios.statichook.api.Result r3 = r4.preInvoke(r5, r6, r7, r8, r9, r10, r11)
            boolean r2 = r3.isIntercept()
            if (r2 == 0) goto L7e
            java.lang.String r6 = "android/content/ComponentName"
            java.lang.String r7 = "getPackageName"
            java.lang.Object r10 = r3.getReturnValue()
            r4.postInvoke(r5, r6, r7, r8, r9, r10, r11, r12)
            java.lang.Object r2 = r3.getReturnValue()
            java.lang.String r2 = (java.lang.String) r2
        L64:
            java.lang.String r3 = "badge_count_package_name"
            r0.putExtra(r3, r2)
            java.lang.String r3 = "badge_count_class_name"
            java.lang.String r2 = r8.getClassName()
            r0.putExtra(r3, r2)
            java.lang.String r2 = "badge_vip_count"
            r0.putExtra(r2, r12)
            boolean r2 = X.C0H6E.LIZ(r1, r0)
            if (r2 == 0) goto Lb9
            goto L9b
        L7e:
            java.lang.String r2 = r8.getPackageName()
            java.lang.String r15 = "android/content/ComponentName"
            java.lang.String r16 = "getPackageName"
            r21 = 1
            r13 = r4
            r14 = r5
            r17 = r8
            r18 = r9
            r19 = r2
            r20 = r11
            r13.postInvoke(r14, r15, r16, r17, r18, r19, r20, r21)
            goto L64
        L96:
            java.lang.String r2 = r8.getPackageName()
            goto L64
        L9b:
            r1.sendBroadcast(r0)     // Catch: java.lang.Throwable -> L9f
            goto Lb8
        L9f:
            r4 = move-exception
            java.lang.String r3 = "java/lang/Throwable"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.s.a.new3.redbadge.im.AsusHomeBadger"
            java.lang.String r0 = "executeBadge"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r4)
            com.ss.android.newmedia.redbadge.RedBadgerException r1 = new com.ss.android.newmedia.redbadge.RedBadgerException
            java.lang.String r0 = r4.getMessage()
            r1.<init>(r0)
            throw r1
        Lb8:
            return
        Lb9:
            com.ss.android.newmedia.redbadge.RedBadgerException r2 = new com.ss.android.newmedia.redbadge.RedBadgerException
            java.lang.String r1 = "unable to resolve intent: "
            java.lang.String r0 = r0.toString()
            java.lang.String r0 = O.O.C(r1, r0)
            r2.<init>(r0)
            throw r2
        Lca:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0H69.LIZIZ(android.content.ComponentName, int, android.content.Context):void");
    }
}
