package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.ss.android.ugc.aweme.live.experiments.LivePreviewPredictConfig;
import java.util.List;
import kotlin.jvm.JvmStatic;

@ABKey("live_ai_preview_predict_config")
/* renamed from: X.0Zsq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C917850Zsq {
    public static final LivePreviewPredictConfig LIZ;

    static {
        LivePreviewPredictConfig livePreviewPredictConfig = new LivePreviewPredictConfig();
        LivePreviewPredictConfig livePreviewPredictConfig2 = (LivePreviewPredictConfig) ABManager.getInstance().getValueSafely(true, "live_ai_preview_predict_config", 31744, LivePreviewPredictConfig.class, livePreviewPredictConfig);
        if (livePreviewPredictConfig2 != null) {
            livePreviewPredictConfig = livePreviewPredictConfig2;
        }
        LIZ = livePreviewPredictConfig;
    }

    @JvmStatic
    public static final boolean LIZ(String str) {
        List<String> enableTabNameListForLoadmore;
        if (str == null) {
            return false;
        }
        LivePreviewPredictConfig livePreviewPredictConfig = LIZ;
        if (!livePreviewPredictConfig.getEnableLoadmorePredict() || (enableTabNameListForLoadmore = livePreviewPredictConfig.getEnableTabNameListForLoadmore()) == null || !enableTabNameListForLoadmore.contains(str)) {
            return false;
        }
        return true;
    }

    @JvmStatic
    public static final boolean LIZIZ(String str) {
        List<String> enableTabNameListForPrepageSelected;
        if (str == null) {
            return false;
        }
        LivePreviewPredictConfig livePreviewPredictConfig = LIZ;
        if (!livePreviewPredictConfig.getEnablePrepageSelectedPredict() || (enableTabNameListForPrepageSelected = livePreviewPredictConfig.getEnableTabNameListForPrepageSelected()) == null || !enableTabNameListForPrepageSelected.contains(str)) {
            return false;
        }
        return true;
    }
}
