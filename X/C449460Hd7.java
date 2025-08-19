package X;

import android.text.TextUtils;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: X.0Hd7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C449460Hd7 {
    public int LIZ;
    public int LIZIZ;
    public String LIZJ;
    public List<String> LIZLLL;

    public final boolean LIZ() {
        List<String> list;
        if (this.LIZ != 0 && this.LIZIZ != 0 && !TextUtils.isEmpty(this.LIZJ) && (list = this.LIZLLL) != null && ((ArrayList) list).size() > 0) {
            return true;
        }
        return false;
    }

    public static C449460Hd7 LIZIZ(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        C449460Hd7 c449460Hd7 = new C449460Hd7();
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("urls");
        if (jSONArrayOptJSONArray != null) {
            c449460Hd7.LIZLLL = new ArrayList();
            for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                String strOptString = jSONArrayOptJSONArray.optString(i);
                if (!TextUtils.isEmpty(strOptString)) {
                    if (!strOptString.endsWith("/ws/v2")) {
                        if (strOptString.endsWith("/")) {
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append(strOptString);
                            sb.append("ws/v2");
                            strOptString = StringBuilderCache.release(sb);
                        } else {
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append(strOptString);
                            sb2.append("/ws/v2");
                            strOptString = StringBuilderCache.release(sb2);
                        }
                    }
                    c449460Hd7.LIZLLL.add(strOptString);
                }
            }
        }
        c449460Hd7.LIZ = jSONObject.optInt("aid");
        c449460Hd7.LIZIZ = jSONObject.optInt("pid");
        c449460Hd7.LIZJ = jSONObject.optString("app_key");
        return c449460Hd7;
    }
}
