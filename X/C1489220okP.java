package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.jvm.JvmStatic;

@ABKey("nearby_poi_detail_card_ui_style_ab")
/* renamed from: X.0okP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1489220okP {
    @JvmStatic
    public static final boolean LIZ() {
        if (ABManager.getInstance().getIntValue(true, "nearby_poi_detail_card_ui_style_ab", 31744, 0) != 0) {
            return true;
        }
        return false;
    }

    @JvmStatic
    public static final boolean LIZIZ() {
        if (ABManager.getInstance().getIntValue(true, "nearby_poi_detail_card_ui_style_ab", 31744, 0) == 2) {
            return true;
        }
        return false;
    }
}
