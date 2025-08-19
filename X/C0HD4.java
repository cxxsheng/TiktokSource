package X;

import android.app.KeyguardManager;
import android.content.Context;
import android.os.PowerManager;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.ArrayList;
import java.util.List;

/* renamed from: X.0HD4, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0HD4 {
    public static final List<String> LIZ;

    static {
        ArrayList arrayList = new ArrayList();
        LIZ = arrayList;
        arrayList.add("SswoActivity");
    }

    public static int LIZ(Context context) {
        try {
            PowerManager powerManager = (PowerManager) context.getSystemService("power");
            if (powerManager == null) {
                return 0;
            }
            if (!powerManager.isInteractive()) {
                return 1;
            }
            KeyguardManager keyguardManager = (KeyguardManager) context.getSystemService("keyguard");
            if (keyguardManager == null) {
                return 0;
            }
            if (keyguardManager.inKeyguardRestrictedInputMode()) {
                return 2;
            }
            return 3;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.ali19.mon.uti.ToolUtils", "getScreenState", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            return 0;
        }
    }
}
