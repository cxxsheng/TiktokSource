package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;

@ABKey("visual_search_additional_image_guide_config")
/* renamed from: X.0gG0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1162850gG0 {
    public static final C1162870gG2 LIZ;

    static {
        C1162870gG2 c1162870gG2 = new C1162870gG2(300, "点击搜索图片", 7, 10000, 76, 8, 10000, true);
        C1162870gG2 c1162870gG22 = (C1162870gG2) ABManager.getInstance().getValueSafely(true, "visual_search_additional_image_guide_config", 31744, C1162870gG2.class, c1162870gG2);
        if (c1162870gG22 != null) {
            c1162870gG2 = c1162870gG22;
        }
        c1162870gG2.LJII = false;
        LIZ = c1162870gG2;
    }
}
