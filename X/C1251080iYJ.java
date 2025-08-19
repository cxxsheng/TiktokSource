package X;

import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0iYJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1251080iYJ {
    public static final /* synthetic */ int LJI = 0;
    public final String LIZ;
    public final String LIZIZ;
    public final List<String> LIZJ;
    public final String LIZLLL;
    public final long LJ;
    public final JSONObject LJFF;

    public final JSONObject LIZ() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("click_anchor_name", this.LIZ);
        jSONObject.put("anchor_click_listener", this.LIZIZ);
        jSONObject.put("anchor_parent_list", this.LIZJ);
        jSONObject.put("click_anchor_context", this.LIZLLL);
        jSONObject.put("click_time", this.LJ);
        jSONObject.put("extra_data", this.LJFF);
        return jSONObject;
    }

    public C1251080iYJ(String str, String str2, List list, String str3, long j, JSONObject jSONObject) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = list;
        this.LIZLLL = str3;
        this.LJ = j;
        this.LJFF = jSONObject;
    }
}
