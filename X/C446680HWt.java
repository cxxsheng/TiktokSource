package X;

import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.a.b.SmpReceiver1;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: X.0HWt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public class C446680HWt {
    public String LIZ = "";
    public String LIZIZ = "";
    public boolean LIZJ;
    public C0HXQ LIZLLL;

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
        int i2 = (((i + iHashCode2) * 31) + (this.LIZJ ? 1 : 0)) * 31;
        C0HXQ c0hxq = this.LIZLLL;
        if (c0hxq != null) {
            iHashCode3 = c0hxq.hashCode();
        }
        return i2 + iHashCode3;
    }

    public final JSONObject LIZIZ() {
        int i;
        Object objLIZJ;
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("name", this.LIZ);
            jSONObject.put("action", this.LIZIZ);
            if (this.LIZJ) {
                i = 1;
            } else {
                i = 0;
            }
            jSONObject.put("send", i);
            C0HXQ c0hxq = this.LIZLLL;
            if (c0hxq != null) {
                objLIZJ = c0hxq.LIZJ();
            } else {
                objLIZJ = "";
            }
            jSONObject.put("hw_intent_hook", objLIZJ);
            return jSONObject;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.all.be.Partner$Receiver", "tjob", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            return jSONObject;
        }
    }

    public static List<C446680HWt> LIZ(JSONArray jSONArray) {
        int length;
        boolean z;
        ArrayList arrayList = new ArrayList();
        if (jSONArray != null && (length = jSONArray.length()) > 0) {
            int i = 0;
            do {
                JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(i);
                if (jSONObjectOptJSONObject != null) {
                    C446680HWt c446680HWt = new C446680HWt();
                    String strOptString = jSONObjectOptJSONObject.optString("name", "");
                    c446680HWt.LIZ = strOptString;
                    if (TextUtils.isEmpty(strOptString) || "null".equalsIgnoreCase(c446680HWt.LIZ)) {
                        c446680HWt.LIZ = SmpReceiver1.class.getName();
                    }
                    c446680HWt.LIZIZ = jSONObjectOptJSONObject.optString("action", "");
                    if (jSONObjectOptJSONObject.optInt("send", 0) > 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    c446680HWt.LIZJ = z;
                    c446680HWt.LIZLLL = C0HXQ.LIZIZ(jSONObjectOptJSONObject.optJSONObject("hw_intent_hook"));
                    arrayList.add(c446680HWt);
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
        if (!(obj instanceof C446680HWt)) {
            return false;
        }
        C446680HWt c446680HWt = (C446680HWt) obj;
        if (this.LIZJ != c446680HWt.LIZJ) {
            return false;
        }
        String str = this.LIZ;
        if (str != null) {
            if (!str.equals(c446680HWt.LIZ)) {
                return false;
            }
        } else if (c446680HWt.LIZ != null) {
            return false;
        }
        C0HXQ c0hxq = this.LIZLLL;
        if (c0hxq != null) {
            if (!c0hxq.equals(c446680HWt.LIZLLL)) {
                return false;
            }
        } else if (c446680HWt.LIZLLL != null) {
            return false;
        }
        String str2 = this.LIZIZ;
        String str3 = c446680HWt.LIZIZ;
        if (str2 != null) {
            return str2.equals(str3);
        }
        if (str3 == null) {
            return true;
        }
        return false;
    }
}
