package X;

import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONObject;

/* renamed from: X.14Vh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes37.dex */
public final class C20317814Vh extends C20317714Vg {
    public final boolean LIZIZ;
    public boolean LIZJ;
    public Map<String, JSONObject> LIZLLL;

    public C20317814Vh(C20317914Vi c20317914Vi) {
        JSONObject jSONObjectOptJSONObject;
        c20317914Vi.getClass();
        this.LIZ = false;
        this.LIZIZ = c20317914Vi.LIZ;
        C0H87.LIZ(null);
        JSONObject jSONObject = c20317914Vi.LIZIZ;
        super.LIZ(jSONObject);
        if (jSONObject != null) {
            try {
                jSONObject.optString("appid", "");
                if (this.LIZLLL == null) {
                    this.LIZLLL = new HashMap();
                }
                C20317714Vg.LIZIZ("is_enable_monitor", jSONObject, false);
                this.LIZJ = C20317714Vg.LIZIZ("is_enable_net_opt", jSONObject, false);
                ((HashMap) this.LIZLLL).clear();
                JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject("settings");
                if (jSONObjectOptJSONObject2 != null) {
                    Iterator<String> itKeys = jSONObjectOptJSONObject2.keys();
                    while (itKeys.hasNext()) {
                        String next = itKeys.next();
                        if (!TextUtils.isEmpty(next) && (jSONObjectOptJSONObject = jSONObjectOptJSONObject2.optJSONObject(next)) != null) {
                            ((HashMap) this.LIZLLL).put(next, jSONObjectOptJSONObject);
                        }
                    }
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.ad.adtracker.set.AdTrackerSetting", "extractFromJson", "java/lang/Throwable", ProfileManager.VERSION);
                th.getMessage();
            }
        }
    }
}
