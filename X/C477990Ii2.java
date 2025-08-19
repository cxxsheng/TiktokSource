package X;

import com.tt.miniapphost.AppbrandHostConstants;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0Ii2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C477990Ii2 {
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public String LIZLLL;
    public List<String> LJ;
    public String LJFF;
    public List<? extends JSONObject> LJI;
    public List<Long> LJII;

    public final JSONObject LIZ() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("share_channel", this.LIZ);
        jSONObject.put("token", this.LIZIZ);
        jSONObject.put(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH, this.LIZJ);
        String str = this.LIZLLL;
        if (str != null) {
            jSONObject.put("session", str);
        }
        List<String> list = this.LJ;
        if (list != null) {
            JSONArray jSONArray = new JSONArray();
            Iterator<String> it = list.iterator();
            while (it.hasNext()) {
                jSONArray.put(it.next());
            }
            jSONObject.put("task_ids", jSONArray);
        }
        String str2 = this.LJFF;
        if (str2 != null) {
            jSONObject.put("video_id", str2);
        }
        List<? extends JSONObject> list2 = this.LJI;
        if (list2 != null) {
            JSONArray jSONArray2 = new JSONArray();
            Iterator<? extends JSONObject> it2 = list2.iterator();
            while (it2.hasNext()) {
                jSONArray2.put(it2.next());
            }
            jSONObject.put("share_objects", jSONArray2);
        }
        List<Long> list3 = this.LJII;
        if (list3 != null) {
            JSONArray jSONArray3 = new JSONArray();
            Iterator<Long> it3 = list3.iterator();
            while (it3.hasNext()) {
                jSONArray3.put(it3.next().longValue());
            }
            jSONObject.put("callback_scene_list", jSONArray3);
        }
        return jSONObject;
    }

    public C477990Ii2(String sharechannel, String token, String path) {
        Intrinsics.checkNotNullParameter(sharechannel, "sharechannel");
        Intrinsics.checkNotNullParameter(token, "token");
        Intrinsics.checkNotNullParameter(path, "path");
        this.LIZ = sharechannel;
        this.LIZIZ = token;
        this.LIZJ = path;
    }
}
