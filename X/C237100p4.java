package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.jvm.JvmStatic;

@SettingsKey("disable_ecommerce_mix_param")
/* renamed from: X.00p4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C237100p4 {
    @JvmStatic
    public static final boolean LIZ() {
        boolean booleanValue = false;
        try {
            booleanValue = SettingsManager.getInstance().getBooleanValue("disable_ecommerce_mix_param", false);
            return booleanValue;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.com1.set1.dis46", "isdis4", "java/lang/Throwable", ProfileManager.VERSION);
            return booleanValue;
        }
    }
}
