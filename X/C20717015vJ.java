package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.jvm.JvmStatic;

@SettingsKey("enable_scan_video_QRcode")
/* renamed from: X.15vJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20717015vJ {

    @Group(isDefault = true, value = "扫一扫默认配置")
    public static final C20717115vK LIZ = new C20717115vK();

    @JvmStatic
    public static final boolean LIZIZ() {
        return LIZ().LJ();
    }

    @JvmStatic
    public static final C20717115vK LIZ() {
        try {
            SettingsManager settingsManager = SettingsManager.getInstance();
            C20717115vK c20717115vK = LIZ;
            C20717115vK c20717115vK2 = (C20717115vK) settingsManager.getValueSafely("enable_scan_video_QRcode", C20717115vK.class, c20717115vK);
            if (c20717115vK2 != null) {
                return c20717115vK2;
            }
            return c20717115vK;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.qr.ex.qrc7", "gcon", "java/lang/Exception", ProfileManager.VERSION);
            return LIZ;
        }
    }
}
