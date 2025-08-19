package X;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;

@SettingsKey("delivery_goods_detail_cache_render_setting")
/* renamed from: X.0b9e, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C966710b9e {
    public static final C966690b9c LIZ;

    static {
        C966690b9c c966690b9c = new C966690b9c(null, null);
        C966690b9c c966690b9c2 = (C966690b9c) SettingsManager.getInstance().getValueSafely("delivery_goods_detail_cache_render_setting", C966690b9c.class, c966690b9c);
        if (c966690b9c2 != null) {
            c966690b9c = c966690b9c2;
        }
        LIZ = c966690b9c;
    }
}
