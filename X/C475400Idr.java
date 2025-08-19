package X;

import com.GlobalProxyLancet;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0Idr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C475400Idr {
    public static final /* synthetic */ int LJI = 0;
    public String LIZ;
    public String LIZIZ;
    public String LIZJ;
    public String LIZLLL;
    public HashMap<String, ArrayList<C475430Idu>> LJ;
    public final HashSet<String> LJFF;

    public final JSONObject LIZ() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        HashMap<String, ArrayList<C475430Idu>> map = this.LJ;
        if (map != null) {
            for (Map.Entry<String, ArrayList<C475430Idu>> entry : map.entrySet()) {
                JSONArray jSONArray = new JSONArray();
                Iterator<T> it = entry.getValue().iterator();
                while (it.hasNext()) {
                    jSONArray.put(((C475430Idu) it.next()).LIZ());
                }
                jSONObject.put(entry.getKey(), jSONArray);
            }
        }
        return jSONObject;
    }

    public final String toString() throws JSONException {
        JSONObject jSONObjectPut = new JSONObject().put("scene_id", this.LIZ).put("scene_version", this.LIZIZ).put("workflow_id", this.LIZJ).put("event_id", this.LIZLLL).put("rules", LIZ());
        JSONArray jSONArray = new JSONArray();
        Iterator<String> it = this.LJFF.iterator();
        while (it.hasNext()) {
            jSONArray.put(it.next());
        }
        JSONObject jSONObjectPut2 = jSONObjectPut.put("forbidden_versions", jSONArray);
        Intrinsics.checkNotNullExpressionValue(jSONObjectPut2, "JSONObject()\n           …     }\n                })");
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectPut2);
        Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "this.toJSONObject().toString()");
        return strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
    }

    public C475400Idr(String str, String str2, String str3, String str4, HashMap<String, ArrayList<C475430Idu>> map, HashSet<String> forbiddenVersions) {
        Intrinsics.checkNotNullParameter(forbiddenVersions, "forbiddenVersions");
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
        this.LIZLLL = str4;
        this.LJ = map;
        this.LJFF = forbiddenVersions;
    }
}
