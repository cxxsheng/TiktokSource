package X;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;

@SettingsKey("ecom_search_sug_lynx_config")
/* renamed from: X.0gMW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1166890gMW {

    @Group(isDefault = true)
    public static final C1166880gMV LIZ = new C1166880gMV();

    public static C1166880gMV LIZ() {
        C1166880gMV c1166880gMV = (C1166880gMV) SettingsManager.getInstance().getValueSafely("ecom_search_sug_lynx_config", C1166880gMV.class, LIZ);
        if (c1166880gMV == null) {
            return new C1166880gMV();
        }
        return c1166880gMV;
    }
}
