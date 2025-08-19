package X;

import android.content.Context;
import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0V1G, reason: invalid class name */
/* loaded from: classes13.dex */
public final class C0V1G {
    public static JSONObject LIZ(Context context) {
        int i;
        JSONObject jSONObject = new JSONObject();
        try {
            if (C441920HEl.LIZJ(context)) {
                i = 1;
            } else {
                i = 0;
            }
            jSONObject.put("permission", i);
            jSONObject.put("passport-sdk-version", 601138);
            jSONObject.put("params_for_special", "uc_login");
            return jSONObject;
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.sd.ac.pla.onekey.OnekeyDataHelper", "generateCommonJson", "org/json/JSONException", ProfileManager.VERSION);
            return jSONObject;
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" is null
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterative(DepthRegionTraversal.java:31)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visit(SwitchOverStringVisitor.java:60)
     */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0025  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0045  */
    /* JADX WARN: Removed duplicated region for block: B:4:0x000a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.String LIZJ(java.lang.String r2) {
        /*
            r2.getClass()
            int r0 = r2.hashCode()
            switch(r0) {
                case -1856351708: goto L3c;
                case -1429363305: goto L33;
                case -1068855134: goto L28;
                case -944421142: goto L1c;
                case -840542575: goto L13;
                default: goto La;
            }
        La:
            java.lang.String r1 = ""
        Lc:
            boolean r0 = android.text.TextUtils.isEmpty(r1)
            if (r0 != 0) goto L48
            return r1
        L13:
            java.lang.String r0 = "unicom"
            boolean r0 = r2.equals(r0)
            if (r0 != 0) goto L25
            goto La
        L1c:
            java.lang.String r0 = "unicom_v2"
            boolean r0 = r2.equals(r0)
            if (r0 != 0) goto L25
            goto La
        L25:
            java.lang.String r1 = "china_unicom"
            goto Lc
        L28:
            java.lang.String r0 = "mobile"
            boolean r0 = r2.equals(r0)
            if (r0 == 0) goto La
            java.lang.String r1 = "china_mobile"
            goto Lc
        L33:
            java.lang.String r0 = "telecom"
            boolean r0 = r2.equals(r0)
            if (r0 != 0) goto L45
            goto La
        L3c:
            java.lang.String r0 = "telecom_v2"
            boolean r0 = r2.equals(r0)
            if (r0 != 0) goto L45
            goto La
        L45:
            java.lang.String r1 = "china_telecom"
            goto Lc
        L48:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0V1G.LIZJ(java.lang.String):java.lang.String");
    }

    public static void LJFF(C0V0Y c0v0y, JSONObject jSONObject) {
        if (c0v0y != null) {
            try {
                c0v0y.LIZIZ();
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.sd.ac.pla.onekey.OnekeyDataHelper", "setExtraJsonData", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
    }

    public static C0V1B LIZLLL(int i, int i2, String str, String str2, JSONObject jSONObject) {
        C0V1B c0v1b = new C0V1B();
        c0v1b.LJII = i;
        c0v1b.LIZJ = str;
        c0v1b.LIZLLL = str2;
        c0v1b.LJIIIIZZ = i2;
        c0v1b.LJI = jSONObject;
        return c0v1b;
    }

    public static JSONObject LJ(Context context, String str, String str2, String str3, int i, C0VIV c0viv) throws JSONException {
        JSONObject jSONObjectLIZ = LIZ(context);
        try {
            if (!TextUtils.isEmpty(str3)) {
                jSONObjectLIZ.put("network_type_detail", str3);
            }
            if (!TextUtils.isEmpty(str2)) {
                jSONObjectLIZ.put("request_scene", str2);
            }
            jSONObjectLIZ.put("carrier", str);
            jSONObjectLIZ.put("network_type", C441920HEl.LIZIZ(i));
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.sd.ac.pla.onekey.OnekeyDataHelper", "gmoj", "org/json/JSONException", ProfileManager.VERSION);
        }
        if (c0viv instanceof C0V0Y) {
            LJFF((C0V0Y) c0viv, jSONObjectLIZ);
        }
        return jSONObjectLIZ;
    }

    public static JSONObject LIZIZ(Context context, boolean z, String str, String str2, long j, String str3, String str4, String str5, String str6, int i, C0VIV c0viv) throws JSONException {
        int i2;
        JSONObject jSONObjectLIZ = LIZ(context);
        if (!z) {
            try {
                jSONObjectLIZ.put("error_code", str);
                jSONObjectLIZ.put("error_msg", str2);
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.b.sd.ac.pla.onekey.OnekeyDataHelper", "generateMonitorJson", "org/json/JSONException", ProfileManager.VERSION);
            }
        }
        if (!TextUtils.isEmpty(str3)) {
            jSONObjectLIZ.put("carrier_sdk_logId", str3);
        }
        if (!TextUtils.isEmpty(str5)) {
            jSONObjectLIZ.put("request_scene", str5);
        }
        if (!TextUtils.isEmpty(str6)) {
            jSONObjectLIZ.put("network_type_detail", str6);
        }
        if (z) {
            i2 = 1;
        } else {
            i2 = 0;
        }
        jSONObjectLIZ.put("result_value", i2);
        jSONObjectLIZ.put("carrier", str4);
        jSONObjectLIZ.put("duration", j);
        jSONObjectLIZ.put("network_type", C441920HEl.LIZIZ(i));
        if (c0viv instanceof C0V0Y) {
            LJFF((C0V0Y) c0viv, jSONObjectLIZ);
        }
        return jSONObjectLIZ;
    }
}
