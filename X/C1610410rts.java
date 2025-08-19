package X;

import androidx.lifecycle.LiveData;
import com.bytedance.android.live.strategy.api.IStrategyService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.config.LIVE_DIGG_SCORE_DEGRADE_CONFIG;
import com.bytedance.android.livesdk.utils.DeviceScoreHelper;
import java.util.LinkedHashMap;
import java.util.Map;

/* renamed from: X.0rts, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1610410rts {
    public static final /* synthetic */ int LIZ = 0;

    public static boolean LIZ(boolean z) {
        boolean zBooleanValue;
        LiveData factor$default;
        Map map;
        Boolean bool;
        double score = DeviceScoreHelper.getScore(z);
        LIVE_DIGG_SCORE_DEGRADE_CONFIG live_digg_score_degrade_config = LIVE_DIGG_SCORE_DEGRADE_CONFIG.INSTANCE;
        if (score >= live_digg_score_degrade_config.getValue().getEnableLowScoreLimit() && score <= live_digg_score_degrade_config.getValue().getEnableHighScoreLimit() && live_digg_score_degrade_config.getValue().getHideOtherDiggAnimation()) {
            zBooleanValue = true;
        } else {
            zBooleanValue = false;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        IStrategyService iStrategyService = (IStrategyService) ServiceManager.getService(IStrategyService.class);
        if (iStrategyService != null && (factor$default = IStrategyService.DefaultImpls.getFactor$default(iStrategyService, "live_ui_degrade", linkedHashMap, false, false, 12, null)) != null && (map = (Map) factor$default.getValue()) != null && (bool = (Boolean) map.get("digg_hide")) != null) {
            zBooleanValue = bool.booleanValue();
        }
        if (!z && zBooleanValue) {
            return true;
        }
        return false;
    }
}
