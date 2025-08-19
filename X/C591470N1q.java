package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.mt.protector.impl.JSONArrayProtectorUtils;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.xiaomi.mipush.sdk.MiPushMessage;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0N1q, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C591470N1q {
    public final JSONObject LIZ;
    public final JSONObject LIZIZ;
    public final JSONObject LIZJ;
    public final boolean LIZLLL;
    public final long LJ;

    /* JADX WARN: Removed duplicated region for block: B:9:0x0027  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.String LIZ() {
        /*
            r6 = this;
            org.json.JSONObject r1 = r6.LIZIZ
            java.lang.String r0 = "data"
            org.json.JSONObject r1 = LIZJ(r0, r1)
            java.lang.String r5 = "c.b.a.sh.ma.di.api2"
            java.lang.String r4 = "1"
            java.lang.String r3 = "java/lang/Exception"
            if (r1 == 0) goto L27
            java.lang.String r0 = "benefitInfos"
            org.json.JSONArray r1 = com.bytedance.mt.protector.impl.JSONObjectProtectorUtils.getJSONArray(r1, r0)     // Catch: java.lang.Exception -> L1a
            kotlin.jvm.internal.Intrinsics.checkNotNull(r1)     // Catch: java.lang.Exception -> L1a
            goto L25
        L1a:
            r1 = move-exception
            java.lang.String r0 = "garsaf"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r1, r5, r0, r3, r4)
            org.json.JSONArray r1 = new org.json.JSONArray
            r1.<init>()
        L25:
            if (r1 != 0) goto L2c
        L27:
            org.json.JSONArray r1 = new org.json.JSONArray
            r1.<init>()
        L2c:
            int r0 = r1.length()
            java.lang.String r2 = ""
            if (r0 > 0) goto L35
            return r2
        L35:
            r0 = 0
            org.json.JSONObject r1 = com.bytedance.mt.protector.impl.JSONArrayProtectorUtils.getJSONObject(r1, r0)     // Catch: java.lang.Exception -> L51
            java.lang.String r0 = "getJSONObject(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)     // Catch: java.lang.Exception -> L51
            java.lang.String r0 = "coupon"
            org.json.JSONObject r1 = LIZJ(r0, r1)     // Catch: java.lang.Exception -> L51
            if (r1 == 0) goto L50
            java.lang.String r0 = "toast"
            java.lang.String r0 = LJ(r0, r1)     // Catch: java.lang.Exception -> L51
            if (r0 == 0) goto L50
            return r0
        L50:
            return r2
        L51:
            r1 = move-exception
            java.lang.String r0 = "gcou1toa"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r1, r5, r0, r3, r4)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C591470N1q.LIZ():java.lang.String");
    }

    public final String LIZLLL(C582770Mme c582770Mme) throws JSONException {
        int i;
        String str;
        JSONObject jSONObject = this.LIZ;
        JSONObject jSONObject2 = new JSONObject();
        if (c582770Mme != null) {
            i = c582770Mme.LIZ;
        } else {
            i = 0;
        }
        jSONObject2.put("result_code", i);
        if (c582770Mme == null || (str = c582770Mme.LIZIZ) == null) {
            str = "";
        }
        jSONObject2.put("message", str);
        jSONObject.put("native_open_dialog_result", jSONObject2);
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(this.LIZ);
        Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
        return strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
    }

    public C591470N1q(String rawData) {
        Intrinsics.checkNotNullParameter(rawData, "rawData");
        this.LIZ = new JSONObject();
        this.LIZIZ = new JSONObject();
        this.LIZJ = new JSONObject();
        try {
            long jCurrentTimeMillis = System.currentTimeMillis();
            this.LJ = jCurrentTimeMillis;
            JSONObject jSONObject = new JSONObject(rawData);
            this.LIZ = jSONObject;
            JSONObject jSONObject2 = JSONObjectProtectorUtils.getJSONObject(jSONObject, MiPushMessage.KEY_EXTRA);
            Intrinsics.checkNotNullExpressionValue(jSONObject2, "getJSONObject(...)");
            this.LIZJ = jSONObject2;
            try {
                if (JSONObjectProtectorUtils.getBoolean(jSONObject2, "popup_data_is_valid")) {
                    if (LIZIZ("native_open_ab", this.LIZJ) == 1) {
                        this.LIZIZ = new JSONObject(JSONObjectProtectorUtils.getString(JSONObjectProtectorUtils.getJSONObject(JSONArrayProtectorUtils.getJSONObject(JSONObjectProtectorUtils.getJSONArray(jSONObject, "popup_data"), 0), "biz_params_map"), "mall_popup"));
                    }
                    this.LIZLLL = true;
                    this.LJ = System.currentTimeMillis() - jCurrentTimeMillis;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.sh.ma.di.api2", "gboosaf", "java/lang/Exception", ProfileManager.VERSION);
            }
        } catch (Exception e2) {
            CatcherTrace.reportThrowable(e2, "c.b.a.sh.ma.di.api2", "<i", "java/lang/Exception", ProfileManager.VERSION);
            this.LIZLLL = false;
        }
    }

    public static int LIZIZ(String str, JSONObject jSONObject) {
        try {
            return JSONObjectProtectorUtils.getInt(jSONObject, str);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.sh.ma.di.api2", "gint3saf", "java/lang/Exception", ProfileManager.VERSION);
            return 0;
        }
    }

    public static JSONObject LIZJ(String str, JSONObject jSONObject) {
        try {
            return JSONObjectProtectorUtils.getJSONObject(jSONObject, str);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.sh.ma.di.api2", "gjobsaf", "java/lang/Exception", ProfileManager.VERSION);
            return null;
        }
    }

    public static String LJ(String str, JSONObject jSONObject) {
        try {
            String string = JSONObjectProtectorUtils.getString(jSONObject, str);
            Intrinsics.checkNotNull(string);
            return string;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.sh.ma.di.api2", "gstrsaf", "java/lang/Exception", ProfileManager.VERSION);
            return "";
        }
    }
}
