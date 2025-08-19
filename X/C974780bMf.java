package X;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;

@SettingsKey("groupon_diamond_preload_enable_new")
/* renamed from: X.0bMf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C974780bMf {
    public static final boolean LIZ;

    static {
        boolean z = true;
        if (SettingsManager.getInstance().getIntValue("groupon_diamond_preload_enable_new", 1) != 1) {
            z = false;
        }
        LIZ = z;
    }
}
