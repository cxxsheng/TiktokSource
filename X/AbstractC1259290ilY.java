package X;

import android.os.Process;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.jarvis.core.scene.SceneMonitor;
import com.bytedance.jarvis.scene.VideoPlayMonitorConfig;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0ilY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public abstract class AbstractC1259290ilY extends SceneMonitor {
    public static VideoPlayMonitorConfig l;
    public String g;
    public JSONObject j;
    public int h = -1;
    public int i = -1;
    public final HashMap<String, JSONObject> k = new HashMap<>();

    @Override // com.bytedance.jarvis.core.scene.SceneMonitor
    public final List<String> LIZIZ() {
        return Collections.singletonList("cprf_jarvis_sampling");
    }

    public AbstractC1259290ilY() {
        this.e = l;
    }

    public final void LJIIZILJ(String str) throws JSONException {
        try {
            JSONObject jSONObject = this.k.get(str);
            if (jSONObject != null) {
                jSONObject.put("thread_end_time", System.nanoTime());
                this.k.put(str, jSONObject);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.ja.co.sce.mon.vi.BaseVideoTraceMonitor", "recordThreadEndInfo", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public final void LJIJ(String str) throws JSONException {
        try {
            JSONObject jSONObject = new JSONObject();
            int iMyTid = Process.myTid();
            jSONObject.put("stage_name", str);
            jSONObject.put("thread_id", iMyTid);
            jSONObject.put("thread_start_time", System.nanoTime());
            this.k.put(str, jSONObject);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.ja.co.sce.mon.vi.BaseVideoTraceMonitor", "recordThreadStartInfo", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    @Override // com.bytedance.jarvis.core.scene.SceneMonitor
    public final JSONObject LJII(String str) throws JSONException {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("source_id", this.g);
            jSONObject.put("start_type", this.h);
            jSONObject.put("end_type", this.i);
            JSONArray jSONArray = new JSONArray();
            Iterator<String> it = this.k.keySet().iterator();
            while (it.hasNext()) {
                jSONArray.put(this.k.get(it.next()));
            }
            jSONObject.put("stage_info", jSONArray);
            JSONObject jSONObject2 = this.j;
            if (jSONObject2 != null) {
                jSONObject.put("other_extra", jSONObject2);
            }
            return jSONObject;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.ja.co.sce.mon.vi.BaseVideoTraceMonitor", "onDeliveryExtra", "java/lang/Exception", ProfileManager.VERSION);
            return null;
        }
    }
}
