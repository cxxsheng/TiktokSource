package X;

import com.bytedance.android.ec.core.abtest.ECSettingKeys;
import com.bytedance.android.window.shop.lifecycle.WindowPrefMonitorLifecycle;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import java.util.concurrent.ConcurrentHashMap;

/* renamed from: X.0NpP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C609960NpP {
    public static final ConcurrentHashMap<Long, C609560Nol> LIZ = new ConcurrentHashMap<>();

    public static C609560Nol LIZ(long j) {
        return LIZ.get(Long.valueOf(j));
    }

    public static void LIZJ(long j) {
        try {
            LIZ.remove(Long.valueOf(j));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.wi.sho1.lif.ecw10", "remmo", "java/lang/Exception", ProfileManager.VERSION);
            EnsureManager.ensureNotReachHere("ECWindowLifecycleManager.remove:" + e);
        }
    }

    public static long LIZIZ(long j, boolean z) {
        C609560Nol c609560Nol;
        long jCurrentTimeMillis = System.currentTimeMillis();
        ConcurrentHashMap<Long, C609560Nol> concurrentHashMap = LIZ;
        C609560Nol c609560Nol2 = concurrentHashMap.get(Long.valueOf(j));
        if (c609560Nol2 != null) {
            c609560Nol = c609560Nol2.LJIIJJI(z);
        } else {
            c609560Nol = new C609560Nol(0);
        }
        c609560Nol.LIZ.add(new WindowPrefMonitorLifecycle("javaClass"));
        if (ECSettingKeys.getEC_WINDOW_IMAGE_PRELOAD_ENABLE() == 1) {
            c609560Nol.LIZ.add(new C0NWP());
        }
        concurrentHashMap.put(Long.valueOf(jCurrentTimeMillis), c609560Nol);
        return jCurrentTimeMillis;
    }
}
