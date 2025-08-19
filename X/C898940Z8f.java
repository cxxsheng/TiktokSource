package X;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;

@SettingsKey("search_smart_package_running_interval")
/* renamed from: X.0Z8f, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C898940Z8f {
    public static final C1213080hZ1 LIZ;

    static {
        C1213080hZ1 c1213080hZ1 = new C1213080hZ1();
        C1213080hZ1 c1213080hZ12 = (C1213080hZ1) SettingsManager.getInstance().getValueSafely("search_smart_package_running_interval", C1213080hZ1.class, c1213080hZ1);
        if (c1213080hZ12 != null) {
            c1213080hZ1 = c1213080hZ12;
        }
        LIZ = c1213080hZ1;
    }
}
