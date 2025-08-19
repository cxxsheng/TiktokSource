package X;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;

@SettingsKey("iesec_mall_ohr_hande_info")
/* renamed from: X.0CaR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C320400CaR {

    @Group(isDefault = true, value = "默认config")
    public static final C319290CWu LIZ = new C319290CWu(null, null);
    public static C319290CWu LIZIZ;

    public static C319290CWu LIZ() {
        if (LIZIZ == null) {
            LIZIZ = (C319290CWu) SettingsManager.getInstance().getValueSafely("iesec_mall_ohr_hande_info", C319290CWu.class, LIZ);
        }
        C319290CWu c319290CWu = LIZIZ;
        if (c319290CWu == null) {
            return LIZ;
        }
        return c319290CWu;
    }
}
