package X;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;

@SettingsKey("profile_favorite_red_dot_frequency")
/* renamed from: X.10Ok, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C19280710Ok {
    public static final C19280810Ol LIZ;

    static {
        C19280810Ol c19280810Ol = new C19280810Ol();
        C19280810Ol c19280810Ol2 = (C19280810Ol) SettingsManager.getInstance().getValueSafely("profile_favorite_red_dot_frequency", C19280810Ol.class, c19280810Ol);
        if (c19280810Ol2 != null) {
            c19280810Ol = c19280810Ol2;
        }
        LIZ = c19280810Ol;
    }
}
