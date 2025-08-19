package X;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.jvm.JvmStatic;

@SettingsKey("ad_feedback_title_schemaurl")
/* renamed from: X.0Ujy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C784950Ujy {

    @Group(isDefault = true)
    public static final C784960Ujz LIZ = new C784960Ujz();

    @JvmStatic
    public static final C784960Ujz LIZ() {
        SettingsManager settingsManager = SettingsManager.getInstance();
        C784960Ujz c784960Ujz = LIZ;
        C784960Ujz c784960Ujz2 = (C784960Ujz) settingsManager.getValueSafely("ad_feedback_title_schemaurl", C784960Ujz.class, c784960Ujz);
        if (c784960Ujz2 != null) {
            return c784960Ujz2;
        }
        return c784960Ujz;
    }
}
