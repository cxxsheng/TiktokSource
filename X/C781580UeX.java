package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.jvm.JvmStatic;

@SettingsKey("teen_status_monitor_config")
/* renamed from: X.0UeX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C781580UeX {

    @Group
    public static final C781590UeY LIZ = new C781590UeY(true, true, 6000, true, true);

    @JvmStatic
    public static final C781590UeY LIZ() {
        try {
            SettingsManager settingsManager = SettingsManager.getInstance();
            C781590UeY c781590UeY = LIZ;
            C781590UeY c781590UeY2 = (C781590UeY) settingsManager.getValueSafely("teen_status_monitor_config", C781590UeY.class, c781590UeY);
            if (c781590UeY2 != null) {
                return c781590UeY2;
            }
            return c781590UeY;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com58.tee9.set1.tee60", "g", "java/lang/Exception", ProfileManager.VERSION);
            return LIZ;
        }
    }
}
