package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.lvideo.ab.Setting;

@SettingsKey("lvideo_theater_preload_setting")
/* renamed from: X.09KP, reason: invalid class name */
/* loaded from: classes45.dex */
public final class C09KP {

    @Group(isDefault = true)
    public static final Setting LIZ = new Setting(6, 6, 6, 800L, 3, 12);

    public static Setting LIZ() {
        try {
            Setting setting = (Setting) SettingsManager.getInstance().getValue("lvideo_theater_preload_setting", Setting.class);
            if (setting == null) {
                return LIZ;
            }
            return setting;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.lv.ab.the16", "g", "java/lang/Throwable", ProfileManager.VERSION);
            return LIZ;
        }
    }
}
