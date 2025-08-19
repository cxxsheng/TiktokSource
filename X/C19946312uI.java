package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.plato.business.experience.v2sequence.core.p024interface.FantaSequenceFeatureProvider;
import com.ss.android.ugc.aweme.feed.plato.business.experience.v2sequence.core.p024interface.FantaSequenceFeatureProviderImpl;
import com.ss.android.ugc.aweme.ml.infra.FeatureFantaSeqTypeConfig;
import com.ss.android.ugc.aweme.ml.infra.InputFeaturesConfig;
import com.ss.android.ugc.aweme.ml.infra.SmartSceneConfig;
import com.ss.ugc.clientai.core.api.SmartInputData;
import com.ss.ugc.clientai.core.api.SmartServiceConfig;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.12uI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C19946312uI extends C19948612uf {
    public static final C19946312uI b = new C19946312uI();
    public static boolean c = true;

    @Override // X.C19948612uf
    public final void LIZJ(SmartServiceConfig config) {
        InputFeaturesConfig features;
        FeatureFantaSeqTypeConfig fTypeFantaSeq;
        Intrinsics.checkNotNullParameter(config, "config");
        SmartSceneConfig smartSceneConfigLJIIJJI = C199875132g.LJIIJJI(config);
        if (smartSceneConfigLJIIJJI != null && (features = smartSceneConfigLJIIJJI.getFeatures()) != null && (fTypeFantaSeq = features.getFTypeFantaSeq()) != null && fTypeFantaSeq.getEnable() && c) {
            c = false;
        }
    }

    @Override // X.C19948612uf
    public final Object LJFF(String featureName, JSONObject jSONObject) {
        Intrinsics.checkNotNullParameter(featureName, "featureName");
        if (jSONObject != null && jSONObject.optBoolean("create")) {
            FantaSequenceFeatureProvider fantaSequenceFeatureProviderLIZLLL = FantaSequenceFeatureProviderImpl.LIZLLL();
            if (fantaSequenceFeatureProviderLIZLLL != null) {
                return fantaSequenceFeatureProviderLIZLLL.LIZIZ(featureName);
            }
            return null;
        }
        FantaSequenceFeatureProvider fantaSequenceFeatureProviderLIZLLL2 = FantaSequenceFeatureProviderImpl.LIZLLL();
        if (fantaSequenceFeatureProviderLIZLLL2 != null) {
            return fantaSequenceFeatureProviderLIZLLL2.LIZJ(featureName);
        }
        return null;
    }

    @Override // X.C19948612uf
    public final void LIZLLL(SmartServiceConfig config, SmartInputData inputData) throws JSONException {
        InputFeaturesConfig features;
        FeatureFantaSeqTypeConfig fTypeFantaSeq;
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(inputData, "inputData");
        SmartSceneConfig smartSceneConfigLJIIJJI = C199875132g.LJIIJJI(config);
        if (smartSceneConfigLJIIJJI == null || (features = smartSceneConfigLJIIJJI.getFeatures()) == null || (fTypeFantaSeq = features.getFTypeFantaSeq()) == null || !fTypeFantaSeq.getEnable()) {
            return;
        }
        Map<String, Object> mapLIZLLL = inputData.LIZLLL();
        JSONObject jSONObject = new JSONObject();
        if (fTypeFantaSeq.getCreateMode()) {
            jSONObject.putOpt("create", Boolean.TRUE);
        }
        List<String> subTypeList = fTypeFantaSeq.getSubTypeList();
        if (subTypeList != null) {
            for (String str : subTypeList) {
                Object objLJFF = b.LJFF(str, jSONObject);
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
