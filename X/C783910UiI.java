package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.bytedance.qss.common.catcher.CatcherTrace;

@SettingsKey("familiar_feed_mate_card_settings")
/* renamed from: X.0UiI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C783910UiI {

    @Group(isDefault = true, value = "默认值")
    public static final C1019810cXI LIZ = new C1019810cXI();

    public static C1019810cXI LIZ() {
        try {
            SettingsManager settingsManager = SettingsManager.getInstance();
            C1019810cXI c1019810cXI = LIZ;
            C1019810cXI c1019810cXI2 = (C1019810cXI) settingsManager.getValueSafely("familiar_feed_mate_card_settings", C1019810cXI.class, c1019810cXI);
            if (c1019810cXI2 != null) {
                return c1019810cXI2;
            }
            return c1019810cXI;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.mat1.fam11", "gva", "java/lang/Exception", ProfileManager.VERSION);
            return LIZ;
        }
    }
}
