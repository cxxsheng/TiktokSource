package X;

import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.push.alliance.partner.Activity21;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0HXH, reason: invalid class name */
/* loaded from: classes3.dex */
public class C0HXH {
    public String LIZ;
    public String LIZIZ;
    public int LIZJ;
    public String LIZLLL;
    public int LJ;

    public final JSONObject LIZIZ() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("name", this.LIZ);
            jSONObject.put("action", this.LIZIZ);
            jSONObject.put("start", this.LIZJ);
            jSONObject.put("type", this.LIZLLL);
            jSONObject.put("trigger", this.LJ);
            return jSONObject;
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.all.be.Partner$Activity", "tjob", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return jSONObject;
        }
    }

    public final int hashCode() {
        int iHashCode;
        int iHashCode2;
        String str = this.LIZ;
        int iHashCode3 = 0;
        if (str != null) {
            iHashCode = str.hashCode();
        } else {
            iHashCode = 0;
        }
        int i = iHashCode * 31;
        String str2 = this.LIZIZ;
        if (str2 != null) {
            iHashCode2 = str2.hashCode();
        } else {
            iHashCode2 = 0;
        }
        int i2 = i + iHashCode2;
        String str3 = this.LIZLLL;
        if (str3 != null) {
            iHashCode3 = str3.hashCode();
        }
        return ((((i2 + iHashCode3) * 31) + this.LIZJ) * 31) + this.LJ;
    }

    public static List<C0HXH> LIZ(JSONArray jSONArray) {
        int length;
        ArrayList arrayList = new ArrayList();
        if (jSONArray != null && (length = jSONArray.length()) > 0) {
            int i = 0;
            do {
                JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(i);
                if (jSONObjectOptJSONObject != null) {
                    C0HXH c0hxh = new C0HXH();
                    String strOptString = jSONObjectOptJSONObject.optString("name", "");
                    c0hxh.LIZ = strOptString;
                    if (TextUtils.isEmpty(strOptString) || "null".equalsIgnoreCase(c0hxh.LIZ)) {
                        c0hxh.LIZ = Activity21.class.getName();
                    }
                    c0hxh.LIZIZ = jSONObjectOptJSONObject.optString("action", "");
                    c0hxh.LIZJ = jSONObjectOptJSONObject.optInt("start", 0);
                    c0hxh.LJ = jSONObjectOptJSONObject.optInt("trigger", 0);
                    c0hxh.LIZLLL = jSONObjectOptJSONObject.optString("type", "");
                    arrayList.add(c0hxh);
                }
                i++;
            } while (i < length);
        }
        return arrayList;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0HXH)) {
            return false;
        }
        C0HXH c0hxh = (C0HXH) obj;
        if (this.LIZJ != c0hxh.LIZJ || this.LJ != c0hxh.LJ) {
            return false;
        }
        String str = this.LIZ;
        if (str != null) {
            if (!str.equals(c0hxh.LIZ)) {
                return false;
            }
        } else if (c0hxh.LIZ != null) {
            return false;
        }
        String str2 = this.LIZLLL;
        if (str2 != null) {
            if (!str2.equals(c0hxh.LIZLLL)) {
                return false;
            }
        } else if (c0hxh.LIZLLL != null) {
            return false;
        }
        String str3 = this.LIZIZ;
        String str4 = c0hxh.LIZIZ;
        if (str3 != null) {
            return str3.equals(str4);
        }
        if (str4 == null) {
            return true;
        }
        return false;
    }
}
