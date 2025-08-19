package X;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;

@SettingsKey("mall_pitaya_config")
/* renamed from: X.0FuP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C409220FuP {
    public static final C409220FuP LIZ = new C409220FuP();

    @Group(isDefault = true, value = "默认配置")
    public static final C406040FpH LIZIZ = new C406040FpH(Boolean.TRUE, Boolean.TRUE, Boolean.TRUE);

    public static C406040FpH LIZ() {
        SettingsManager settingsManager = SettingsManager.getInstance();
        C406040FpH c406040FpH = LIZIZ;
        C406040FpH c406040FpH2 = (C406040FpH) settingsManager.getValueSafely("mall_pitaya_config", C406040FpH.class, c406040FpH);
        if (c406040FpH2 != null) {
            return c406040FpH2;
        }
        return c406040FpH;
    }
}
