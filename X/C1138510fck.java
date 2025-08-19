package X;

import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.goldbooster.GoldBoosterDowngradeImpl;
import java.util.Map;

/* renamed from: X.0fck, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1138510fck implements InterfaceC1138520fcl {
    @Override // X.InterfaceC1138520fcl
    public void onEvent(Map<String, String> map) {
        String str;
        if (map != null && map.containsKey("launch_method")) {
            str = map.get("launch_method");
        } else {
            str = "";
        }
        GoldBoosterDowngradeImpl.LIZ().setLaunchMethod(str);
        TrackerAttributionWrapper.LIZJ("launch_log", "com.ss.android.ugc.aweme.legoImp.task.InitFramework", "com.ss.android.ugc.aweme.legoImp.task.InitFramework$1", "onEvent", "(Ljava/util/Map;)V", "0", map);
    }
}
