package X;

import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.tt.miniapphost.AppbrandHostConstants;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0Ii3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C478000Ii3 {
    public final String LIZ;
    public final String LIZIZ;
    public String LIZJ;
    public List<String> LIZLLL;
    public String LJ;

    public final JSONObject LIZ() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("share_channel", this.LIZ);
        jSONObject.put(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH, this.LIZIZ);
        String str = this.LIZJ;
        if (str != null) {
            jSONObject.put("session", str);
        }
        List<String> list = this.LIZLLL;
        if (list != null) {
            JSONArray jSONArray = new JSONArray();
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                jSONArray.put(it.next());
            }
            jSONObject.put("task_ids", jSONArray);
        }
        String str2 = this.LJ;
        if (str2 != null) {
            jSONObject.put("video_id", str2);
        }
        return jSONObject;
    }

    public C478000Ii3(String path) {
        Intrinsics.checkNotNullParameter(path, "path");
        this.LIZ = UGCMonitor.TYPE_VIDEO;
        this.LIZIZ = path;
    }
}
