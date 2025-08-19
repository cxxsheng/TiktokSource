package X;

import com.bytedance.scene.Scene;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0Ucz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C780620Ucz {
    public final long LIZ;
    public List<String> LIZIZ;
    public List<String> LIZJ;

    public final JSONObject LIZ() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        List<String> list = this.LIZIZ;
        if (list != null) {
            JSONArray jSONArray = new JSONArray();
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                jSONArray.put(it.next());
            }
            jSONObject.put("image_url_list", jSONArray);
        }
        List<String> list2 = this.LIZJ;
        if (list2 != null) {
            JSONArray jSONArray2 = new JSONArray();
            Iterator<T> it2 = list2.iterator();
            while (it2.hasNext()) {
                jSONArray2.put(it2.next());
            }
            jSONObject.put("text_list", jSONArray2);
        }
        jSONObject.put(Scene.SCENE_SERVICE, this.LIZ);
        return jSONObject;
    }

    public C780620Ucz(long j) {
        this.LIZ = j;
    }
}
