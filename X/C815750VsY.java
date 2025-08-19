package X;

import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.web.jsbridge.IJavaMethod;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.route_monitor.impl.route_out.control.RouteOutCertDataHelper;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Iterator;
import org.json.JSONObject;

/* renamed from: X.0VsY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C815750VsY implements IJavaMethod {
    public final WeakReference<Context> a;

    public C815750VsY(WeakReference<Context> weakReference) {
        this.a = weakReference;
    }

    public static void LIZ(JSONObject jSONObject, Intent intent) {
        String strOptString = jSONObject.optString("ug_route_out_customs_info");
        if (TextUtils.isEmpty(strOptString)) {
            return;
        }
        try {
            JSONObject jSONObject2 = new JSONObject(strOptString);
            RouteOutCertDataHelper.INSTANCE.injectRouteOutCertIdToIntent(jSONObject2.optString("cert_id"), intent);
            JSONObject jSONObjectOptJSONObject = jSONObject2.optJSONObject("biz_report_params");
            if (jSONObjectOptJSONObject != null) {
                HashMap map = new HashMap();
                Iterator<String> itKeys = jSONObjectOptJSONObject.keys();
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    map.put(next, jSONObjectOptJSONObject.opt(next));
                }
                RouteOutCertDataHelper.INSTANCE.injectBizReportParamsToIntent(intent, map);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.sd.we.met.ope50", "serououp", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0047  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0052 A[EXC_TOP_SPLITTER, PHI: r1
      0x0052: PHI (r1v4 android.content.Intent) = (r1v2 android.content.Intent), (r1v6 android.content.Intent) binds: [B:15:0x004d, B:12:0x0045] A[DONT_GENERATE, DONT_INLINE], SYNTHETIC] */
    @Override // com.bytedance.ies.web.jsbridge.IJavaMethod
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void call(com.bytedance.ies.web.jsbridge.JsMsg r10, org.json.JSONObject r11) throws org.json.JSONException {
        /*
            r9 = this;
            org.json.JSONObject r7 = r10.params
            r4 = 0
            if (r7 == 0) goto L50
            java.lang.String r0 = "pkg_name"
            java.lang.String r4 = r7.optString(r0)
            java.lang.String r0 = "pkg_class"
            java.lang.String r8 = r7.optString(r0)
        L11:
            java.lang.ref.WeakReference<android.content.Context> r0 = r9.a
            android.content.Context r3 = X.C537890KwS.LIZJ(r0)
            r6 = 1
            r5 = 0
            if (r3 == 0) goto L65
            boolean r0 = com.bytedance.common.utility.StringUtils.isEmpty(r4)
            if (r0 != 0) goto L65
            java.lang.String r0 = r3.getPackageName()
            boolean r2 = r4.equals(r0)
            boolean r0 = com.bytedance.common.utility.StringUtils.isEmpty(r8)
            if (r0 != 0) goto L47
            android.content.Intent r1 = new android.content.Intent
            r1.<init>()
            android.content.ComponentName r0 = new android.content.ComponentName
            r0.<init>(r4, r8)
            r1.setComponent(r0)
            r0 = 268435456(0x10000000, float:2.5243549E-29)
            r1.addFlags(r0)
            boolean r0 = com.ss.android.common.util.ToolUtils.isInstalledApp(r3, r1)
            if (r0 != 0) goto L52
        L47:
            if (r2 != 0) goto L67
            android.content.Intent r1 = com.ss.android.common.util.ToolUtils.getLaunchIntentForPackage(r3, r4)
            if (r1 == 0) goto L65
            goto L52
        L50:
            r8 = r4
            goto L11
        L52:
            LIZ(r7, r1)     // Catch: java.lang.Exception -> L59
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(r3, r1)     // Catch: java.lang.Exception -> L59
            goto L67
        L59:
            r4 = move-exception
            java.lang.String r3 = "java/lang/Exception"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.s.a.sd.we.met.ope50"
            java.lang.String r0 = "opthiapp"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
        L65:
            r1 = 0
            goto L68
        L67:
            r1 = 1
        L68:
            java.lang.String r0 = "code"
            if (r1 == 0) goto L70
            r11.put(r0, r6)
            return
        L70:
            r11.put(r0, r5)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C815750VsY.call(com.bytedance.ies.web.jsbridge.JsMsg, org.json.JSONObject):void");
    }
}
