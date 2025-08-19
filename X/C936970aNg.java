package X;

import com.bytedance.android.live.core.setting.LiveSettingConfig;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0aNg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C936970aNg {
    public static void LIZ(String str, Throwable th) {
        if (th == null) {
            try {
                th = new Throwable(str);
            } catch (Throwable th2) {
                CatcherTrace.reportThrowable(th2, "c.b.a.l.co.set.SettingGuard", "sendUnCatchException", "java/lang/Throwable", ProfileManager.VERSION);
                InterfaceC937080aNr interfaceC937080aNr = C937100aNt.LIZ;
                if (interfaceC937080aNr != null) {
                    interfaceC937080aNr.e("ensureNotReachHereTest", "error occur!", th2);
                    return;
                }
                return;
            }
        }
        if (LiveSettingConfig.LIVE_ENABLE_SETTING_MONITOR.getValue().booleanValue()) {
            String strConcat = "[SettingGuard]".concat(str);
            InterfaceC937080aNr interfaceC937080aNr2 = C937100aNt.LIZ;
            if (interfaceC937080aNr2 != null) {
                interfaceC937080aNr2.LJ(strConcat, th);
                return;
            }
            return;
        }
        InterfaceC937080aNr interfaceC937080aNr3 = C937100aNt.LIZ;
        if (interfaceC937080aNr3 != null) {
            interfaceC937080aNr3.e("SettingGuard", str, th);
        }
    }
}
