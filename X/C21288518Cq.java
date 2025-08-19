package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.jvm.internal.Intrinsics;

@SettingsKey("multi_tab_activity_config")
/* renamed from: X.18Cq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21288518Cq {
    static {
        new C21288618Cr(false, "", new String[]{"/webview", "/webcast_webview", "/lynxview", "/lynx_page"}, 5, false);
    }

    public static C21288618Cr LIZ() {
        try {
            Object value = SettingsManager.getInstance().getValue("multi_tab_activity_config", C21288618Cr.class);
            Intrinsics.checkNotNull(value);
            return (C21288618Cr) value;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.spe.ex.mul135", "g", "java/lang/Exception", ProfileManager.VERSION);
            return new C21288618Cr(false, "", new String[]{"/webview", "/webcast_webview", "/lynxview", "/lynx_page"}, 5, false);
        }
    }
}
