package X;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;

@SettingsKey("share_icon_animation_config")
/* renamed from: X.0b3E, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C962730b3E {
    public static final C961230b0o LIZ;

    static {
        C961230b0o c961230b0o = new C961230b0o(true, 1200L, 4, 1.5f, 800L, 2000L);
        C961230b0o c961230b0o2 = (C961230b0o) SettingsManager.getInstance().getValueSafely("share_icon_animation_config", C961230b0o.class, c961230b0o);
        if (c961230b0o2 != null) {
            c961230b0o = c961230b0o2;
        }
        LIZ = c961230b0o;
    }
}
