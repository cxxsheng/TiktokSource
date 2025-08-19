package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.annotations.NoCache;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.bytedance.qss.common.catcher.CatcherTrace;

@NoCache
@SettingsKey("im_stranger_con_experience_opt")
/* renamed from: X.0b3B, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C962700b3B {

    @Group(isDefault = true)
    public static final C962210b2O LIZ = new C962210b2O(false, false, false);
    public static final boolean LIZIZ = LIZ().LIZ();
    public static final boolean LIZJ = LIZ().LIZJ();
    public static final boolean LIZLLL = LIZ().LIZIZ();

    public static C962210b2O LIZ() {
        try {
            SettingsManager settingsManager = SettingsManager.getInstance();
            C962210b2O c962210b2O = LIZ;
            C962210b2O c962210b2O2 = (C962210b2O) settingsManager.getValueSafely("im_stranger_con_experience_opt", C962210b2O.class, c962210b2O);
            if (c962210b2O2 != null) {
                return c962210b2O2;
            }
            return c962210b2O;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.ab.ims26", "gva", "java/lang/Exception", ProfileManager.VERSION);
            return LIZ;
        }
    }
}
