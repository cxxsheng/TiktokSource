package X;

import java.util.Arrays;
import java.util.List;

/* renamed from: X.0H63, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0H63 implements C0HA0 {
    @Override // X.C0HA0
    public final List<String> LIZ() {
        return Arrays.asList("com.teslacoilsw.launcher");
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0085  */
    @Override // X.C0HA0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZIZ(android.content.ComponentName r14, int r15, android.content.Context r16) throws com.ss.android.newmedia.redbadge.RedBadgerException {
        /*
            r13 = this;
            if (r16 == 0) goto Lb1
            r8 = r14
            if (r8 == 0) goto Lb1
            r3 = 0
            if (r15 >= 0) goto L9
            r15 = 0
        L9:
            android.content.ContentValues r0 = new android.content.ContentValues
            r0.<init>()
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            r2 = 101322(0x18bca, float:1.41982E-40)
            boolean r1 = com.bytedance.helios.statichook.api.HeliosOptimize.shouldSkip(r2, r8)
            if (r1 != 0) goto L85
            java.lang.Object[] r9 = new java.lang.Object[r3]
            boolean r1 = com.bytedance.helios.statichook.api.HeliosOptimize.shouldSkip(r2, r8, r9)
            if (r1 != 0) goto L85
            com.bytedance.helios.statichook.api.HeliosApiHook r4 = new com.bytedance.helios.statichook.api.HeliosApiHook
            r4.<init>()
            com.bytedance.helios.statichook.api.ExtraInfo r11 = new com.bytedance.helios.statichook.api.ExtraInfo
            java.lang.String r1 = "()Ljava/lang/String;"
            r11.<init>(r3, r1)
            r1 = -321153141(0xffffffffecdb978b, float:-2.1237632E27)
            r11.setHashTokenValue(r1)
            r1 = 1
            r11.psm = r1
            r5 = 101322(0x18bca, float:1.41982E-40)
            java.lang.String r6 = "android/content/ComponentName"
            java.lang.String r7 = "getPackageName"
            java.lang.String r10 = "java.lang.String"
            com.bytedance.helios.statichook.api.Result r2 = r4.preInvoke(r5, r6, r7, r8, r9, r10, r11)
            boolean r1 = r2.isIntercept()
            if (r1 == 0) goto L78
            java.lang.String r6 = "android/content/ComponentName"
            java.lang.String r7 = "getPackageName"
            java.lang.Object r10 = r2.getReturnValue()
            r12 = 0
            r4.postInvoke(r5, r6, r7, r8, r9, r10, r11, r12)
            java.lang.Object r10 = r2.getReturnValue()
            java.lang.String r10 = (java.lang.String) r10
        L5e:
            java.lang.String r2 = "/"
            java.lang.String r1 = r8.getClassName()
            java.lang.String r2 = O.O.C(r10, r2, r1)
            java.lang.String r1 = "tag"
            r0.put(r1, r2)
            java.lang.String r2 = "count"
            java.lang.Integer r1 = java.lang.Integer.valueOf(r15)
            r0.put(r2, r1)
            goto L8a
        L78:
            java.lang.String r10 = r8.getPackageName()
            java.lang.String r6 = "android/content/ComponentName"
            java.lang.String r7 = "getPackageName"
            r12 = 1
            r4.postInvoke(r5, r6, r7, r8, r9, r10, r11, r12)
            goto L5e
        L85:
            java.lang.String r10 = r8.getPackageName()
            goto L5e
        L8a:
            android.content.ContentResolver r2 = r16.getContentResolver()     // Catch: java.lang.Throwable -> L98
            java.lang.String r1 = "content://com.teslacoilsw.notifier/unread_count"
            android.net.Uri r1 = android.net.Uri.parse(r1)     // Catch: java.lang.Throwable -> L98
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_insert_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_insert(r2, r1, r0)     // Catch: java.lang.Throwable -> L98
            return
        L98:
            r4 = move-exception
            java.lang.String r3 = "java/lang/Throwable"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.s.a.new3.redbadge.im.NovaHomeBadger"
            java.lang.String r0 = "executeBadge"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r4)
            com.ss.android.newmedia.redbadge.RedBadgerException r1 = new com.ss.android.newmedia.redbadge.RedBadgerException
            java.lang.String r0 = r4.getMessage()
            r1.<init>(r0)
            throw r1
        Lb1:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0H63.LIZIZ(android.content.ComponentName, int, android.content.Context):void");
    }
}
