package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.specialplus.SpecialPlusConfigV2;
import kotlin.jvm.JvmStatic;

@SettingsKey("special_plus_animation_conf")
/* renamed from: X.01I2, reason: invalid class name */
/* loaded from: classes.dex */
public final class C01I2 {
    @JvmStatic
    public static final SpecialPlusConfigV2 LIZ() {
        try {
            return (SpecialPlusConfigV2) SettingsManager.getInstance().getValueSafely("special_plus_animation_conf", SpecialPlusConfigV2.class, null);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.spe3.spe17", "gspeplu1con", "java/lang/Throwable", ProfileManager.VERSION);
            return null;
        }
    }
}
