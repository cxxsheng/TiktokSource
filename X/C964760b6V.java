package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;

@ABKey(preciseExperiment = true, value = "personalized_recommendation_entrance_v2")
/* renamed from: X.0b6V, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C964760b6V {

    @Group(isDefault = true, value = "默认")
    public static final C964750b6U LIZ = new C964750b6U(Boolean.TRUE, "个人信息管理", "https://api.amemv.com/ucenter_web/app/aweme/data_management/v2?hide_nav_bar=1&append_common_params=1&enter_from=settings_page", Boolean.TRUE, Boolean.FALSE, 2);

    public static C964750b6U LIZ() {
        ABManager aBManager = ABManager.getInstance();
        C964750b6U c964750b6U = LIZ;
        C964750b6U c964750b6U2 = (C964750b6U) aBManager.getValueSafely(true, "personalized_recommendation_entrance_v2", 31744, C964750b6U.class, c964750b6U);
        if (c964750b6U2 != null) {
            return c964750b6U2;
        }
        return c964750b6U;
    }
}
