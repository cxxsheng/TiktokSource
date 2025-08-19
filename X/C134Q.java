package X;

import com.ss.android.ugc.aweme.ml.infra.FeaturePhoneTypeConfig;
import com.ss.android.ugc.aweme.ml.infra.InputFeaturesConfig;
import com.ss.android.ugc.aweme.ml.infra.SmartSceneConfig;
import com.ss.ugc.clientai.core.api.SmartInputData;
import com.ss.ugc.clientai.core.api.SmartServiceConfig;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.134Q, reason: invalid class name */
/* loaded from: classes36.dex */
public final class C134Q extends C19948612uf {
    public static final C134Q b = new C134Q();

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:4:0x0012  */
    /* JADX WARN: Removed duplicated region for block: B:600:0x0cd2 A[PHI: r0
      0x0cd2: PHI (r0v404 java.lang.String) = (r0v46 java.lang.String), (r0v408 java.lang.String) binds: [B:598:0x0cce, B:185:0x03e4] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0025  */
    @Override // X.C19948612uf
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LJFF(java.lang.String r10, org.json.JSONObject r11) {
        /*
            Method dump skipped, instructions count: 4328
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C134Q.LJFF(java.lang.String, org.json.JSONObject):java.lang.Object");
    }

    @Override // X.C19948612uf
    public final void LIZLLL(SmartServiceConfig config, SmartInputData inputData) {
        InputFeaturesConfig features;
        FeaturePhoneTypeConfig fTypePhone;
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(inputData, "inputData");
        SmartSceneConfig smartSceneConfigLJIIJJI = C199875132g.LJIIJJI(config);
        if (smartSceneConfigLJIIJJI == null || (features = smartSceneConfigLJIIJJI.getFeatures()) == null || (fTypePhone = features.getFTypePhone()) == null || !fTypePhone.getEnable()) {
            return;
        }
        Map<String, Object> mapLIZLLL = inputData.LIZLLL();
        List<String> subTypeList = fTypePhone.getSubTypeList();
        if (subTypeList != null) {
            for (String str : subTypeList) {
                Object objLJFF = b.LJFF(str, null);
                if (objLJFF != null) {
                    mapLIZLLL.put(str, objLJFF);
                }
            }
        }
    }
}
