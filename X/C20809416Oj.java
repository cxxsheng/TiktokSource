package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;

@ABKey("gd_food_goods_detail_preload_v2_ab")
/* renamed from: X.16Oj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20809416Oj {
    public static final C20809216Oh LIZ;

    static {
        new C20809416Oj();
        C20809216Oh c20809216Oh = new C20809216Oh(null, null, null);
        C20809216Oh c20809216Oh2 = (C20809216Oh) ABManager.getInstance().getValueSafely(true, "gd_food_goods_detail_preload_v2_ab", 31744, C20809216Oh.class, c20809216Oh);
        if (c20809216Oh2 != null) {
            c20809216Oh = c20809216Oh2;
        }
        LIZ = c20809216Oh;
    }
}
