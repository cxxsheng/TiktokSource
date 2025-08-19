package X;

import com.bytedance.android.shopping.store.tabkit.events.SecurityMonitorEvent;

/* renamed from: X.0Neu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C603450Neu {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZIZ(C603710NfK c603710NfK, String str, String str2) {
        String strLIZ;
        SecurityMonitorEvent securityMonitorEvent = new SecurityMonitorEvent();
        securityMonitorEvent.setRuleType(str2);
        securityMonitorEvent.setVerifyMode(c603710NfK.LIZJ());
        securityMonitorEvent.setVersion(c603710NfK.LIZLLL());
        if (str != null) {
            strLIZ = C603600Nf9.LIZ(str);
        } else {
            strLIZ = null;
        }
        securityMonitorEvent.setUrl(strLIZ);
        securityMonitorEvent.post(null, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0022  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static int LIZ(java.lang.Integer r11, java.lang.String r12, java.util.List r13) {
        /*
            r7 = 1
            if (r11 == 0) goto L51
            int r0 = r11.intValue()
            if (r0 == 0) goto L51
            r6 = 2
            r5 = 0
            if (r12 == 0) goto L44
            android.net.Uri r10 = X.C603600Nf9.LIZIZ(r12)
            if (r10 == 0) goto L44
            java.lang.String r1 = r10.getScheme()
            r8 = 0
            if (r1 == 0) goto L52
            java.lang.String r0 = "http"
            boolean r0 = kotlin.text.StringsKt.startsWith$default(r1, r0, r8, r6, r5)
            if (r0 != r7) goto L52
        L22:
            java.lang.String r3 = r10.getHost()
            if (r3 == 0) goto L44
            if (r13 == 0) goto L44
            java.util.Iterator r2 = r13.iterator()
        L2e:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto L42
            java.lang.Object r1 = r2.next()
            r0 = r1
            java.lang.String r0 = (java.lang.String) r0
            boolean r0 = kotlin.text.StringsKt.endsWith$default(r3, r0, r8, r6, r5)
            if (r0 == 0) goto L2e
            r5 = r1
        L42:
            java.lang.String r5 = (java.lang.String) r5
        L44:
            boolean r0 = X.C337620D5h.LIZJ(r5)
            if (r0 != 0) goto L51
            int r0 = r11.intValue()
            if (r0 != r6) goto L9a
            r7 = 3
        L51:
            return r7
        L52:
            java.lang.Boolean r9 = java.lang.Boolean.TRUE
            boolean r0 = com.bytedance.android.ec.ab.opt.OptSettingManager.autoAnalysisChangedConfig()     // Catch: java.lang.Throwable -> L85
            java.lang.String r2 = "ec_tabkit_security_scheme_check"
            if (r0 == 0) goto L72
            com.bytedance.dataplatform.config.Setting r0 = com.bytedance.dataplatform.config.Setting.INSTANCE     // Catch: java.lang.Throwable -> L85
            java.lang.Class<java.lang.Boolean> r1 = java.lang.Boolean.class
            boolean r0 = r0.isSticky()     // Catch: java.lang.Throwable -> L85
            java.lang.Object r0 = com.bytedance.dataplatform.config.ExperimentEntityUtiilKt.setting(r2, r1, r9, r0)     // Catch: java.lang.Throwable -> L85
            if (r0 != 0) goto L6d
            kotlin.jvm.internal.Intrinsics.throwNpe()     // Catch: java.lang.Throwable -> L85
        L6d:
            java.lang.Object r9 = com.bytedance.android.ec.ab.opt.OptSettingManager.getShopSetting(r2, r0, r9)     // Catch: java.lang.Throwable -> L85
            goto L91
        L72:
            com.bytedance.dataplatform.config.Setting r0 = com.bytedance.dataplatform.config.Setting.INSTANCE     // Catch: java.lang.Throwable -> L85
            java.lang.Class<java.lang.Boolean> r1 = java.lang.Boolean.class
            boolean r0 = r0.isSticky()     // Catch: java.lang.Throwable -> L85
            java.lang.Object r0 = com.bytedance.dataplatform.config.ExperimentEntityUtiilKt.setting(r2, r1, r9, r0)     // Catch: java.lang.Throwable -> L85
            if (r0 != 0) goto L83
            kotlin.jvm.internal.Intrinsics.throwNpe()     // Catch: java.lang.Throwable -> L85
        L83:
            r9 = r0
            goto L91
        L85:
            r4 = move-exception
            java.lang.String r3 = "java/lang/Throwable"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.b.a.sh.sto.tab1.ab.tab43"
            java.lang.String r0 = "getEC_TABKIT_SECURITY_SCHEME_CHECK"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
        L91:
            java.lang.Boolean r9 = (java.lang.Boolean) r9
            boolean r0 = r9.booleanValue()
            if (r0 != 0) goto L44
            goto L22
        L9a:
            r7 = 2
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C603450Neu.LIZ(java.lang.Integer, java.lang.String, java.util.List):int");
    }
}
