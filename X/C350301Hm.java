package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.jvm.JvmStatic;

@SettingsKey("api_call_monitor_config")
/* renamed from: X.01Hm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C350301Hm {

    @Group("api_call_monitor_config")
    public static final C350401Hn LIZ;

    static {
        new C350301Hm();
        LIZ = new C350401Hn();
    }

    @JvmStatic
    public static final C350401Hn LIZ() {
        C350401Hn c350401Hn;
        C350401Hn c350401Hn2 = (C350401Hn) SettingsManager.getInstance().getValueSafely("api_call_monitor_config", C350401Hn.class, LIZ);
        if (c350401Hn2 == null) {
            try {
                c350401Hn = (C350401Hn) SettingsManager.getInstance().getValue("api_call_monitor_config", C350401Hn.class);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com6.bu.api.mon.api34", "g", "java/lang/Exception", ProfileManager.VERSION);
            }
            if (c350401Hn == null) {
                return LIZ;
            }
            return c350401Hn;
        }
        return c350401Hn2;
    }
}
