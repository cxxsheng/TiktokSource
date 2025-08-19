package X;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;

@SettingsKey("openplatform_entrance_config")
/* renamed from: X.0LHp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C544660LHp {

    @Group
    public static final C544670LHq LIZ = new C544670LHq();

    public static C544670LHq LIZ() {
        SettingsManager settingsManager = SettingsManager.getInstance();
        C544670LHq c544670LHq = LIZ;
        C544670LHq c544670LHq2 = (C544670LHq) settingsManager.getValueSafely("openplatform_entrance_config", C544670LHq.class, c544670LHq);
        if (c544670LHq2 != null) {
            return c544670LHq2;
        }
        return c544670LHq;
    }
}
