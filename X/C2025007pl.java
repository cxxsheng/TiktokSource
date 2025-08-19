package X;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;

@SettingsKey("luckydog_fission_config")
/* renamed from: X.07pl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2025007pl {

    @Group("兜底配置")
    public static final C2024907pk LIZ;
    public static final C2024907pk LIZIZ;

    static {
        C2024907pk c2024907pk = new C2024907pk(false, false);
        LIZ = c2024907pk;
        LIZIZ = (C2024907pk) SettingsManager.getInstance().getValueSafely("luckydog_fission_config", C2024907pk.class, c2024907pk);
    }
}
