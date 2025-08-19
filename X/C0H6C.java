package X;

import java.util.Arrays;
import java.util.List;

/* renamed from: X.0H6C, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0H6C implements C0HA0 {
    @Override // X.C0HA0
    public final List<String> LIZ() {
        return Arrays.asList("com.smartisanos.launcher", "com.smartisanos.home");
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x008f  */
    @Override // X.C0HA0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZIZ(android.content.ComponentName r16, int r17, android.content.Context r18) throws com.ss.android.newmedia.redbadge.RedBadgerException {
        /*
            r15 = this;
            r1 = r17
            r2 = r18
            if (r2 == 0) goto Le5
            r10 = r16
            if (r10 == 0) goto Le5
            r5 = 0
            if (r1 >= 0) goto Le
            r1 = 0
        Le:
            android.content.Intent r0 = new android.content.Intent
            java.lang.String r3 = "com.smartisanos.launcher.new_message"
            r0.<init>(r3)
            r4 = 101322(0x18bca, float:1.41982E-40)
            boolean r3 = com.bytedance.helios.statichook.api.HeliosOptimize.shouldSkip(r4, r10)
            if (r3 != 0) goto L8f
            java.lang.Object[] r11 = new java.lang.Object[r5]
            boolean r3 = com.bytedance.helios.statichook.api.HeliosOptimize.shouldSkip(r4, r10, r11)
            if (r3 != 0) goto L8f
            com.bytedance.helios.statichook.api.HeliosApiHook r6 = new com.bytedance.helios.statichook.api.HeliosApiHook
            r6.<init>()
            com.bytedance.helios.statichook.api.ExtraInfo r13 = new com.bytedance.helios.statichook.api.ExtraInfo
            java.lang.String r3 = "()Ljava/lang/String;"
            r13.<init>(r5, r3)
            r3 = 2000275591(0x7739c887, float:3.7681332E33)
            r13.setHashTokenValue(r3)
            r3 = 1
            r13.psm = r3
            r7 = 101322(0x18bca, float:1.41982E-40)
            java.lang.String r8 = "android/content/ComponentName"
            java.lang.String r9 = "getPackageName"
            java.lang.String r12 = "java.lang.String"
            com.bytedance.helios.statichook.api.Result r4 = r6.preInvoke(r7, r8, r9, r10, r11, r12, r13)
            boolean r3 = r4.isIntercept()
            if (r3 == 0) goto L82
            java.lang.String r8 = "android/content/ComponentName"
            java.lang.String r9 = "getPackageName"
            java.lang.Object r12 = r4.getReturnValue()
            r14 = 0
            r6.postInvoke(r7, r8, r9, r10, r11, r12, r13, r14)
            java.lang.Object r12 = r4.getReturnValue()
            java.lang.String r12 = (java.lang.String) r12
        L60:
            java.lang.String r3 = "extra_packagename"
            r0.putExtra(r3, r12)
            java.lang.String r4 = "extra_componentname"
            java.lang.String r3 = r10.getClassName()
            r0.putExtra(r4, r3)
            java.lang.String r3 = "extra_message_count"
            r0.putExtra(r3, r1)
            boolean r3 = X.C0H6E.LIZ(r2, r0)
            java.lang.String r9 = "1"
            java.lang.String r8 = "java/lang/Throwable"
            java.lang.String r7 = "executeBadge"
            java.lang.String r6 = "c.s.a.new3.redbadge.im.SmartisanHomeBadger"
            if (r3 == 0) goto Laa
            goto L94
        L82:
            java.lang.String r12 = r10.getPackageName()
            java.lang.String r8 = "android/content/ComponentName"
            java.lang.String r9 = "getPackageName"
            r14 = 1
            r6.postInvoke(r7, r8, r9, r10, r11, r12, r13, r14)
            goto L60
        L8f:
            java.lang.String r12 = r10.getPackageName()
            goto L60
        L94:
            r2.sendBroadcast(r0)     // Catch: java.lang.Throwable -> L98
            goto La9
        L98:
            r0 = move-exception
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, r6, r7, r8, r9)
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r0)
            com.ss.android.newmedia.redbadge.RedBadgerException r1 = new com.ss.android.newmedia.redbadge.RedBadgerException
            java.lang.String r0 = r0.getMessage()
            r1.<init>(r0)
            throw r1
        La9:
            return
        Laa:
            android.os.Bundle r5 = new android.os.Bundle
            r5.<init>()
            java.lang.String r3 = "badge_num"
            r5.putInt(r3, r1)
            android.content.ContentResolver r4 = r2.getContentResolver()     // Catch: java.lang.Throwable -> Lc6
            java.lang.String r1 = "content://com.smartisanos.launcher.badge"
            android.net.Uri r3 = android.net.Uri.parse(r1)     // Catch: java.lang.Throwable -> Lc6
            java.lang.String r2 = "updateMessageBadge"
            r1 = 0
            com.GlobalProxyLancet.com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_call(r4, r3, r2, r1, r5)     // Catch: java.lang.Throwable -> Lc6
            return
        Lc6:
            r1 = move-exception
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r1, r6, r7, r8, r9)
            com.ss.android.newmedia.redbadge.RedBadgerException r3 = new com.ss.android.newmedia.redbadge.RedBadgerException
            java.lang.StringBuilder r2 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r1 = "unable to resolve intent: "
            r2.append(r1)
            java.lang.String r0 = r0.toString()
            r2.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r2)
            r3.<init>(r0)
            throw r3
        Le5:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0H6C.LIZIZ(android.content.ComponentName, int, android.content.Context):void");
    }
}
