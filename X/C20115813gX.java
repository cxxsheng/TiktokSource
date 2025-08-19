package X;

import android.text.TextUtils;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.13gX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C20115813gX {
    public String LIZ;
    public String LIZIZ;
    public int LIZJ;
    public int LIZLLL;
    public String LJ;
    public long LJFF;
    public long LJI;
    public int LJII;
    public int LJIIIZ;
    public long LJIIJ;
    public long LJIIJJI;
    public int LJIIIIZZ = -1;
    public Integer LJIIL = 0;

    public final JSONObject LIZ() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("ip", LIZIZ(15, this.LIZ));
        jSONObject.put("host", LIZIZ(20, this.LIZIZ));
        jSONObject.put("hit_code", this.LIZJ);
        jSONObject.put("hit_code_l2", this.LIZLLL);
        if (this.LIZJ == 0) {
            jSONObject.put("cdn_hit_str", this.LJ);
        }
        jSONObject.put("rsp_time", this.LJFF);
        jSONObject.put("cache_size", this.LJI);
        jSONObject.put("url_idx", this.LJIIIIZZ);
        jSONObject.put("status_code", this.LJII);
        jSONObject.put("dl_duration", this.LJIIJJI);
        jSONObject.put("dl_size", this.LJIIJ);
        return jSONObject;
    }

    public static String LIZIZ(int i, String str) {
        if (TextUtils.isEmpty(str)) {
            return str;
        }
        Intrinsics.checkNotNull(str);
        if (str.length() > i) {
            String strSubstring = str.substring(0, i - 1);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
            return strSubstring;
        }
        return str;
    }
}
