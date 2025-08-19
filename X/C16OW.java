package X;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;

@SettingsKey("comprehensive_goods_detail_settings")
/* renamed from: X.16OW, reason: invalid class name */
/* loaded from: classes38.dex */
public final class C16OW {
    public static final C16OX LIZ;

    static {
        C16OX c16ox = new C16OX(null, null);
        C16OX c16ox2 = (C16OX) SettingsManager.getInstance().getValueSafely("comprehensive_goods_detail_settings", C16OX.class, c16ox);
        if (c16ox2 != null) {
            c16ox = c16ox2;
        }
        LIZ = c16ox;
    }
}
