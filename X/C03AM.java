package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.jvm.JvmStatic;

@ABKey("nearby_poi_detail_card_picture_style_ab")
/* renamed from: X.03AM, reason: invalid class name */
/* loaded from: classes12.dex */
public final class C03AM {
    @JvmStatic
    public static final int LIZ() {
        return ABManager.getInstance().getIntValue(true, "nearby_poi_detail_card_picture_style_ab", 31744, 0);
    }

    public static boolean LIZIZ() {
        int iLIZ = LIZ();
        if (iLIZ >= 1 && iLIZ <= 3) {
            return true;
        }
        return false;
    }
}
