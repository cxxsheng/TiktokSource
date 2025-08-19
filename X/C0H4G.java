package X;

import com.GlobalProxyLancet;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: X.0H4G, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0H4G {
    public static Object LIZ(JSONArray jSONArray, int i) {
        if (i >= jSONArray.length() || i < 0) {
            return null;
        }
        try {
            return jSONArray.get(i);
        } catch (Exception e) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return null;
        }
    }

    public static String LIZIZ(JSONObject jSONObject, String str) {
        if (jSONObject.has(str)) {
            try {
                return JSONObjectProtectorUtils.getString(jSONObject, str);
            } catch (Exception unused) {
                C0H4G.class.toString();
                return "";
            }
        }
        return "";
    }
}
