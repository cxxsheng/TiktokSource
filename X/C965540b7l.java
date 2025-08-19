package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.jvm.JvmStatic;

@SettingsKey("common_fe_url_config")
/* renamed from: X.0b7l, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C965540b7l {

    @Group
    public static final C965550b7m LIZ = new C965550b7m("https://api.amemv.com/falcon/douyin_falcon/report/", "https://api.amemv.com/falcon/douyin/user_banned_appeal/?hide_nav_bar=1&appeal_type=6&enter_from=ban_dialog_level2or3");

    @JvmStatic
    public static final C965550b7m LIZ() {
        try {
            SettingsManager settingsManager = SettingsManager.getInstance();
            C965550b7m c965550b7m = LIZ;
            C965550b7m c965550b7m2 = (C965550b7m) settingsManager.getValueSafely("common_fe_url_config", C965550b7m.class, c965550b7m);
            if (c965550b7m2 != null) {
                return c965550b7m2;
            }
            return c965550b7m;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.te.ba.set1.com263", "g", "java/lang/Exception", ProfileManager.VERSION);
            return LIZ;
        }
    }
}
