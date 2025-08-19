package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.jarvis.core.scene.SceneMonitor;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.Collections;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0ikg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1258750ikg extends SceneMonitor {
    public static final C1258750ikg h = new C1258750ikg();
    public String g = "";

    @Override // com.bytedance.jarvis.core.scene.SceneMonitor
    public final int LIZLLL() {
        return 400;
    }

    @Override // com.bytedance.jarvis.core.scene.SceneMonitor
    public final List<String> LIZIZ() {
        return Collections.singletonList("cprf_jarvis_sampling");
    }

    @Override // com.bytedance.jarvis.core.scene.SceneMonitor
    public final JSONObject LJII(String str) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("feedback_id", this.g);
            return jSONObject;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.ja.co.sce.mon.FeedbackMonitor", "onDeliveryExtra", "java/lang/Exception", ProfileManager.VERSION);
            return jSONObject;
        }
    }
}
