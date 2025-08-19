package X;

import com.bytedance.ies.abmock.ABManager;
import com.ss.android.ugc.aweme.ml.impl.weak_net.SmartWeakNetPredictConfig;
import com.ss.android.ugc.aweme.ml.infra.SmartSceneConfig;

/* renamed from: X.12zR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C19978212zR {
    public static final C19978812zX LIZ = new C19968312xq() { // from class: X.12zX
        public static final /* synthetic */ int l = 0;

        @Override // X.C19968312xq
        public final SmartSceneConfig LJIJI() {
            if (!C19980312zm.LIZIZ) {
                C19980312zm.LIZ = (SmartWeakNetPredictConfig) ABManager.getInstance().getValueSafely(true, "smart_weak_net_predict_service", 31744, SmartWeakNetPredictConfig.class, null);
                C19980312zm.LIZIZ = true;
            }
            SmartWeakNetPredictConfig smartWeakNetPredictConfig = C19980312zm.LIZ;
            if (smartWeakNetPredictConfig == null) {
                return null;
            }
            return smartWeakNetPredictConfig;
        }
    };
}
