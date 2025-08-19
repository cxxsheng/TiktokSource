package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.jvm.JvmStatic;

@ABKey("nearby_poi_detail_card_groupon_ab")
/* renamed from: X.1HG9, reason: invalid class name */
/* loaded from: classes48.dex */
public final class C1HG9 {
    public static final /* synthetic */ int LIZ = 0;

    @JvmStatic
    public static final boolean LIZ() {
        if (ABManager.getInstance().getIntValue(true, "nearby_poi_detail_card_groupon_ab", 31744, 2) == 1) {
            return true;
        }
        return false;
    }

    @JvmStatic
    public static final boolean LIZIZ() {
        if (ABManager.getInstance().getIntValue(true, "nearby_poi_detail_card_groupon_ab", 31744, 2) != 0) {
            return true;
        }
        return false;
    }
}
