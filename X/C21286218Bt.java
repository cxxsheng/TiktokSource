package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;

@ABKey("search_ad_xscreen_setting_list")
/* renamed from: X.18Bt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21286218Bt {

    @Group(isDefault = true, value = "默认值")
    public static final C18C6[] LIZ = {new C18C6(0, 300, 68)};

    public static C18C6 LIZ(int i) {
        C18C6[] c18c6Arr = (C18C6[]) ABManager.getInstance().getValueSafely(true, "search_ad_xscreen_setting_list", 31744, C18C6[].class, LIZ);
        if (c18c6Arr != null) {
            for (C18C6 c18c6 : c18c6Arr) {
                if (i == c18c6.LIZJ()) {
                    return c18c6;
                }
            }
        }
        return new C18C6(0, 300L, 68);
    }
}
