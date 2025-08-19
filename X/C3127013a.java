package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.ArrayList;
import java.util.Map;
import kotlin.collections.MapsKt__MapsKt;

@SettingsKey("account_after_login_settings")
/* renamed from: X.013a, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3127013a {

    @Group(isDefault = true, value = "默认")
    public static final Map<String, ArrayList<String>> LIZ = MapsKt__MapsKt.emptyMap();

    public static Map LIZ() {
        Map map;
        try {
            map = (Map) SettingsManager.getInstance().getValueSafely("account_after_login_settings", Map.class, LIZ);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ac.ex.AccountAfterLoginSettings", "gva", "java/lang/Exception", ProfileManager.VERSION);
            map = null;
        }
        if (map == null) {
            return LIZ;
        }
        return map;
    }
}
