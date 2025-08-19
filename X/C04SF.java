package X;

import com.bytedance.android.live.feature.api.IFeatureService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

/* renamed from: X.04SF, reason: invalid class name */
/* loaded from: classes23.dex */
public final class C04SF {
    public static final List<Long> LIZ = new ArrayList();
    public static Disposable LIZIZ;
    public static Disposable LIZJ;
    public static volatile long LIZLLL;

    public static void LIZ(boolean z) {
        Object feature;
        Object feature2;
        Object feature3;
        InterfaceC912590ZkM featureManager;
        InterfaceC912590ZkM featureManager2;
        InterfaceC912590ZkM featureManager3;
        InterfaceC912590ZkM featureManager4;
        if (LIZLLL != 0) {
            long jCurrentTimeMillis = System.currentTimeMillis() - LIZLLL;
            LIZLLL = 0L;
            HashMap map = new HashMap();
            map.put("stallDuration", String.valueOf(jCurrentTimeMillis));
            map.put("isRelease", String.valueOf(z));
            IFeatureService iFeatureService = (IFeatureService) ServiceManager.getService(IFeatureService.class);
            Object feature4 = null;
            if (iFeatureService != null && (featureManager4 = iFeatureService.getFeatureManager()) != null) {
                feature = featureManager4.getFeature("stall_counter_300s", 0);
            } else {
                feature = null;
            }
            map.put("stall_counter_300s", String.valueOf(feature));
            IFeatureService iFeatureService2 = (IFeatureService) ServiceManager.getService(IFeatureService.class);
            if (iFeatureService2 != null && (featureManager3 = iFeatureService2.getFeatureManager()) != null) {
                feature2 = featureManager3.getFeature("stall_counter_60s", 0);
            } else {
                feature2 = null;
            }
            map.put("stall_counter_60s", String.valueOf(feature2));
            IFeatureService iFeatureService3 = (IFeatureService) ServiceManager.getService(IFeatureService.class);
            if (iFeatureService3 != null && (featureManager2 = iFeatureService3.getFeatureManager()) != null) {
                feature3 = featureManager2.getFeature("stall_counter_30s", 0);
            } else {
                feature3 = null;
            }
            map.put("stall_counter_30s", String.valueOf(feature3));
            IFeatureService iFeatureService4 = (IFeatureService) ServiceManager.getService(IFeatureService.class);
            if (iFeatureService4 != null && (featureManager = iFeatureService4.getFeatureManager()) != null) {
                feature4 = featureManager.getFeature("stall_counter_15s", 0);
            }
            map.put("stall_counter_15s", String.valueOf(feature4));
            C2359291HGy.LIZLLL().sendLogAsync("livesdk_live_player_stall", map, Room.class, C274780Aj3.class);
        }
    }
}
