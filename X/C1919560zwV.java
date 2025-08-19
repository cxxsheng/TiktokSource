package X;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.jvm.JvmStatic;

@SettingsKey("publish_privacy_permission_settings")
/* renamed from: X.0zwV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C1919560zwV {

    @Group
    public static final C1919550zwU LIZ = new C1919550zwU(false, false, false);

    @JvmStatic
    public static final C1919550zwU LIZ() {
        SettingsManager settingsManager = SettingsManager.getInstance();
        C1919550zwU c1919550zwU = LIZ;
        C1919550zwU c1919550zwU2 = (C1919550zwU) settingsManager.getValueSafely("publish_privacy_permission_settings", C1919550zwU.class, c1919550zwU);
        if (c1919550zwU2 != null) {
            return c1919550zwU2;
        }
        return c1919550zwU;
    }
}
