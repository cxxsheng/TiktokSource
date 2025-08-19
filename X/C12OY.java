package X;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;

@SettingsKey("local_dsp_luna_download_debug")
/* renamed from: X.12OY, reason: invalid class name */
/* loaded from: classes35.dex */
public final class C12OY {
    public static final C19789612Od LIZ;

    @Group(isDefault = true)
    public static final C19789612Od LIZIZ;

    static {
        C19789612Od c19789612Od = new C19789612Od();
        LIZ = c19789612Od;
        LIZIZ = c19789612Od;
    }

    public static C19789612Od LIZ() {
        C19789612Od c19789612Od = (C19789612Od) SettingsManager.getInstance().getValueSafely("local_dsp_luna_download_debug", C19789612Od.class, LIZIZ);
        if (c19789612Od == null) {
            return LIZ;
        }
        return c19789612Od;
    }
}
