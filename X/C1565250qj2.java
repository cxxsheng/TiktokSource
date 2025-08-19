package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.jvm.JvmStatic;

@SettingsKey("scan_router_whitelist")
/* renamed from: X.0qj2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1565250qj2 {

    @Group
    public static final String[] LIZ = {"tc2021", "webcast_official_channel_live", "aweme/detail", "mayday", "lynxview", "lynxview_popup", "flower", "ug_campaign", "webview", "polaris/lynx", "polaris", "challenge", "webcast_redirect"};

    @JvmStatic
    public static final String[] LIZ() {
        String[] strArr = LIZ;
        try {
            String[] strArr2 = (String[]) SettingsManager.getInstance().getValue("scan_router_whitelist", String[].class);
            if (strArr2 == null) {
                return strArr;
            }
            return strArr2;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.qr.ex.sca30", "gscarou1whili", "java/lang/Throwable", ProfileManager.VERSION);
            return strArr;
        }
    }
}
