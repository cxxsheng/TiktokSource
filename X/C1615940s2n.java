package X;

import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdkapi.service.IPerformanceManager;
import com.bytedance.common.profilesdk.ProfileManager;
import java.util.HashMap;

/* renamed from: X.0s2n, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1615940s2n {
    /* JADX WARN: Multi-variable type inference failed */
    public static void LIZ(boolean z) {
        Integer num;
        HashMap map = new HashMap();
        map.put("mode", "multi_linker");
        String str = "0";
        map.put("stream_mix_on_client", "0");
        if (z || ((num = (Integer) C0C7H.LJIIJ().LIZIZ) != null && num.intValue() == 2)) {
            str = ProfileManager.VERSION;
        }
        map.put("is_in", str);
        ((IPerformanceManager) ServiceManager.LJIIJ(IPerformanceManager.class)).onModuleStart("link_mic_media", map);
    }
}
