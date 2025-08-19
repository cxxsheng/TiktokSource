package X;

import com.bytedance.apm.ApmContext;
import com.bytedance.apm.data.type.PerfData;
import com.bytedance.apm.logging.DebugLogger;
import com.bytedance.apm.logging.Logger;
import com.bytedance.apm.thread.AsyncEventManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0jVI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1287650jVI implements AsyncEventManager.IMonitorTimeTask {
    public final HashMap<String, C1287760jVT> b = new HashMap<>();
    public boolean a = true;

    public C1287650jVI() {
        AsyncEventManager.getInstance().addTimeTask(this);
    }

    @Override // com.bytedance.apm.thread.AsyncEventManager.IMonitorTimeTask
    public void onTimeEvent(long j) throws JSONException {
        float f;
        if (!this.b.isEmpty()) {
            Iterator<Map.Entry<String, C1287760jVT>> it = this.b.entrySet().iterator();
            int i = C1289940jYz.LIZIZ;
            while (it.hasNext()) {
                Map.Entry<String, C1287760jVT> next = it.next();
                String key = next.getKey();
                C1287760jVT value = next.getValue();
                boolean z = true;
                if (j - value.LIZIZ > 120000) {
                    it.remove();
                    int i2 = value.LIZJ;
                    if (i2 > 0) {
                        f = value.LIZ / i2;
                    } else {
                        f = -1.0f;
                    }
                    if (ApmContext.isDebugMode()) {
                        String str = DebugLogger.TAG_PERF;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("aggregate fps: ");
                        sb.append(key);
                        sb.append(" , value: ");
                        sb.append(f);
                        Logger.i(str, StringBuilderCache.release(sb));
                    }
                    if (f > 0.0f) {
                        float f2 = i;
                        if (f > f2) {
                            f = f2;
                        }
                        try {
                            JSONObject jSONObject = new JSONObject();
                            jSONObject.put("fps", f);
                            JSONObject jSONObject2 = new JSONObject();
                            jSONObject2.put(Scene.SCENE_SERVICE, key);
                            PerfData perfData = new PerfData("fps", key, jSONObject, jSONObject2, null);
                            C1285770jSG.LIZ(perfData, true);
                            JSONObject jSONObject3 = perfData.LIZLLL;
                            jSONObject3.put("refresh_rate", i);
                            if (this.a) {
                                this.a = false;
                                jSONObject3.put("device_max_refresh_rate", C1289940jYz.LIZJ);
                                if (C1289940jYz.LIZLLL) {
                                    z = false;
                                }
                                jSONObject3.put("refresh_rate_restricted", z);
                            }
                            C1284700jQX.LJI().LIZIZ(perfData);
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.b.apm.tra2.fp.FpsAggregateManger", "onTimeEvent", "java/lang/Exception", ProfileManager.VERSION);
                        }
                    }
                }
            }
        }
    }
}
