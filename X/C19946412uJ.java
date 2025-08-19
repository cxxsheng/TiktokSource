package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.ml.infra.FeatureSensorTypeConfig;
import com.ss.android.ugc.aweme.ml.infra.InputFeaturesConfig;
import com.ss.android.ugc.aweme.ml.infra.SmartSceneConfig;
import com.ss.ugc.clientai.core.api.SmartInputData;
import com.ss.ugc.clientai.core.api.SmartServiceConfig;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.12uJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C19946412uJ extends C19948612uf {
    public static final C19946412uJ b = new C19946412uJ();

    @Override // X.C19948612uf
    public final void LIZLLL(SmartServiceConfig config, SmartInputData inputData) throws JSONException {
        InputFeaturesConfig features;
        FeatureSensorTypeConfig fTypeSensor;
        JSONObject jSONObject;
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(inputData, "inputData");
        SmartSceneConfig smartSceneConfigLJIIJJI = C199875132g.LJIIJJI(config);
        if (smartSceneConfigLJIIJJI == null || (features = smartSceneConfigLJIIJJI.getFeatures()) == null || (fTypeSensor = features.getFTypeSensor()) == null || !fTypeSensor.getEnable()) {
            return;
        }
        Map<String, Object> mapLIZLLL = inputData.LIZLLL();
        int range = fTypeSensor.getRange();
        int sampleStep = fTypeSensor.getSampleStep();
        if (range > 0) {
            jSONObject = new JSONObject();
            try {
                jSONObject.put("range", range);
                jSONObject.put("sample_step", sampleStep);
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ml.fea.pro16.bas1.typ3", "fil1fea1", "org/json/JSONException", ProfileManager.VERSION);
            }
        } else {
            jSONObject = null;
        }
        List<String> subTypeList = fTypeSensor.getSubTypeList();
        if (subTypeList != null) {
            for (String str : subTypeList) {
                Object objLJFF = b.LJFF(str, jSONObject);
                if (objLJFF != null) {
                    mapLIZLLL.put(str, objLJFF);
                }
            }
        }
    }

    @Override // X.C19948612uf
    public final Object LJFF(String featureName, JSONObject jSONObject) {
        Intrinsics.checkNotNullParameter(featureName, "featureName");
        int iHashCode = featureName.hashCode();
        if (iHashCode != -1136805799) {
            if (iHashCode != 159209988) {
                if (iHashCode == 1508062222 && featureName.equals("gyroscopes")) {
                    return C199930134j.LIZ("gyroscope", jSONObject);
                }
                return null;
            }
            if (featureName.equals("accelerometers")) {
                return C199930134j.LIZ("accelerometer", jSONObject);
            }
            return null;
        }
        if (featureName.equals("linear_accelerations")) {
            return C199930134j.LIZ("linear_acceleration", jSONObject);
        }
        return null;
    }
}
