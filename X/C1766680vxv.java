package X;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;

@SettingsKey("voip_screen_search_enable")
/* renamed from: X.0vxv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1766680vxv {
    public static final C1766680vxv LIZ = new C1766680vxv();
    public static final C1760670voE LIZIZ;

    static {
        C1760670voE c1760670voE = new C1760670voE(1, 1);
        C1760670voE c1760670voE2 = (C1760670voE) SettingsManager.getInstance().getValueSafely("voip_screen_search_enable", C1760670voE.class, c1760670voE);
        if (c1760670voE2 != null) {
            c1760670voE = c1760670voE2;
        }
        LIZIZ = c1760670voE;
    }
}
