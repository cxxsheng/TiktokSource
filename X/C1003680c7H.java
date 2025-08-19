package X;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;

@SettingsKey("nearby_snack_bar_settings")
/* renamed from: X.0c7H, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1003680c7H {
    public static final C1003590c78 LIZ;

    static {
        C1003590c78 c1003590c78 = new C1003590c78(1, 1, 1, 1, 1, 1, 3, "将%s频道前移，查单更方便", "将%s频道前移，方便看已收藏店铺", "将%s频道前移，方便看已收藏商品", "将%s频道前移，方便找更多团购", "将团购频道前移，查单更方便", "将团购频道前移，方便看已收藏店铺", "将团购频道前移，方便看已收藏商品", "将团购频道前移，方便找更多优惠");
        C1003590c78 c1003590c782 = (C1003590c78) SettingsManager.getInstance().getValueSafely("nearby_snack_bar_settings", C1003590c78.class, c1003590c78);
        if (c1003590c782 != null) {
            c1003590c78 = c1003590c782;
        }
        LIZ = c1003590c78;
    }
}
