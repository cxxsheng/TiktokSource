package X;

import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.push.alliance.partner.Service1;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0HWr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public class C446660HWr {
    public String LIZ;
    public String LIZIZ;
    public boolean LIZJ;
    public boolean LIZLLL;
    public C0HXQ LJ;
    public C446820HXh LJFF;

    public final int hashCode() {
        int iHashCode;
        int iHashCode2;
        int iHashCode3;
        String str = this.LIZ;
        int iHashCode4 = 0;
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
        int i2 = (((((i + iHashCode2) * 31) + (this.LIZJ ? 1 : 0)) * 31) + (this.LIZLLL ? 1 : 0)) * 31;
        C0HXQ c0hxq = this.LJ;
        if (c0hxq != null) {
            iHashCode3 = c0hxq.hashCode();
        } else {
            iHashCode3 = 0;
        }
        int i3 = (i2 + iHashCode3) * 31;
        C446820HXh c446820HXh = this.LJFF;
        if (c446820HXh != null) {
            iHashCode4 = c446820HXh.hashCode();
        }
        return i3 + iHashCode4;
    }

    public final JSONObject LIZIZ() throws JSONException {
        int i;
        Object objLIZJ;
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("name", this.LIZ);
            jSONObject.put("action", this.LIZIZ);
            int i2 = 1;
            if (this.LIZJ) {
                i = 1;
            } else {
                i = 0;
            }
            jSONObject.put("start", i);
            if (!this.LIZLLL) {
                i2 = 0;
            }
            jSONObject.put("bind", i2);
            C0HXQ c0hxq = this.LJ;
            Object objLIZ = "";
            if (c0hxq == null) {
                objLIZJ = "";
            } else {
                objLIZJ = c0hxq.LIZJ();
            }
            jSONObject.put("hw_intent_hook", objLIZJ);
            C446820HXh c446820HXh = this.LJFF;
            if (c446820HXh != null) {
                objLIZ = c446820HXh.LIZ();
            }
            jSONObject.put("xm_start_service_hook", objLIZ);
            return jSONObject;
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.all.be.Partner$Service", "tjstr", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return jSONObject;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C446660HWr)) {
            return false;
        }
        C446660HWr c446660HWr = (C446660HWr) obj;
        if (this.LIZJ != c446660HWr.LIZJ || this.LIZLLL != c446660HWr.LIZLLL) {
            return false;
        }
        String str = this.LIZ;
        if (str != null) {
            if (!str.equals(c446660HWr.LIZ)) {
                return false;
            }
        } else if (c446660HWr.LIZ != null) {
            return false;
        }
        String str2 = this.LIZIZ;
        if (str2 != null) {
            if (!str2.equals(c446660HWr.LIZIZ)) {
                return false;
            }
        } else if (c446660HWr.LIZIZ != null) {
            return false;
        }
        C0HXQ c0hxq = this.LJ;
        if (c0hxq != null) {
            if (!c0hxq.equals(c446660HWr.LJ)) {
                return false;
            }
        } else if (c446660HWr.LJ != null) {
            return false;
        }
        C446820HXh c446820HXh = this.LJFF;
        C446820HXh c446820HXh2 = c446660HWr.LJFF;
        if (c446820HXh == c446820HXh2 || (c446820HXh != null && c446820HXh.equals(c446820HXh2))) {
            return true;
        }
        return false;
    }

    public static List<C446660HWr> LIZ(JSONArray jSONArray) {
        int length;
        boolean z;
        boolean z2;
        boolean z3;
        ArrayList arrayList = new ArrayList();
        if (jSONArray != null && (length = jSONArray.length()) > 0) {
            int i = 0;
            do {
                JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(i);
                if (jSONObjectOptJSONObject != null) {
                    C446820HXh c446820HXh = null;
                    C446660HWr c446660HWr = new C446660HWr();
                    String strOptString = jSONObjectOptJSONObject.optString("name", "");
                    c446660HWr.LIZ = strOptString;
                    if (TextUtils.isEmpty(strOptString) || "null".equalsIgnoreCase(c446660HWr.LIZ)) {
                        c446660HWr.LIZ = Service1.class.getName();
                    }
                    c446660HWr.LIZIZ = jSONObjectOptJSONObject.optString("action", "");
                    boolean z4 = true;
                    if (jSONObjectOptJSONObject.optInt("start", 0) > 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    c446660HWr.LIZJ = z;
                    if (jSONObjectOptJSONObject.optInt("bind", 0) > 0) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    c446660HWr.LIZLLL = z2;
                    c446660HWr.LJ = C0HXQ.LIZIZ(jSONObjectOptJSONObject.optJSONObject("hw_intent_hook"));
                    JSONObject jSONObjectOptJSONObject2 = jSONObjectOptJSONObject.optJSONObject("xm_start_service_hook");
                    if (jSONObjectOptJSONObject2 != null) {
                        c446820HXh = new C446820HXh();
                        int iOptInt = jSONObjectOptJSONObject2.optInt("partner_package_max_tried_times", 1);
                        c446820HXh.LIZ = iOptInt;
                        if (iOptInt < 1) {
                            c446820HXh.LIZ = 1;
                        }
                        int iOptInt2 = jSONObjectOptJSONObject2.optInt("try_delay_seconds", 1);
                        c446820HXh.LIZIZ = iOptInt2;
                        if (iOptInt2 < 1) {
                            c446820HXh.LIZIZ = 1;
                        }
                        c446820HXh.LIZJ = jSONObjectOptJSONObject2.optString("backup_package", "");
                        if (jSONObjectOptJSONObject2.optInt("enable_backup_package", 0) > 0) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        c446820HXh.LIZLLL = z3;
                        if (jSONObjectOptJSONObject2.optInt("enable_start_service_hook", 0) <= 0) {
                            z4 = false;
                        }
                        c446820HXh.LJ = z4;
                    }
                    c446660HWr.LJFF = c446820HXh;
                    arrayList.add(c446660HWr);
                }
                i++;
            } while (i < length);
        }
        return arrayList;
    }
}
