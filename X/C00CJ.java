package X;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;

@SettingsKey("nearby_enable_new_guide_aweme_judge_way_setting")
/* renamed from: X.00CJ, reason: invalid class name */
/* loaded from: classes.dex */
public final class C00CJ {
    public static final boolean LIZ;

    static {
        new C00CJ();
        LIZ = SettingsManager.getInstance().getBooleanValue("nearby_enable_new_guide_aweme_judge_way_setting", true);
    }
}
