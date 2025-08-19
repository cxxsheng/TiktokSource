package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.ml.infra.FeatureRiskDetectConfig;
import com.ss.android.ugc.aweme.ml.infra.InputFeaturesConfig;
import com.ss.android.ugc.aweme.ml.infra.SmartSceneConfig;
import com.ss.ugc.clientai.core.api.SmartInputData;
import com.ss.ugc.clientai.core.api.SmartServiceConfig;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.13F8, reason: invalid class name */
/* loaded from: classes36.dex */
public final class C13F8 extends C19948612uf {
    public static final C13F8 b = new C13F8();
    public static boolean c = true;

    @Override // X.C19948612uf
    public final void LIZJ(SmartServiceConfig config) {
        InputFeaturesConfig features;
        FeatureRiskDetectConfig fTypeRiskDetect;
        Intrinsics.checkNotNullParameter(config, "config");
        SmartSceneConfig smartSceneConfigLJIIJJI = C199875132g.LJIIJJI(config);
        if (smartSceneConfigLJIIJJI != null && (features = smartSceneConfigLJIIJJI.getFeatures()) != null && (fTypeRiskDetect = features.getFTypeRiskDetect()) != null && fTypeRiskDetect.getEnable() && c) {
            c = false;
        }
    }

    @Override // X.C19948612uf
    public final void LIZLLL(SmartServiceConfig config, SmartInputData inputData) {
        InputFeaturesConfig features;
        FeatureRiskDetectConfig fTypeRiskDetect;
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(inputData, "inputData");
        SmartSceneConfig smartSceneConfigLJIIJJI = C199875132g.LJIIJJI(config);
        if (smartSceneConfigLJIIJJI != null && (features = smartSceneConfigLJIIJJI.getFeatures()) != null && (fTypeRiskDetect = features.getFTypeRiskDetect()) != null && fTypeRiskDetect.getEnable()) {
            Map<String, Object> mapLIZLLL = inputData.LIZLLL();
            List<String> subTypeList = fTypeRiskDetect.getSubTypeList();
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

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:89:0x01c9 A[Catch: all -> 0x024f, TryCatch #3 {all -> 0x024f, blocks: (B:71:0x0149, B:73:0x0170, B:75:0x0176, B:77:0x0190, B:78:0x0198, B:80:0x019e, B:85:0x01af, B:87:0x01be, B:89:0x01c9, B:91:0x01cf, B:86:0x01ba), top: B:117:0x0149 }] */
    @Override // X.C19948612uf
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LJFF(java.lang.String r15, org.json.JSONObject r16) {
        /*
            Method dump skipped, instructions count: 620
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C13F8.LJFF(java.lang.String, org.json.JSONObject):java.lang.Object");
    }
}
