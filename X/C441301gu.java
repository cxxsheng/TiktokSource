package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import java.util.Map;
import org.json.JSONObject;

/* renamed from: X.01gu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C441301gu {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(String str, String str2, Map map) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("type", str);
            if (str2 != null) {
                jSONObject.put(Scene.SCENE_SERVICE, str2);
            }
            if (map != null) {
                for (Map.Entry entry : map.entrySet()) {
                    jSONObject.put(entry.getKey().toString(), entry.getValue());
                }
            }
            C1002310c54.LIZLLL("life_groupon_search_text_refresh_event", jSONObject);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.lo.aw.groupon.bi.f.ta.mob.gro60", "senseareftam", "java/lang/Exception", ProfileManager.VERSION);
        }
    }
}
