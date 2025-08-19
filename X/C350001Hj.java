package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.jvm.JvmStatic;

@SettingsKey("api_call_applog_config")
/* renamed from: X.01Hj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C350001Hj {

    @Group("api_call_applog_config")
    public static final C350201Hl LIZ;

    static {
        new C350001Hj();
        LIZ = new C350201Hl();
    }

    @JvmStatic
    public static final C350201Hl LIZ() {
        C350201Hl c350201Hl;
        C350201Hl c350201Hl2 = (C350201Hl) SettingsManager.getInstance().getValueSafely("api_call_applog_config", C350201Hl.class, LIZ);
        if (c350201Hl2 == null) {
            try {
                c350201Hl = (C350201Hl) SettingsManager.getInstance().getValue("api_call_applog_config", C350201Hl.class);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com6.bu.api.mon.api25", "g", "java/lang/Exception", ProfileManager.VERSION);
            }
            if (c350201Hl == null) {
                return LIZ;
            }
            return c350201Hl;
        }
        return c350201Hl2;
    }
}
