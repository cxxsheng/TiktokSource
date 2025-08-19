package X;

import com.bytedance.android.bst.api.config.IBstConfigProvider;
import com.bytedance.android.bst.impl.config.ConfigManagerProvider;

/* renamed from: X.1F1x, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2304421F1x {
    public static C1257660iiv LIZ;

    public static C1257660iiv LIZ() {
        IBstConfigProvider iBstConfigProviderLIZ;
        C1257660iiv c1257660iiv = LIZ;
        if (c1257660iiv == null) {
            ConfigManagerProvider configManagerProvider = ConfigManagerProvider.LIZLLL;
            synchronized (configManagerProvider) {
                if (ConfigManagerProvider.LIZIZ == null && (iBstConfigProviderLIZ = configManagerProvider.LIZ()) != null) {
                    ConfigManagerProvider.LIZIZ = iBstConfigProviderLIZ.getConfig();
                }
                c1257660iiv = ConfigManagerProvider.LIZIZ;
            }
            if (c1257660iiv == null) {
                return new C1257660iiv();
            }
        }
        return c1257660iiv;
    }
}
