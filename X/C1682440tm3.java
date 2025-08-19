package X;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;

@SettingsKey("familiar_feed_recommend_card_insert_config")
/* renamed from: X.0tm3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1682440tm3 {
    public static final C1682430tm2 LIZ;

    static {
        C1682430tm2 c1682430tm2 = new C1682430tm2(5, 3, 2, 3, 1);
        C1682430tm2 c1682430tm22 = (C1682430tm2) SettingsManager.getInstance().getValueSafely("familiar_feed_recommend_card_insert_config", C1682430tm2.class, c1682430tm2);
        if (c1682430tm22 != null) {
            c1682430tm2 = c1682430tm22;
        }
        LIZ = c1682430tm2;
    }
}
