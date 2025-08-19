package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feature.api.MLDataCenterService;
import com.ss.android.ugc.aweme.ml.infra.FeatureCombineTypeConfig;
import com.ss.android.ugc.aweme.ml.infra.InputFeaturesConfig;
import com.ss.android.ugc.aweme.ml.infra.SmartSceneConfig;
import com.ss.ugc.clientai.core.api.SmartInputData;
import com.ss.ugc.clientai.core.api.SmartServiceConfig;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.12tK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C19940312tK extends C19948612uf {
    public static final C19940312tK b = new C19940312tK();
    public static final ConcurrentHashMap<String, C19940412tL> c = new ConcurrentHashMap<>();

    @Override // X.C19948612uf
    public final void LIZJ(SmartServiceConfig config) {
        InputFeaturesConfig features;
        FeatureCombineTypeConfig fTypeCombine;
        Intrinsics.checkNotNullParameter(config, "config");
        SmartSceneConfig smartSceneConfigLJIIJJI = C199875132g.LJIIJJI(config);
        if (smartSceneConfigLJIIJJI != null && (features = smartSceneConfigLJIIJJI.getFeatures()) != null && (fTypeCombine = features.getFTypeCombine()) != null && fTypeCombine.getEnable()) {
            c.put(config.a, new C19940412tL(config));
            MLDataCenterService.Companion.getClass();
            C19940212tJ.LIZ.addSceneModelConfig(C19950212uv.LIZ(config));
        }
    }

    @Override // X.C19948612uf
    public final void LIZLLL(SmartServiceConfig config, SmartInputData inputData) {
        InputFeaturesConfig features;
        FeatureCombineTypeConfig fTypeCombine;
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(inputData, "inputData");
        SmartSceneConfig smartSceneConfigLJIIJJI = C199875132g.LJIIJJI(config);
        if (smartSceneConfigLJIIJJI != null && (features = smartSceneConfigLJIIJJI.getFeatures()) != null && (fTypeCombine = features.getFTypeCombine()) != null && fTypeCombine.getEnable() && fTypeCombine.getRange() > 0) {
            C19940412tL c19940412tL = c.get(config.a);
            if (c19940412tL == null) {
                return;
            }
            c19940412tL.LIZ();
            int range = fTypeCombine.getRange();
            ArrayList<C19936312sg> arrayListLIZIZ = c19940412tL.LIZIZ(range, fTypeCombine.getRangeExcludeThis());
            Map<String, Object> mapLIZLLL = inputData.LIZLLL();
            Iterator<C19936312sg> it = arrayListLIZIZ.iterator();
            Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
            while (it.hasNext()) {
                C19936312sg next = it.next();
                range--;
                if (next != null) {
                    synchronized (next) {
                        for (Map.Entry<String, Object> entry : next.LIZLLL.entrySet()) {
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append(range);
                            sb.append('-');
                            sb.append(entry.getKey());
                            mapLIZLLL.put(StringBuilderCache.release(sb), entry.getValue());
                        }
                    }
                }
            }
        }
    }
}
