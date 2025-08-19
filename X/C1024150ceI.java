package X;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;

@SettingsKey("familiar_feed_preload_cache_settings")
/* renamed from: X.0ceI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1024150ceI {
    public static final C1024140ceH LIZ;

    static {
        C1024140ceH c1024140ceH = new C1024140ceH(6, 1, 1, 6, 999999);
        C1024140ceH c1024140ceH2 = (C1024140ceH) SettingsManager.getInstance().getValueSafely("familiar_feed_preload_cache_settings", C1024140ceH.class, c1024140ceH);
        if (c1024140ceH2 != null) {
            c1024140ceH = c1024140ceH2;
        }
        LIZ = c1024140ceH;
    }
}
