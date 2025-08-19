package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;

@ABKey("high_fans_recommend_visibility_panel_config")
/* renamed from: X.1CXg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2236131CXg {

    @Group(isDefault = true, value = "默认")
    public static final C1CY2 LIZ = new C1CY2(0, 1, 1);

    public static C1CY2 LIZ() {
        ABManager aBManager = ABManager.getInstance();
        C1CY2 c1cy2 = LIZ;
        C1CY2 c1cy22 = (C1CY2) aBManager.getValueSafely(true, "high_fans_recommend_visibility_panel_config", 31744, C1CY2.class, c1cy2);
        if (c1cy22 != null) {
            return c1cy22;
        }
        return c1cy2;
    }
}
