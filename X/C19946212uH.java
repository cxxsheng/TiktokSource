package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.plato.business.experience.v2sequence.core.p024interface.FantaSequenceFeatureProvider;
import com.ss.android.ugc.aweme.feed.plato.business.experience.v2sequence.core.p024interface.FantaSequenceFeatureProviderImpl;
import com.ss.android.ugc.aweme.ml.infra.FeatureFantaSingleTypeConfig;
import com.ss.android.ugc.aweme.ml.infra.InputFeaturesConfig;
import com.ss.android.ugc.aweme.ml.infra.SmartSceneConfig;
import com.ss.ugc.clientai.core.api.SmartInputData;
import com.ss.ugc.clientai.core.api.SmartServiceConfig;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.12uH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C19946212uH extends C19948612uf {
    public static final C19946212uH b = new C19946212uH();
    public static boolean c = true;

    @Override // X.C19948612uf
    public final void LIZJ(SmartServiceConfig config) {
        InputFeaturesConfig features;
        FeatureFantaSingleTypeConfig fTypeFantaSingle;
        Intrinsics.checkNotNullParameter(config, "config");
        SmartSceneConfig smartSceneConfigLJIIJJI = C199875132g.LJIIJJI(config);
        if (smartSceneConfigLJIIJJI != null && (features = smartSceneConfigLJIIJJI.getFeatures()) != null && (fTypeFantaSingle = features.getFTypeFantaSingle()) != null && fTypeFantaSingle.getEnable() && c) {
            c = false;
        }
    }

    @Override // X.C19948612uf
    public final Object LJFF(String featureName, JSONObject jSONObject) {
        C885903Rm c885903RmLIZ;
        Intrinsics.checkNotNullParameter(featureName, "featureName");
        FantaSequenceFeatureProvider fantaSequenceFeatureProviderLIZLLL = FantaSequenceFeatureProviderImpl.LIZLLL();
        if (fantaSequenceFeatureProviderLIZLLL != null) {
            c885903RmLIZ = fantaSequenceFeatureProviderLIZLLL.LIZ(featureName);
        } else {
            c885903RmLIZ = null;
        }
        if (c885903RmLIZ instanceof C885903Rm) {
            return c885903RmLIZ.LIZIZ;
        }
        return c885903RmLIZ;
    }

    @Override // X.C19948612uf
    public final void LIZLLL(SmartServiceConfig config, SmartInputData inputData) {
        InputFeaturesConfig features;
        FeatureFantaSingleTypeConfig fTypeFantaSingle;
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(inputData, "inputData");
        SmartSceneConfig smartSceneConfigLJIIJJI = C199875132g.LJIIJJI(config);
        if (smartSceneConfigLJIIJJI == null || (features = smartSceneConfigLJIIJJI.getFeatures()) == null || (fTypeFantaSingle = features.getFTypeFantaSingle()) == null || !fTypeFantaSingle.getEnable()) {
            return;
        }
        Map<String, Object> mapLIZLLL = inputData.LIZLLL();
        List<String> subTypeList = fTypeFantaSingle.getSubTypeList();
        if (subTypeList != null) {
            for (String str : subTypeList) {
                Object objLJFF = b.LJFF(str, null);
                if (objLJFF != null) {
                    mapLIZLLL.put(str, objLJFF);
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("fillFeatures key:");
                sb.append(str);
                sb.append(" value:");
                sb.append(objLJFF);
                StringBuilderCache.release(sb);
            }
        }
    }
}
