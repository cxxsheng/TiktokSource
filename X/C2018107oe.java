package X;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;

@SettingsKey("ecom_fold_device_specific_event_params_setting")
/* renamed from: X.07oe, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2018107oe {
    public static final C2018107oe LIZ = new C2018107oe();

    public static C2018007od LIZ() {
        C2018007od c2018007od = (C2018007od) SettingsManager.getInstance().getValueSafely("ecom_fold_device_specific_event_params_setting", C2018007od.class, null);
        if (c2018007od == null) {
            return new C2018007od(true, 5000L);
        }
        return c2018007od;
    }
}
