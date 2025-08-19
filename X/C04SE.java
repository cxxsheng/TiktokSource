package X;

import androidx.lifecycle.LiveData;
import com.bytedance.android.live.strategy.api.IStrategyService;
import com.bytedance.android.live.utility.ServiceManager;
import java.util.LinkedHashMap;
import java.util.Map;

/* renamed from: X.04SE, reason: invalid class name */
/* loaded from: classes23.dex */
public final class C04SE {
    public static Map LIZ() {
        LiveData factor$default;
        Map map;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        IStrategyService iStrategyService = (IStrategyService) ServiceManager.getService(IStrategyService.class);
        if (iStrategyService != null && (factor$default = IStrategyService.DefaultImpls.getFactor$default(iStrategyService, "drawer_preview_autoplay", linkedHashMap, true, false, 8, null)) != null && (map = (Map) factor$default.getValue()) != null) {
            return map;
        }
        return linkedHashMap;
    }
}
