package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.ArrayList;
import kotlin.jvm.JvmStatic;

@SettingsKey("composer_create_aweme_params_allow_list")
/* renamed from: X.00zr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C304000zr {

    @Group(isDefault = true)
    public static final ArrayList<String> LIZ = new ArrayList<>();

    @JvmStatic
    public static final ArrayList<String> LIZ() {
        try {
            SettingsManager settingsManager = SettingsManager.getInstance();
            ArrayList<String> arrayList = LIZ;
            ArrayList<String> arrayList2 = (ArrayList) settingsManager.getValueSafely("composer_create_aweme_params_allow_list", ArrayList.class, arrayList);
            if (arrayList2 != null) {
                return arrayList2;
            }
            return arrayList;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.pro.com259", "g", "java/lang/Throwable", ProfileManager.VERSION);
            return LIZ;
        }
    }
}
