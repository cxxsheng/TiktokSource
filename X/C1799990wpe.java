package X;

import android.content.Context;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.grecorder.base.GRecorderSDK;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0wpe, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1799990wpe {
    public static boolean LIZ() {
        Context context = GRecorderSDK.LIZ;
        if (context != null) {
            try {
                if ((context.getApplicationInfo().flags & 2) != 0) {
                    return true;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.gre3.ba.ut.ContextTool", "isapkinde", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
        return false;
    }
}
