package X;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;

@SettingsKey("search_extra_override")
/* renamed from: X.00me, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C222100me {
    public static final boolean LIZ;

    static {
        boolean z = true;
        if (SettingsManager.getInstance().getIntValue("search_extra_override", 1) != 1) {
            z = false;
        }
        LIZ = z;
    }
}
