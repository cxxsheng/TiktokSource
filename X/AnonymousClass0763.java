package X;

import androidx.lifecycle.LiveData;
import com.bytedance.android.live.GsonHelper;
import com.bytedance.android.live.strategy.api.IStrategyService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdkapi.strategy.StrategyConvertHelper;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0763, reason: invalid class name */
/* loaded from: classes34.dex */
public final class AnonymousClass0763 {
    public static C1946907dA LIZ() {
        Map<String, String> map;
        LiveData factor;
        Object c1946907dA = new C1946907dA(0, "", 0L);
        Map<String, String> map2 = StrategyConvertHelper.LIZ;
        try {
            IStrategyService iStrategyService = (IStrategyService) ServiceManager.getService(IStrategyService.class);
            if (iStrategyService == null || (factor = iStrategyService.getFactor("live_player_rec_resolution_tips", (String) StrategyConvertHelper.LIZ, true, true)) == null || (map = (Map) factor.getValue()) == null) {
                map = StrategyConvertHelper.LIZ;
            }
            if (!Intrinsics.areEqual(map, StrategyConvertHelper.LIZ) && map.hashCode() != 0) {
                ConcurrentHashMap<Integer, Object> concurrentHashMap = StrategyConvertHelper.LIZIZ;
                if (concurrentHashMap.containsKey(Integer.valueOf(map.hashCode()))) {
                    c1946907dA = concurrentHashMap.get(Integer.valueOf(map.hashCode()));
                } else {
                    Object objFromJson = GsonHelper.get().fromJson(new Gson().toJson(map), C1946907dA.class);
                    concurrentHashMap.put(Integer.valueOf(map.hashCode()), objFromJson);
                    c1946907dA = objFromJson;
                }
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.liv4.str.str23", "gobstr3vabgs", "java/lang/Exception", ProfileManager.VERSION);
        }
        return (C1946907dA) c1946907dA;
    }
}
