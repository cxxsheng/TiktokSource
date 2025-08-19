package X;

import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0HX2, reason: invalid class name */
/* loaded from: classes3.dex */
public class C0HX2 {
    public int LIZ;
    public String LIZIZ;
    public String LIZJ;
    public int LIZLLL;
    public int LJ;
    public JSONObject LJFF;
    public List<String> LJI;
    public JSONObject LJII;

    public final JSONObject LIZIZ() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("type", this.LIZ);
            jSONObject.put("priority", this.LIZLLL);
            jSONObject.put("uri", this.LIZIZ);
            jSONObject.put("uri_sign", this.LIZJ);
            jSONObject.put("awareness_capability_type", this.LJ);
            jSONObject.put("awareness_capability_params", this.LJFF);
            jSONObject.put("extra_config", this.LJII);
            JSONArray jSONArray = new JSONArray();
            Iterator it = ((ArrayList) this.LJI).iterator();
            while (it.hasNext()) {
                jSONArray.put((String) it.next());
            }
            jSONObject.put("filter_active_process", jSONArray.toString());
            return jSONObject;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.all.be.Partner$Component", "tjob", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            return jSONObject;
        }
    }

    public final int hashCode() {
        int iHashCode;
        int iHashCode2;
        int iHashCode3;
        int iHashCode4;
        int i = this.LIZ * 31;
        int iHashCode5 = 0;
        if (TextUtils.isEmpty(this.LIZIZ)) {
            iHashCode = 0;
        } else {
            iHashCode = this.LIZIZ.hashCode();
        }
        int i2 = (i + iHashCode) * 31;
        if (TextUtils.isEmpty(this.LIZJ)) {
            iHashCode2 = 0;
        } else {
            iHashCode2 = this.LIZJ.hashCode();
        }
        int i3 = (((i2 + iHashCode2) * 31) + this.LIZLLL) * 31;
        List<String> list = this.LJI;
        if (list == null) {
            iHashCode3 = 0;
        } else {
            iHashCode3 = ((ArrayList) list).hashCode();
        }
        int i4 = (((i3 + iHashCode3) * 31) + this.LJ) * 31;
        JSONObject jSONObject = this.LJFF;
        if (jSONObject == null) {
            iHashCode4 = 0;
        } else {
            iHashCode4 = jSONObject.hashCode();
        }
        int i5 = (i4 + iHashCode4) * 31;
        JSONObject jSONObject2 = this.LJII;
        if (jSONObject2 != null) {
            iHashCode5 = jSONObject2.hashCode();
        }
        return i5 + iHashCode5;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static C0HX2 LIZ(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        C0HX2 c0hx2 = new C0HX2();
        c0hx2.LIZ = jSONObject.optInt("type", 0);
        c0hx2.LIZLLL = jSONObject.optInt("priority", 0);
        c0hx2.LIZIZ = jSONObject.optString("uri", "");
        c0hx2.LIZJ = jSONObject.optString("uri_sign", "");
        c0hx2.LJ = jSONObject.optInt("awareness_capability_type", -1);
        c0hx2.LJFF = jSONObject.optJSONObject("awareness_capability_params");
        c0hx2.LJII = jSONObject.optJSONObject("extra_config");
        c0hx2.LJI = new ArrayList();
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("filter_active_process");
        if (jSONArrayOptJSONArray != null) {
            for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                try {
                    c0hx2.LJI.add(jSONArrayOptJSONArray.get(i));
                } catch (JSONException e) {
                    CatcherTrace.reportThrowable(e, "c.b.all.be.Partner$Component", "pajob", "org/json/JSONException", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                }
            }
        }
        return c0hx2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C0HX2.class != obj.getClass()) {
            return false;
        }
        C0HX2 c0hx2 = (C0HX2) obj;
        if (this.LIZ != c0hx2.LIZ || this.LIZLLL != c0hx2.LIZLLL || this.LJI != c0hx2.LJI) {
            return false;
        }
        String str = this.LIZIZ;
        if (str != null) {
            if (!str.equals(c0hx2.LIZIZ)) {
                return false;
            }
        } else if (c0hx2.LIZIZ != null) {
            return false;
        }
        if (this.LJ != c0hx2.LJ) {
            return false;
        }
        JSONObject jSONObject = this.LJFF;
        if (jSONObject != null) {
            if (!jSONObject.equals(c0hx2.LJFF)) {
                return false;
            }
        } else if (c0hx2.LJFF != null) {
            return false;
        }
        JSONObject jSONObject2 = this.LJII;
        if (jSONObject2 != null) {
            if (!jSONObject2.equals(c0hx2.LJII)) {
                return false;
            }
        } else if (c0hx2.LJII != null) {
            return false;
        }
        String str2 = this.LIZJ;
        String str3 = c0hx2.LIZJ;
        if (str2 != null) {
            return str2.equals(str3);
        }
        if (str3 == null) {
            return true;
        }
        return false;
    }
}
