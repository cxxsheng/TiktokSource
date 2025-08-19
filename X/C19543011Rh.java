package X;

import com.GlobalProxyLancet;
import com.bytedance.android.gamecp.base.core.service.IGameCPService;
import com.bytedance.android.gamecp.base.log.GameCPLogger;
import com.bytedance.android.gamecp.host_api.service.IHostService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.11Rh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19543011Rh {
    public static final C19543011Rh LIZ = new C19543011Rh();
    public static boolean LIZIZ;

    public static IGameCPService LIZ() {
        if (!LIZIZ) {
            GameCPLogger.LIZIZ("GameCPSDK", "GameCPSDK not init!!!");
        }
        return (IGameCPService) C646030PFm.LIZ(IGameCPService.class);
    }

    public final boolean LIZIZ(IHostService hostService) {
        Intrinsics.checkNotNullParameter(hostService, "hostService");
        if (LIZIZ) {
            return true;
        }
        synchronized (this) {
            if (!LIZIZ) {
                GameCPLogger.LIZJ("GameCPSDK", "init");
                try {
                    if (GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.bytedance.android.gamecp.business.GameCPContext", true, C19543011Rh.class.getClassLoader()).getDeclaredMethod("initContext", IHostService.class), null, new Object[]{hostService}) == null) {
                        GameCPLogger.LIZIZ("GameCPSDK", "GameCPSDK init error !!!");
                        return false;
                    }
                    LIZIZ = true;
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.g.gam73.gam74", "in", "java/lang/Exception", ProfileManager.VERSION);
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("GameCPSDK init error ");
                    sb.append(e.getMessage());
                    sb.append("!!!");
                    GameCPLogger.LIZIZ("GameCPSDK", StringBuilderCache.release(sb));
                    return false;
                }
            }
            return true;
        }
    }
}
