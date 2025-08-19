package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.jvm.JvmStatic;

@SettingsKey("prop_as_template_button_text")
/* renamed from: X.00zt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C304200zt {
    @JvmStatic
    public static final String LIZ() {
        try {
            String str = (String) SettingsManager.getInstance().getValueSafely("prop_as_template_button_text", String.class, "");
            if (str == null) {
                return "";
            }
            return str;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.st.ab.pro199", "g", "java/lang/Throwable", ProfileManager.VERSION);
            return "";
        }
    }
}
