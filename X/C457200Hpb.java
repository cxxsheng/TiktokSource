package X;

import O.O;
import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.DeviceUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0Hpb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C457200Hpb {
    public static boolean LIZ() {
        try {
            return !TextUtils.isEmpty(DeviceUtils.getSystemProperty("ro.build.version.oplusrom"));
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.us.eng1.ut.RomVersionHelper", "isColorOS", "java/lang/Throwable", ProfileManager.VERSION);
            C463080Hz5.LJ("RomVersionHelper", O.C("isColorOS: ", th.getMessage()));
            return false;
        }
    }
}
