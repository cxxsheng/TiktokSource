package X;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;

@SettingsKey("listen_aweme_guide_show_strategy")
/* renamed from: X.13ug, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C20203513ug {
    public static final C20203413uf LIZ = new C20203413uf();

    public static C20203413uf LIZ() {
        C20203413uf c20203413uf = (C20203413uf) SettingsManager.getInstance().getValueSafely("listen_aweme_guide_show_strategy", C20203413uf.class, null);
        if (c20203413uf == null) {
            return LIZ;
        }
        return c20203413uf;
    }
}
