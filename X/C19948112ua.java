package X;

import com.ss.android.ugc.aweme.ml.infra.FeatureTimeWindowTypeConfig;
import com.ss.android.ugc.aweme.ml.infra.InputFeaturesConfig;
import com.ss.android.ugc.aweme.ml.infra.SmartSceneConfig;
import com.ss.ugc.clientai.core.api.SmartInputData;
import com.ss.ugc.clientai.core.api.SmartServiceConfig;
import java.util.List;
import java.util.Map;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.12ua, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C19948112ua extends C19948612uf {
    public static boolean c;
    public static final C19948112ua b = new C19948112ua();
    public static final String[] d = {"block_cnt", "block_wait_time"};

    @Override // X.C19948612uf
    public final void LIZJ(SmartServiceConfig config) {
        InputFeaturesConfig features;
        FeatureTimeWindowTypeConfig fTypeTimeWindow;
        Intrinsics.checkNotNullParameter(config, "config");
        SmartSceneConfig smartSceneConfigLJIIJJI = C199875132g.LJIIJJI(config);
        if (smartSceneConfigLJIIJJI != null && (features = smartSceneConfigLJIIJJI.getFeatures()) != null && (fTypeTimeWindow = features.getFTypeTimeWindow()) != null && fTypeTimeWindow.getEnable()) {
            C19948412ud.LIZIZ.getClass();
            C19948412ud.LIZJ = true;
            C595102Dq.LIZ().LJIIJ(C19948312uc.a);
        }
    }

    @Override // X.C19948612uf
    public final Object LJFF(String feature, JSONObject jSONObject) {
        Intrinsics.checkNotNullParameter(feature, "feature");
        if (ArraysKt___ArraysKt.contains(d, feature)) {
            return Float.valueOf(C19948712ug.LIZJ(C19948412ud.LIZIZ, feature, 0.0f));
        }
        return null;
    }

    @Override // X.C19948612uf
    public final void LIZLLL(SmartServiceConfig config, SmartInputData inputData) {
        InputFeaturesConfig features;
        FeatureTimeWindowTypeConfig fTypeTimeWindow;
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(inputData, "inputData");
        SmartSceneConfig smartSceneConfigLJIIJJI = C199875132g.LJIIJJI(config);
        if (smartSceneConfigLJIIJJI == null || (features = smartSceneConfigLJIIJJI.getFeatures()) == null || (fTypeTimeWindow = features.getFTypeTimeWindow()) == null || !fTypeTimeWindow.getEnable()) {
            return;
        }
        List<String> subTypeList = fTypeTimeWindow.getSubTypeList();
        if (subTypeList == null) {
            subTypeList = CollectionsKt__CollectionsKt.emptyList();
        }
        subTypeList.contains("all");
        Map<String, Object> mapLIZLLL = inputData.LIZLLL();
        for (String str : d) {
            mapLIZLLL.put(str, Float.valueOf(C19948712ug.LIZJ(C19948412ud.LIZIZ, str, 0.0f)));
        }
    }
}
