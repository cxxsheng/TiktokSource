package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.ugc.aweme.hunter.service.PreActiveConfig;

@ABKey("hunter_pre_active_config")
/* renamed from: X.0qdY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1561850qdY {
    public static final PreActiveConfig LIZ;

    static {
        PreActiveConfig preActiveConfig = new PreActiveConfig();
        PreActiveConfig preActiveConfig2 = (PreActiveConfig) ABManager.getInstance().getValueSafely(true, "hunter_pre_active_config", 31744, PreActiveConfig.class, preActiveConfig);
        if (preActiveConfig2 != null) {
            preActiveConfig = preActiveConfig2;
        }
        LIZ = preActiveConfig;
    }
}
