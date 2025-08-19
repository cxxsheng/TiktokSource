package X;

import android.text.TextUtils;
import com.bytedance.memoryx.StringBuilderCache;
import org.json.JSONObject;

/* renamed from: X.0IvR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C486300IvR {
    public final String LIZ;
    public final JSONObject LIZIZ;
    public final boolean LIZJ;
    public final String LIZLLL;

    public final int hashCode() {
        return (this.LIZ.hashCode() * 31) + this.LIZLLL.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("{eventName='");
        sb.append(this.LIZ);
        sb.append('\'');
        sb.append(", eventData=");
        sb.append(this.LIZIZ);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C486300IvR.class != obj.getClass()) {
            return false;
        }
        C486300IvR c486300IvR = (C486300IvR) obj;
        if (!this.LIZ.equals(c486300IvR.LIZ)) {
            return false;
        }
        return this.LIZLLL.equals(c486300IvR.LIZLLL);
    }

    public C486300IvR(String str, JSONObject jSONObject, boolean z) {
        String strOptString = "";
        if (!TextUtils.isEmpty(str)) {
            if (!"mp_page_load_start".equals(str) && !"mp_page_load_result".equals(str)) {
                if ("mp_launch_result".equals(str) && jSONObject != null) {
                    strOptString = jSONObject.optString("mp_id", "");
                }
            } else {
                strOptString = jSONObject.optString("page_path", "");
            }
        }
        this.LIZ = str;
        this.LIZIZ = jSONObject;
        this.LIZJ = z;
        this.LIZLLL = strOptString;
    }
}
