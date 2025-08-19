package X;

import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.push.BaseJson;
import com.bytedance.common.utility.StringUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0HC3, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0HC3 extends BaseJson {
    public Map<String, String> a;
    public int b;

    public final String toString() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        Map<String, String> map = this.a;
        if (map != null) {
            add(jSONObject, "component_info", StringUtils.mapToString(map));
        }
        add(jSONObject, "update_version_code", this.b);
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
    }

    public C0HC3(String str) {
        if (!TextUtils.isEmpty(str)) {
            try {
                JSONObject jSONObject = new JSONObject(str);
                String strOptString = jSONObject.optString("component_info");
                if (!TextUtils.isEmpty(strOptString)) {
                    this.a = StringUtils.stringToMap(strOptString, new HashMap());
                }
                this.b = jSONObject.optInt("update_version_code");
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.pus.set1.assosiation.sta40.ComponentProcessInfo", "<i", "java/lang/Throwable", ProfileManager.VERSION);
                C0HZA.LJFF("ComponentProcessInfo", "error when parse ComponentProcessInfo ", th);
            }
        }
    }
}
