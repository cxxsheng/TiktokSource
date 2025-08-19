package X;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;

@SettingsKey("search_widget_hint_config")
/* renamed from: X.0Z8e, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C898930Z8e {
    public static final C19591911eE LIZ;

    static {
        C19591911eE c19591911eE = new C19591911eE();
        C19591911eE c19591911eE2 = (C19591911eE) SettingsManager.getInstance().getValueSafely("search_widget_hint_config", C19591911eE.class, c19591911eE);
        if (c19591911eE2 != null) {
            c19591911eE = c19591911eE2;
        }
        LIZ = c19591911eE;
    }
}
