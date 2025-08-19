package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.lang.reflect.Method;
import kotlin.Result;
import kotlin.ResultKt;

/* renamed from: X.0H2P, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0H2P {
    public static final C0H2P LIZ = new C0H2P();
    public static final Class<?> LIZIZ;
    public static Method LIZJ;

    static {
        Object objCreateFailure;
        try {
            objCreateFailure = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.bytedance.lynx.webview.TTWebSdk");
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.webx.ba.uti.TTWebUtilsInternal", "<clinit>", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (Result.m1869exceptionOrNullimpl(objCreateFailure) != null) {
            C0H2Q.LIZ("TTWeb");
        }
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            objCreateFailure = null;
        }
        LIZIZ = (Class) objCreateFailure;
    }
}
