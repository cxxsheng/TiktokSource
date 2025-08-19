package X;

import android.content.Context;
import com.GlobalProxyLancet;
import com.bytedance.common.jato.JatoNativeLoader;
import com.bytedance.common.jato.dex.VerifierModeSwitch;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0I2G, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0I2G {
    @JvmStatic
    public static final void LIZ(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        try {
            JatoNativeLoader.loadLibrary();
            VerifierModeSwitch.init(context);
            VerifierModeSwitch.disableVerifier();
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ut.ClassVerifyOptUtils", "disableClassVerify", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
        }
    }
}
