package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.JvmStatic;

@SettingsKey("save_f2f_location_dialog")
/* renamed from: X.01Jx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C356601Jx {

    @Group(isDefault = true, value = "默认配置")
    public static final C821850W5s LIZ = new C821850W5s(ApplicationHolder.getApplication().getString(R.string.__res_0x7f1133ad), ApplicationHolder.getApplication().getString(R.string.__res_0x7f1133ac), ApplicationHolder.getApplication().getString(R.string.__res_0x7f1133a8), ApplicationHolder.getApplication().getString(R.string.__res_0x7f1133a9), 5, 2);

    @JvmStatic
    public static final C821850W5s LIZ() {
        try {
            SettingsManager settingsManager = SettingsManager.getInstance();
            C821850W5s c821850W5s = LIZ;
            C821850W5s c821850W5s2 = (C821850W5s) settingsManager.getValueSafely("save_f2f_location_dialog", C821850W5s.class, c821850W5s);
            if (c821850W5s2 != null) {
                return c821850W5s2;
            }
            return c821850W5s;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.fac1.set.fac10", "gcon", "java/lang/Exception", ProfileManager.VERSION);
            return LIZ;
        }
    }
}
