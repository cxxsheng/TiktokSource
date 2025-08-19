package X;

import com.byted.cast.common.ContextManager;
import com.byted.cast.common.bean.PrivateStateConfig;

/* renamed from: X.1BaG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes43.dex */
public final class C2211531BaG {
    public static final /* synthetic */ int LIZ = 0;

    public static boolean LIZIZ(ContextManager.CastContext castContext) {
        return ContextManager.getConfigManager(castContext).getInitConfig().isEnableAddEncryptShell();
    }

    public static boolean LIZ(ContextManager.CastContext castContext) {
        if (ContextManager.getConfigManager(castContext).getInitConfig().getCryptoMode() != 0) {
            return true;
        }
        return false;
    }

    public static boolean LIZJ(ContextManager.CastContext castContext) {
        PrivateStateConfig privateStateConfig = ContextManager.getConfigManager(castContext).getInitConfig().getPrivateStateConfig();
        if (privateStateConfig != null) {
            return privateStateConfig.isShouldStartStateTask();
        }
        return true;
    }
}
