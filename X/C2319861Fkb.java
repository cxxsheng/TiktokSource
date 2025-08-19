package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.aweme.plugin.service.IPluginService;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.plugin.common.util.PluginLogger;
import com.ss.android.ugc.aweme.plugin.mira.MiraPluginServiceImpl;

/* renamed from: X.1Fkb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2319861Fkb {
    public static volatile MiraPluginServiceImpl LIZ;

    public static IPluginService LIZIZ() {
        LIZ();
        return LIZJ();
    }

    public static IPluginService LIZJ() {
        if (LIZ == null) {
            synchronized (C2319861Fkb.class) {
                if (LIZ == null) {
                    LIZ = new MiraPluginServiceImpl();
                }
            }
        }
        return LIZ;
    }

    public static void LIZ() {
        if (C2319841FkZ.LJ()) {
            return;
        }
        try {
            C2319841FkZ.LIZJ.await();
        } catch (InterruptedException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.plu.plu17", "ensini2", "java/lang/InterruptedException", ProfileManager.VERSION);
            PluginLogger.LIZ("pluginService/Init", "ensureInitialized failed", e);
        }
    }
}
