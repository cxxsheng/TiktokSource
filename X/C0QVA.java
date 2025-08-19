package X;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;

@SettingsKey("studio_custom_sticker_cutout_saliency")
/* renamed from: X.0QVA, reason: invalid class name */
/* loaded from: classes9.dex */
public final class C0QVA {

    @Group("默认")
    public static final C0QVB LIZ = new C0QVB();

    public static C0QVB LIZ() {
        SettingsManager settingsManager = SettingsManager.getInstance();
        C0QVB c0qvb = LIZ;
        C0QVB c0qvb2 = (C0QVB) settingsManager.getValueSafely("studio_custom_sticker_cutout_saliency", C0QVB.class, c0qvb);
        if (c0qvb2 != null) {
            return c0qvb2;
        }
        return c0qvb;
    }
}
