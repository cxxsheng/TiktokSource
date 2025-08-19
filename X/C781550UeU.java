package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.jvm.internal.Intrinsics;

@SettingsKey("pad_qrcode_login_config_new")
/* renamed from: X.0UeU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C781550UeU {
    public static final C781540UeT LIZ = new C781540UeT(0, 1, 0);

    public static boolean LIZ() {
        if (LIZIZ().LIZLLL() > 0) {
            return true;
        }
        return false;
    }

    public static C781540UeT LIZIZ() {
        try {
            Object value = SettingsManager.getInstance().getValue("pad_qrcode_login_config_new", C781540UeT.class);
            Intrinsics.checkNotNull(value);
            return (C781540UeT) value;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ac.bu.qr.qrl", "g", "java/lang/Throwable", ProfileManager.VERSION);
            return LIZ;
        }
    }
}
