package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.NoCache;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.ss.android.ugc.aweme.ml.ab.SmartSceneReportConfig;
import kotlin.random.Random;

@NoCache
@ABKey("ml_scene_report_config")
/* renamed from: X.139s, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C200069139s {
    public static boolean LIZ;
    public static boolean LIZIZ;
    public static float LIZJ;
    public static float LIZLLL;
    public static JsonObject LJ;

    public static boolean LIZIZ() {
        if (Random.Default.nextFloat() < LIZLLL) {
            return true;
        }
        return false;
    }

    public static boolean LIZ(String str) {
        JsonElement jsonElement;
        if (!LIZ) {
            LIZ = true;
            SmartSceneReportConfig smartSceneReportConfig = (SmartSceneReportConfig) ABManager.getInstance().getValueSafely(false, "ml_scene_report_config", 31744, SmartSceneReportConfig.class, null);
            if (smartSceneReportConfig == null) {
                smartSceneReportConfig = new SmartSceneReportConfig();
            }
            LIZIZ = smartSceneReportConfig.enableUser();
            LIZJ = smartSceneReportConfig.getInitRate();
            LIZLLL = smartSceneReportConfig.getRunRate();
            LJ = smartSceneReportConfig.getScenes();
            smartSceneReportConfig.toString();
        }
        if (!LIZIZ) {
            return false;
        }
        JsonObject jsonObject = LJ;
        if (jsonObject == null || ((jsonElement = jsonObject.get(str)) != null && jsonElement.getAsInt() == 1)) {
            return true;
        }
        return false;
    }
}
