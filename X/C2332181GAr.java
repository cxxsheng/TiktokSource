package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.pia.core.setting.Config;
import com.bytedance.pia.core.setting.Settings;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.FutureTask;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;

/* renamed from: X.1GAr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2332181GAr {
    public static final ConcurrentHashMap<String, FutureTask<C2332391GBm>> LIZ = new ConcurrentHashMap<>();

    public static C2332391GBm LIZ(String str, String str2, Object obj, Config config, boolean z) {
        C2332391GBm c2332391GBm;
        C2332201GAt c2332201GAt = new C2332201GAt();
        c2332201GAt.LIZIZ = str;
        c2332201GAt.LIZ = str2;
        c2332201GAt.LIZJ = obj;
        c2332201GAt.LJ = config;
        String strLIZIZ = c2332201GAt.LIZIZ();
        if (strLIZIZ != null && !strLIZIZ.isEmpty()) {
            if (!z) {
                return c2332201GAt.LIZ();
            }
            FutureTask<C2332391GBm> futureTaskRemove = LIZ.remove(strLIZIZ);
            if (futureTaskRemove != null) {
                try {
                    Lazy<Settings> lazy = Settings.LJJIII;
                    if (C19869612hv.LIZ().LJIIIIZZ()) {
                        c2332391GBm = futureTaskRemove.get();
                    } else {
                        c2332391GBm = futureTaskRemove.get(C19869612hv.LIZ().LIZIZ(), TimeUnit.MILLISECONDS);
                    }
                    if (c2332391GBm != null) {
                        C1GBK.LJFF("[Runtime] consume warmup success.");
                        return c2332391GBm;
                    }
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.pi.co.ru.pia5", "c", "java/lang/Throwable", ProfileManager.VERSION);
                    C1GBK.LIZIZ("[Runtime] consume warmup fail. " + th);
                }
            } else {
                C1GBK.LJIIIIZZ("[Runtime] lack warmup task.");
            }
            return c2332201GAt.LIZ();
        }
        return null;
    }
}
