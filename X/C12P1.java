package X;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;

@SettingsKey("luna_download_task_config")
/* renamed from: X.12P1, reason: invalid class name */
/* loaded from: classes35.dex */
public final class C12P1 {
    public static final C19791112Os LIZ;

    @Group(isDefault = true)
    public static final C19791112Os LIZIZ;

    static {
        C19791112Os c19791112Os = new C19791112Os();
        LIZ = c19791112Os;
        LIZIZ = c19791112Os;
    }

    public static C19791112Os LIZ() {
        C19791112Os c19791112Os = (C19791112Os) SettingsManager.getInstance().getValueSafely("luna_download_task_config", C19791112Os.class, LIZIZ);
        if (c19791112Os == null) {
            return LIZ;
        }
        return c19791112Os;
    }
}
