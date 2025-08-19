package X;

import java.util.ArrayList;
import java.util.List;

/* renamed from: X.0H67, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0H67 implements C0HA0 {
    @Override // X.C0HA0
    public final List<String> LIZ() {
        return new ArrayList(0);
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0086  */
    @Override // X.C0HA0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZIZ(android.content.ComponentName r15, int r16, android.content.Context r17) throws com.ss.android.newmedia.redbadge.RedBadgerException {
        /*
            r14 = this;
            r3 = r16
            r1 = r17
            if (r1 == 0) goto Lba
            r9 = r15
            if (r9 == 0) goto Lba
            r4 = 0
            if (r3 >= 0) goto Ld
            r3 = 0
        Ld:
            android.content.Intent r0 = new android.content.Intent
            java.lang.String r2 = "android.intent.action.BADGE_COUNT_UPDATE"
            r0.<init>(r2)
            java.lang.String r2 = "badge_count"
            r0.putExtra(r2, r3)
            r3 = 101322(0x18bca, float:1.41982E-40)
            boolean r2 = com.bytedance.helios.statichook.api.HeliosOptimize.shouldSkip(r3, r9)
            if (r2 != 0) goto L86
            java.lang.Object[] r10 = new java.lang.Object[r4]
            boolean r2 = com.bytedance.helios.statichook.api.HeliosOptimize.shouldSkip(r3, r9, r10)
            if (r2 != 0) goto L86
            com.bytedance.helios.statichook.api.HeliosApiHook r5 = new com.bytedance.helios.statichook.api.HeliosApiHook
            r5.<init>()
            com.bytedance.helios.statichook.api.ExtraInfo r12 = new com.bytedance.helios.statichook.api.ExtraInfo
            java.lang.String r2 = "()Ljava/lang/String;"
            r12.<init>(r4, r2)
            r2 = 1031571241(0x3d7c8729, float:0.061652336)
            r12.setHashTokenValue(r2)
            r2 = 1
            r12.psm = r2
            r6 = 101322(0x18bca, float:1.41982E-40)
            java.lang.String r7 = "android/content/ComponentName"
            java.lang.String r8 = "getPackageName"
            java.lang.String r11 = "java.lang.String"
            com.bytedance.helios.statichook.api.Result r3 = r5.preInvoke(r6, r7, r8, r9, r10, r11, r12)
            boolean r2 = r3.isIntercept()
            if (r2 == 0) goto L79
            java.lang.String r7 = "android/content/ComponentName"
            java.lang.String r8 = "getPackageName"
            java.lang.Object r11 = r3.getReturnValue()
            r13 = 0
            r5.postInvoke(r6, r7, r8, r9, r10, r11, r12, r13)
            java.lang.Object r11 = r3.getReturnValue()
            java.lang.String r11 = (java.lang.String) r11
        L64:
            java.lang.String r2 = "badge_count_package_name"
            r0.putExtra(r2, r11)
            java.lang.String r3 = "badge_count_class_name"
            java.lang.String r2 = r9.getClassName()
            r0.putExtra(r3, r2)
            boolean r2 = X.C0H6E.LIZ(r1, r0)
            if (r2 == 0) goto La9
            goto L8b
        L79:
            java.lang.String r11 = r9.getPackageName()
            java.lang.String r7 = "android/content/ComponentName"
            java.lang.String r8 = "getPackageName"
            r13 = 1
            r5.postInvoke(r6, r7, r8, r9, r10, r11, r12, r13)
            goto L64
        L86:
            java.lang.String r11 = r9.getPackageName()
            goto L64
        L8b:
            r1.sendBroadcast(r0)     // Catch: java.lang.Throwable -> L8f
            goto La8
        L8f:
            r4 = move-exception
            java.lang.String r3 = "java/lang/Throwable"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.s.a.new3.redbadge.im.DefaultBadger"
            java.lang.String r0 = "executeBadge"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r4)
            com.ss.android.newmedia.redbadge.RedBadgerException r1 = new com.ss.android.newmedia.redbadge.RedBadgerException
            java.lang.String r0 = r4.getMessage()
            r1.<init>(r0)
            throw r1
        La8:
            return
        La9:
            com.ss.android.newmedia.redbadge.RedBadgerException r2 = new com.ss.android.newmedia.redbadge.RedBadgerException
            java.lang.String r1 = "unable to resolve intent: "
            java.lang.String r0 = r0.toString()
            java.lang.String r0 = O.O.C(r1, r0)
            r2.<init>(r0)
            throw r2
        Lba:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0H67.LIZIZ(android.content.ComponentName, int, android.content.Context):void");
    }
}
