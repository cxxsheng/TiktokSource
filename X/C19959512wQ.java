package X;

import com.ss.android.ugc.aweme.ml.api.IMLCommonService;
import com.ss.android.ugc.aweme.ml.api.MLCommonService;
import com.ss.android.ugc.aweme.ml.infra.FeatureMyPageTypeConfig;
import com.ss.android.ugc.aweme.ml.infra.InputFeaturesConfig;
import com.ss.android.ugc.aweme.ml.infra.SmartSceneConfig;
import com.ss.ugc.clientai.core.api.SmartServiceConfig;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.12wQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C19959512wQ extends C19948612uf implements InterfaceC19936012sd {
    public static final C19959512wQ b = new C19959512wQ();
    public static boolean c = true;

    @Override // X.C19948612uf
    public final Object LJFF(String featureName, JSONObject jSONObject) {
        Intrinsics.checkNotNullParameter(featureName, "featureName");
        return null;
    }

    @Override // X.C19948612uf
    public final void LIZJ(SmartServiceConfig config) {
        InputFeaturesConfig features;
        FeatureMyPageTypeConfig fTypeMyPage;
        Intrinsics.checkNotNullParameter(config, "config");
        SmartSceneConfig smartSceneConfigLJIIJJI = C199875132g.LJIIJJI(config);
        if (smartSceneConfigLJIIJJI != null && (features = smartSceneConfigLJIIJJI.getFeatures()) != null && (fTypeMyPage = features.getFTypeMyPage()) != null && fTypeMyPage.getEnable()) {
            if (c) {
                c = false;
                C19959912wU c19959912wU = C19960112wW.LIZIZ;
                C19959912wU.LIZ();
                C19960112wW.LJFF = true;
                C595102Dq.LIZ().LJIIJ(C19959612wR.a);
                MLCommonService.Companion.getClass();
                IMLCommonService iMLCommonService = C03W1.LIZ;
                C19959512wQ c19959512wQ = b;
                iMLCommonService.addCommonEventListener("app_enter_background", c19959512wQ);
                iMLCommonService.addCommonEventListener("enter_my_tab", c19959512wQ);
                iMLCommonService.addCommonEventListener("my_detail_slide", c19959512wQ);
                iMLCommonService.addCommonEventListener("exit_my_detail", c19959512wQ);
                iMLCommonService.addCommonEventListener("my_detail_load_more", c19959512wQ);
            }
            if (fTypeMyPage.containSubType("track")) {
                C19960112wW.LJI = true;
            }
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:17:0x008c  */
    @Override // X.InterfaceC19936012sd
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void onSmartCommonEvent(java.lang.String r21, X.C19948512ue r22) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 908
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C19959512wQ.onSmartCommonEvent(java.lang.String, X.12ue):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:72:0x0716  */
    /* JADX WARN: Type inference failed for: r7v1, types: [boolean, int] */
    @Override // X.C19948612uf
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZLLL(com.ss.ugc.clientai.core.api.SmartServiceConfig r21, com.ss.ugc.clientai.core.api.SmartInputData r22) {
        /*
            Method dump skipped, instructions count: 1866
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C19959512wQ.LIZLLL(com.ss.ugc.clientai.core.api.SmartServiceConfig, com.ss.ugc.clientai.core.api.SmartInputData):void");
    }
}
