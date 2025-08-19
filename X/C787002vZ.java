package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;

@ABKey("feed_market_gap_info")
/* renamed from: X.02vZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class C787002vZ {

    @Group(isDefault = true, value = "默认关闭")
    public static final C787102va LIZ = new C787102va(false, 50);

    static {
        new C787102va(true, 50);
    }

    public static C787102va LIZ() {
        ABManager aBManager = ABManager.getInstance();
        C787102va c787102va = LIZ;
        C787102va c787102va2 = (C787102va) aBManager.getValueSafely(true, "feed_market_gap_info", 31744, C787102va.class, c787102va);
        if (c787102va2 != null) {
            return c787102va2;
        }
        return c787102va;
    }
}
