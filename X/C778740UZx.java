package X;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;

@SettingsKey("life_id_card_detect_config")
/* renamed from: X.0UZx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C778740UZx {
    public static final C778740UZx LIZ = new C778740UZx();
    public static final C778730UZw LIZIZ;

    static {
        C778730UZw c778730UZw = new C778730UZw(Float.valueOf(1.0f), 30, 50, 90, null);
        C778730UZw c778730UZw2 = (C778730UZw) SettingsManager.getInstance().getValueSafely("life_id_card_detect_config", C778730UZw.class, c778730UZw);
        if (c778730UZw2 != null) {
            c778730UZw = c778730UZw2;
        }
        LIZIZ = c778730UZw;
    }
}
