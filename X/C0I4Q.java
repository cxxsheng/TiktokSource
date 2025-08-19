package X;

import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.security.Sword.Sword;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0I4Q, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0I4Q {
    public long LIZ = 5000;
    public final Map<String, JSONObject> LIZIZ = new HashMap();
    public String LIZJ = "";

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LoaderConfig{delayTime=");
        sb.append(this.LIZ);
        sb.append(", map=");
        sb.append(this.LIZIZ);
        sb.append(", version='");
        sb.append(this.LIZJ);
        sb.append('\'');
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public final boolean LIZ(String str) {
        if (TextUtils.isEmpty(str)) {
            C0HQY.LJFF("[loader] ", "doParseConfig sp has no config.");
            return false;
        }
        try {
            byte[] bArrClientUnpackedBase64 = Sword.clientUnpackedBase64(str);
            if (bArrClientUnpackedBase64 != null && bArrClientUnpackedBase64.length != 0) {
                JSONObject jSONObject = new JSONObject(new String(bArrClientUnpackedBase64));
                this.LIZJ = jSONObject.optString("version", "");
                JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("fields");
                if (jSONArrayOptJSONArray == null) {
                    C0HQY.LIZ("[loader] ", "parseLoaderConfig error data.fields is null");
                    return false;
                }
                for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                    JSONObject jSONObject2 = (JSONObject) jSONArrayOptJSONArray.get(i);
                    ((HashMap) this.LIZIZ).put(jSONObject2.optString("name"), jSONObject2);
                }
                int iOptInt = jSONObject.optInt("delay_sec", 0);
                if (iOptInt > 0) {
                    this.LIZ = iOptInt * 1000;
                }
                if (C0HQY.LJ()) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("从服务端解析数据成功: ");
                    sb.append(this);
                    C0HQY.LIZ("[loader] ", StringBuilderCache.release(sb));
                    return true;
                }
                return true;
            }
            C0HQY.LIZ("[loader] ", "parseLoaderConfig error bytesData is null");
            return false;
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.kite_device.wo.loa.LoaderConfig", "doParseConfig", "org/json/JSONException", ProfileManager.VERSION);
            return false;
        }
    }
}
