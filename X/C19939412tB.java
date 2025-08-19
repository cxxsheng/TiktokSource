package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.portrait.api.PortraitCenterService;
import com.ss.android.portrait.api.PortraitType;
import com.ss.android.ugc.aweme.ml.infra.FeaturePortraitTypeConfig;
import com.ss.android.ugc.aweme.ml.infra.InputFeaturesConfig;
import com.ss.android.ugc.aweme.ml.infra.SmartSceneConfig;
import com.ss.ugc.clientai.core.api.SmartInputData;
import com.ss.ugc.clientai.core.api.SmartServiceConfig;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.12tB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C19939412tB extends C19948612uf {
    public static final C19939412tB b = new C19939412tB();

    @Override // X.C19948612uf
    public final void LIZJ(SmartServiceConfig config) {
        InputFeaturesConfig features;
        Intrinsics.checkNotNullParameter(config, "config");
        SmartSceneConfig smartSceneConfigLJIIJJI = C199875132g.LJIIJJI(config);
        if (smartSceneConfigLJIIJJI != null && (features = smartSceneConfigLJIIJJI.getFeatures()) != null) {
            features.getFTypePortrait();
        }
    }

    public static PortraitType LJIIJJI(JSONObject jSONObject) {
        PortraitType portraitType = PortraitType.USER;
        if (jSONObject != null) {
            Object objOpt = jSONObject.opt("portraitType");
            if (objOpt != null || (objOpt = jSONObject.opt("portrait_type")) != null) {
                String string = objOpt.toString();
                Locale locale = Locale.getDefault();
                Intrinsics.checkNotNullExpressionValue(locale, "getDefault(...)");
                String lowerCase = string.toLowerCase(locale);
                Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                if (!Intrinsics.areEqual(lowerCase, UGCMonitor.TYPE_VIDEO) && !Intrinsics.areEqual(objOpt, Integer.valueOf(PortraitType.VIDEO.getType()))) {
                    if (Intrinsics.areEqual(lowerCase, "all") || Intrinsics.areEqual(objOpt, Integer.valueOf(PortraitType.ALL.getType()))) {
                        return PortraitType.ALL;
                    }
                    return portraitType;
                }
                return PortraitType.VIDEO;
            }
            return portraitType;
        }
        return portraitType;
    }

    public final boolean LJIIJ(String featureName, PortraitType type) {
        Intrinsics.checkNotNullParameter(featureName, "featureName");
        Intrinsics.checkNotNullParameter(type, "type");
        PortraitCenterService.LJIIJ.getClass();
        return C19929112rW.LIZ().LIZ(featureName, type);
    }

    @Override // X.C19948612uf
    public final void LIZLLL(SmartServiceConfig config, SmartInputData inputData) {
        InputFeaturesConfig features;
        FeaturePortraitTypeConfig fTypePortrait;
        String strategyName;
        Object obj;
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(inputData, "inputData");
        SmartSceneConfig smartSceneConfigLJIIJJI = C199875132g.LJIIJJI(config);
        if (smartSceneConfigLJIIJJI == null || (features = smartSceneConfigLJIIJJI.getFeatures()) == null || (fTypePortrait = features.getFTypePortrait()) == null || !fTypePortrait.getEnable() || (strategyName = fTypePortrait.getStrategyName()) == null) {
            return;
        }
        Map<String, Object> mapLIZLLL = inputData.LIZLLL();
        PortraitCenterService.LJIIJ.getClass();
        ConcurrentHashMap<String, C1760580vo5> concurrentHashMapLJIIJ = C19929112rW.LIZ().LJIIJ(strategyName, PortraitType.USER, null);
        if (concurrentHashMapLJIIJ != null) {
            for (String str : concurrentHashMapLJIIJ.keySet()) {
                C1760580vo5 c1760580vo5 = concurrentHashMapLJIIJ.get(str);
                if (c1760580vo5 != null && (obj = c1760580vo5.LIZ) != null) {
                    mapLIZLLL.put(str, obj);
                }
            }
        }
    }

    @Override // X.C19948612uf
    public final Object LJFF(String featureName, JSONObject jSONObject) throws JSONException {
        String strRelease;
        Object objOpt;
        Integer numValueOf;
        JSONArray jSONArrayOptJSONArray;
        String strLIZIZ;
        String strLIZIZ2;
        Object objOpt2;
        Intrinsics.checkNotNullParameter(featureName, "featureName");
        Object obj = "default";
        String strLIZIZ3 = null;
        if (Intrinsics.areEqual(featureName, "batch_feature")) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("getDictFeature in featureName:");
            sb.append(featureName);
            sb.append(" params.size:");
            if (jSONObject != null) {
                numValueOf = Integer.valueOf(jSONObject.length());
            } else {
                numValueOf = null;
            }
            sb.append(numValueOf);
            StringBuilderCache.release(sb);
            if (jSONObject != null && ((objOpt2 = jSONObject.opt("strategyName")) != null || (objOpt2 = jSONObject.opt("strategy_name")) != null)) {
                obj = objOpt2;
            }
            String string = obj.toString();
            if (jSONObject != null) {
                jSONArrayOptJSONArray = jSONObject.optJSONArray("keys");
            } else {
                jSONArrayOptJSONArray = null;
            }
            JSONObject jSONObject2 = new JSONObject();
            if (jSONArrayOptJSONArray != null) {
                int length = jSONArrayOptJSONArray.length();
                for (int i = 0; i < length; i++) {
                    String strOptString = jSONArrayOptJSONArray.optString(i);
                    PortraitCenterService.LJIIJ.getClass();
                    C1760580vo5 c1760580vo5LJFF = C19929112rW.LIZ().LJFF(LJIIJJI(jSONObject), string, strOptString, jSONObject);
                    if (c1760580vo5LJFF != null) {
                        strLIZIZ2 = c1760580vo5LJFF.LIZIZ();
                    } else {
                        strLIZIZ2 = null;
                    }
                    jSONObject2.put(strOptString, strLIZIZ2);
                }
            } else if (!C19930912ro.LJI(string)) {
                PortraitCenterService.LJIIJ.getClass();
                ConcurrentHashMap<String, C1760580vo5> concurrentHashMapLJIIJ = C19929112rW.LIZ().LJIIJ(string, LJIIJJI(jSONObject), jSONObject);
                if (concurrentHashMapLJIIJ != null) {
                    for (String str : concurrentHashMapLJIIJ.keySet()) {
                        C1760580vo5 c1760580vo5 = concurrentHashMapLJIIJ.get(str);
                        if (c1760580vo5 != null) {
                            strLIZIZ = c1760580vo5.LIZIZ();
                        } else {
                            strLIZIZ = null;
                        }
                        jSONObject2.put(str, strLIZIZ);
                    }
                }
            }
            return jSONObject2;
        }
        if (jSONObject != null && ((objOpt = jSONObject.opt("strategyName")) != null || (objOpt = jSONObject.opt("strategy_name")) != null)) {
            obj = objOpt;
        }
        String string2 = obj.toString();
        PortraitCenterService.LJIIJ.getClass();
        C1760580vo5 c1760580vo5LJFF2 = C19929112rW.LIZ().LJFF(LJIIJJI(jSONObject), string2, featureName, jSONObject);
        if (c1760580vo5LJFF2 != null) {
            strLIZIZ3 = c1760580vo5LJFF2.LIZIZ();
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("getFeature strategyName:");
        sb2.append(string2);
        sb2.append(" featureName:");
        sb2.append(featureName);
        sb2.append(' ');
        if (jSONObject != null) {
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("params:");
            sb3.append(jSONObject);
            strRelease = StringBuilderCache.release(sb3);
        } else {
            strRelease = "";
        }
        sb2.append(strRelease);
        sb2.append(" value:");
        sb2.append(strLIZIZ3);
        StringBuilderCache.release(sb2);
        return strLIZIZ3;
    }
}
