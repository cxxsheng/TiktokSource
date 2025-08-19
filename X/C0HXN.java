package X;

import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0HXN, reason: invalid class name */
/* loaded from: classes3.dex */
public class C0HXN {
    public String LIZ = "";
    public boolean LIZIZ;
    public boolean LIZJ;

    public final int hashCode() {
        int iHashCode;
        String str = this.LIZ;
        if (str != null) {
            iHashCode = str.hashCode();
        } else {
            iHashCode = 0;
        }
        return (((iHashCode * 31) + (this.LIZIZ ? 1 : 0)) * 31) + (this.LIZJ ? 1 : 0);
    }

    public final JSONObject LIZIZ() throws JSONException {
        int i;
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("authority", this.LIZ);
            int i2 = 1;
            if (this.LIZIZ) {
                i = 1;
            } else {
                i = 0;
            }
            jSONObject.put("query", i);
            if (!this.LIZJ) {
                i2 = 0;
            }
            jSONObject.put("get_type", i2);
            return jSONObject;
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.all.be.Partner$Provider", "tjob", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return jSONObject;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0HXN)) {
            return false;
        }
        C0HXN c0hxn = (C0HXN) obj;
        if (this.LIZIZ != c0hxn.LIZIZ || this.LIZJ != c0hxn.LIZJ) {
            return false;
        }
        String str = this.LIZ;
        String str2 = c0hxn.LIZ;
        if (str != null) {
            return str.equals(str2);
        }
        if (str2 == null) {
            return true;
        }
        return false;
    }

    public static List LIZ(String str, JSONArray jSONArray) {
        int length;
        boolean z;
        ArrayList arrayList = new ArrayList();
        if (jSONArray != null && (length = jSONArray.length()) > 0) {
            int i = 0;
            do {
                JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(i);
                if (jSONObjectOptJSONObject != null) {
                    C0HXN c0hxn = new C0HXN();
                    String strOptString = jSONObjectOptJSONObject.optString("authority", "");
                    c0hxn.LIZ = strOptString;
                    if (TextUtils.isEmpty(strOptString) || "null".equalsIgnoreCase(c0hxn.LIZ)) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("content://");
                        sb.append(str);
                        sb.append(".alliance.provider1");
                        c0hxn.LIZ = StringBuilderCache.release(sb);
                    }
                    boolean z2 = true;
                    if (jSONObjectOptJSONObject.optInt("query", 0) > 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    c0hxn.LIZIZ = z;
                    if (jSONObjectOptJSONObject.optInt("get_type", 0) <= 0) {
                        z2 = false;
                    }
                    c0hxn.LIZJ = z2;
                    arrayList.add(c0hxn);
                }
                i++;
            } while (i < length);
        }
        return arrayList;
    }
}
