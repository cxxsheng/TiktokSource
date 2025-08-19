package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.ml.api.ISmartHARService;
import com.ss.android.ugc.aweme.ml.api.SmartHARService;
import com.ss.android.ugc.aweme.ml.infra.FeatureHarTypeConfig;
import com.ss.android.ugc.aweme.ml.infra.InputFeaturesConfig;
import com.ss.android.ugc.aweme.ml.infra.SmartSceneConfig;
import com.ss.ugc.clientai.core.api.SmartInputData;
import com.ss.ugc.clientai.core.api.SmartServiceConfig;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.12vT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C19953612vT extends C19948612uf {
    public static final C19953612vT b = new C19953612vT();

    @Override // X.C19948612uf
    public final Object LJFF(String featureName, JSONObject jSONObject) {
        Intrinsics.checkNotNullParameter(featureName, "featureName");
        if (Intrinsics.areEqual(featureName, "cur_har")) {
            SmartHARService.Companion.getClass();
            return Integer.valueOf(C135L.LIZ.getLastStatus());
        }
        return null;
    }

    @Override // X.C19948612uf
    public final void LIZLLL(SmartServiceConfig config, SmartInputData inputData) {
        InputFeaturesConfig features;
        FeatureHarTypeConfig fTypeHar;
        int iIntValue;
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(inputData, "inputData");
        SmartSceneConfig smartSceneConfigLJIIJJI = C199875132g.LJIIJJI(config);
        if (smartSceneConfigLJIIJJI == null || (features = smartSceneConfigLJIIJJI.getFeatures()) == null || (fTypeHar = features.getFTypeHar()) == null || !fTypeHar.getEnable()) {
            return;
        }
        C1219100hij c1219100hij = SmartHARService.Companion;
        c1219100hij.getClass();
        ISmartHARService iSmartHARService = C135L.LIZ;
        if (iSmartHARService.enable()) {
            Map<String, Object> mapLIZLLL = inputData.LIZLLL();
            c1219100hij.getClass();
            mapLIZLLL.put("cur_har", Integer.valueOf(iSmartHARService.getLastStatus()));
            int range = fTypeHar.getRange();
            if (range > 0) {
                c1219100hij.getClass();
                int i = 1;
                mapLIZLLL.put("last_n_har", Integer.valueOf(iSmartHARService.getLastRangeMostStatus(range, true)));
                c1219100hij.getClass();
                List<Integer> lastRangeStatus = iSmartHARService.getLastRangeStatus(range, true);
                while (true) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("har_");
                    sb.append(i);
                    String strRelease = StringBuilderCache.release(sb);
                    if (lastRangeStatus != null) {
                        iIntValue = lastRangeStatus.get(i - 1).intValue();
                    } else {
                        iIntValue = 0;
                    }
                    mapLIZLLL.put(strRelease, Integer.valueOf(iIntValue));
                    if (i != range) {
                        i++;
                    } else {
                        return;
                    }
                }
            }
        }
    }
}
