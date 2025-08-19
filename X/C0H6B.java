package X;

import java.util.Arrays;
import java.util.List;

/* renamed from: X.0H6B, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0H6B implements C0HA0 {
    @Override // X.C0HA0
    public final List<String> LIZ() {
        return Arrays.asList("com.htc.launcher");
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x00aa  */
    @Override // X.C0HA0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZIZ(android.content.ComponentName r17, int r18, android.content.Context r19) throws com.ss.android.newmedia.redbadge.RedBadgerException {
        /*
            r16 = this;
            r2 = r19
            r3 = r18
            if (r2 == 0) goto Lcf
            r11 = r17
            if (r11 == 0) goto Lcf
            r6 = 0
            if (r3 >= 0) goto Le
            r3 = 0
        Le:
            android.content.Intent r1 = new android.content.Intent
            java.lang.String r0 = "com.htc.launcher.action.SET_NOTIFICATION"
            r1.<init>(r0)
            java.lang.String r4 = "com.htc.launcher.extra.COMPONENT"
            java.lang.String r0 = r11.flattenToShortString()
            r1.putExtra(r4, r0)
            java.lang.String r0 = "com.htc.launcher.extra.COUNT"
            r1.putExtra(r0, r3)
            android.content.Intent r0 = new android.content.Intent
            java.lang.String r4 = "com.htc.launcher.action.UPDATE_SHORTCUT"
            r0.<init>(r4)
            r5 = 101322(0x18bca, float:1.41982E-40)
            boolean r4 = com.bytedance.helios.statichook.api.HeliosOptimize.shouldSkip(r5, r11)
            if (r4 != 0) goto Laa
            java.lang.Object[] r12 = new java.lang.Object[r6]
            boolean r4 = com.bytedance.helios.statichook.api.HeliosOptimize.shouldSkip(r5, r11, r12)
            if (r4 != 0) goto Laa
            com.bytedance.helios.statichook.api.HeliosApiHook r7 = new com.bytedance.helios.statichook.api.HeliosApiHook
            r7.<init>()
            com.bytedance.helios.statichook.api.ExtraInfo r14 = new com.bytedance.helios.statichook.api.ExtraInfo
            java.lang.String r4 = "()Ljava/lang/String;"
            r14.<init>(r6, r4)
            r4 = 818843062(0x30ce8db6, float:1.5028749E-9)
            r14.setHashTokenValue(r4)
            r4 = 1
            r14.psm = r4
            r8 = 101322(0x18bca, float:1.41982E-40)
            java.lang.String r9 = "android/content/ComponentName"
            java.lang.String r10 = "getPackageName"
            java.lang.String r13 = "java.lang.String"
            com.bytedance.helios.statichook.api.Result r5 = r7.preInvoke(r8, r9, r10, r11, r12, r13, r14)
            boolean r4 = r5.isIntercept()
            if (r4 == 0) goto L9d
            java.lang.String r9 = "android/content/ComponentName"
            java.lang.String r10 = "getPackageName"
            java.lang.Object r13 = r5.getReturnValue()
            r15 = 0
            r7.postInvoke(r8, r9, r10, r11, r12, r13, r14, r15)
            java.lang.Object r13 = r5.getReturnValue()
            java.lang.String r13 = (java.lang.String) r13
        L75:
            java.lang.String r4 = "packagename"
            r0.putExtra(r4, r13)
            java.lang.String r4 = "count"
            r0.putExtra(r4, r3)
            boolean r3 = X.C0H6E.LIZ(r2, r1)
            if (r3 != 0) goto Laf
            boolean r3 = X.C0H6E.LIZ(r2, r0)
            if (r3 != 0) goto Laf
            com.ss.android.newmedia.redbadge.RedBadgerException r2 = new com.ss.android.newmedia.redbadge.RedBadgerException
            java.lang.String r1 = "unable to resolve intent: "
            java.lang.String r0 = r0.toString()
            java.lang.String r0 = O.O.C(r1, r0)
            r2.<init>(r0)
            throw r2
        L9d:
            java.lang.String r13 = r11.getPackageName()
            java.lang.String r9 = "android/content/ComponentName"
            java.lang.String r10 = "getPackageName"
            r15 = 1
            r7.postInvoke(r8, r9, r10, r11, r12, r13, r14, r15)
            goto L75
        Laa:
            java.lang.String r13 = r11.getPackageName()
            goto L75
        Laf:
            r2.sendBroadcast(r1)     // Catch: java.lang.Throwable -> Lb6
            r2.sendBroadcast(r0)     // Catch: java.lang.Throwable -> Lb6
            return
        Lb6:
            r4 = move-exception
            java.lang.String r3 = "java/lang/Throwable"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.s.a.new3.redbadge.im.NewHtcHomeBadger"
            java.lang.String r0 = "executeBadge"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r4)
            com.ss.android.newmedia.redbadge.RedBadgerException r1 = new com.ss.android.newmedia.redbadge.RedBadgerException
            java.lang.String r0 = r4.getMessage()
            r1.<init>(r0)
            throw r1
        Lcf:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0H6B.LIZIZ(android.content.ComponentName, int, android.content.Context):void");
    }
}
