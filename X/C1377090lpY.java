package X;

import android.os.Bundle;
import com.ss.android.ugc.aweme.commercialize.model.LinkData;

/* renamed from: X.0lpY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1377090lpY extends AbstractC1377070lpW {
    public String LJ;
    public String LJFF;
    public String LJI;

    @Override // X.AbstractC1377070lpW
    public final void LIZIZ() {
        String str;
        String string;
        LinkData linkData = this.LIZLLL;
        String string2 = null;
        if (linkData != null) {
            str = linkData.webUrl;
        } else {
            str = null;
        }
        this.LJ = str;
        Bundle bundle = this.LIZIZ;
        if (bundle != null) {
            string = bundle.getString("log_extra");
        } else {
            string = null;
        }
        this.LJFF = string;
        Bundle bundle2 = this.LIZIZ;
        if (bundle2 != null) {
            string2 = bundle2.getString("aweme_id");
        }
        this.LJI = string2;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0044 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0045  */
    @Override // X.AbstractC1377070lpW
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZ() throws org.json.JSONException {
        /*
            r12 = this;
            java.lang.String r0 = r12.LJ
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            if (r0 == 0) goto L9
            return
        L9:
            r5 = 0
            com.google.gson.Gson r2 = new com.google.gson.Gson     // Catch: java.lang.Exception -> L30
            r2.<init>()     // Catch: java.lang.Exception -> L30
            java.lang.String r1 = r12.LJ     // Catch: java.lang.Exception -> L30
            X.0lpZ r0 = new X.0lpZ     // Catch: java.lang.Exception -> L30
            r0.<init>()     // Catch: java.lang.Exception -> L30
            java.lang.reflect.Type r0 = r0.getType()     // Catch: java.lang.Exception -> L30
            java.lang.Object r6 = r2.fromJson(r1, r0)     // Catch: java.lang.Exception -> L30
            java.util.List r6 = (java.util.List) r6     // Catch: java.lang.Exception -> L30
            java.lang.String r0 = r12.LJFF     // Catch: java.lang.Exception -> L33
            if (r0 == 0) goto L42
            org.json.JSONObject r1 = new org.json.JSONObject     // Catch: java.lang.Exception -> L33
            r1.<init>(r0)     // Catch: java.lang.Exception -> L33
            java.lang.String r0 = "orit"
            java.lang.String r5 = r1.optString(r0)     // Catch: java.lang.Exception -> L33
            goto L42
        L30:
            r4 = move-exception
            r6 = r5
            goto L34
        L33:
            r4 = move-exception
        L34:
            java.lang.String r3 = "c.s.a.u.aw.en.com124.ha.con98"
            java.lang.String r2 = "h"
            java.lang.String r1 = "java/lang/Exception"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r4)
        L42:
            if (r6 != 0) goto L45
            return
        L45:
            X.10WG r1 = new X.10WG
            r1.<init>()
            r0 = 26
            r1.LIZ = r0
            r1.LIZLLL = r5
            org.json.JSONObject r1 = r1.LIZ()
            java.util.HashMap r10 = new java.util.HashMap
            r10.<init>()
            java.lang.String r0 = "gscenario"
            r10.put(r0, r1)
            org.json.JSONObject r2 = new org.json.JSONObject
            r2.<init>()
            java.lang.String r1 = r12.LJI
            if (r1 != 0) goto L69
            java.lang.String r1 = ""
        L69:
            java.lang.String r0 = "item_id"
            r2.put(r0, r1)
            java.lang.String r1 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(r2)
            java.lang.String r0 = "custom_fields"
            r10.put(r0, r1)
            com.bytedance.ies.ugc.appcontext.AppMonitor r0 = com.bytedance.ies.ugc.appcontext.AppMonitor.INSTANCE
            android.app.Activity r5 = r0.getCurrentActivity()
            r7 = 0
            com.bytedance.android.btm.api.model.BtmItem r11 = r12.LIZJ
            r8 = r7
            r9 = r7
            com.ss.android.ugc.aweme.enterprise.smartphone.EnterprisePhoneHelper.LIZ(r5, r6, r7, r8, r9, r10, r11)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1377090lpY.LIZ():void");
    }
}
