package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.web.jsbridge2.BaseStatelessMethod;
import com.bytedance.ies.web.jsbridge2.CallContext;
import com.bytedance.qss.common.catcher.CatcherTrace;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0Hww, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C461750Hww extends BaseStatelessMethod<JSONObject, JSONObject> {
    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bytedance.ies.web.jsbridge2.BaseStatelessMethod
    public final JSONObject invoke(JSONObject jSONObject, CallContext callContext) throws JSONException {
        int iLJIIIIZZ;
        try {
            iLJIIIIZZ = LJIIIIZZ(callContext.getContext(), jSONObject.optString("schema", ""));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.bro1.j.new.che9", "inv1", "java/lang/Exception", ProfileManager.VERSION);
            iLJIIIIZZ = 0;
        }
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("isInstalled", iLJIIIIZZ);
        return jSONObject2;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0067  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean LJIIIIZZ(android.content.Context r11, java.lang.String r12) {
        /*
            android.content.pm.PackageManager r9 = r11.getPackageManager()
            android.content.Intent r3 = new android.content.Intent
            java.lang.String r0 = "android.intent.action.VIEW"
            r3.<init>(r0)
            android.net.Uri r0 = android.net.Uri.parse(r12)
            r3.setData(r0)
            r5 = 101311(0x18bbf, float:1.41967E-40)
            boolean r0 = com.bytedance.helios.statichook.api.HeliosOptimize.shouldSkip(r5, r9)
            r4 = 1
            r1 = 0
            r2 = 64
            if (r0 != 0) goto L67
            r0 = 2
            java.lang.Object[] r10 = new java.lang.Object[r0]
            r10[r1] = r3
            java.lang.Integer r0 = java.lang.Integer.valueOf(r2)
            r10[r4] = r0
            boolean r0 = com.bytedance.helios.statichook.api.HeliosOptimize.shouldSkip(r5, r9, r10)
            if (r0 != 0) goto L67
            com.bytedance.helios.statichook.api.HeliosApiHook r5 = new com.bytedance.helios.statichook.api.HeliosApiHook
            r5.<init>()
            com.bytedance.helios.statichook.api.ExtraInfo r12 = new com.bytedance.helios.statichook.api.ExtraInfo
            java.lang.String r0 = "(Landroid/content/Intent;I)Ljava/util/List;"
            r12.<init>(r1, r0)
            r0 = -1524304630(0xffffffffa524f50a, float:-1.4307755E-16)
            r12.setHashTokenValue(r0)
            r12.psm = r1
            r6 = 101311(0x18bbf, float:1.41967E-40)
            java.lang.String r7 = "android/content/pm/PackageManager"
            java.lang.String r8 = "queryIntentActivities"
            java.lang.String r11 = "java.util.List"
            com.bytedance.helios.statichook.api.Result r1 = r5.preInvoke(r6, r7, r8, r9, r10, r11, r12)
            boolean r0 = r1.isIntercept()
            if (r0 == 0) goto L67
            java.lang.Object r0 = r1.getReturnValue()
            java.util.List r0 = (java.util.List) r0
        L5e:
            if (r0 == 0) goto L6c
            int r0 = r0.size()
            if (r0 <= 0) goto L6c
            return r4
        L67:
            java.util.List r0 = r9.queryIntentActivities(r3, r2)
            goto L5e
        L6c:
            r4 = 0
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C461750Hww.LJIIIIZZ(android.content.Context, java.lang.String):boolean");
    }
}
