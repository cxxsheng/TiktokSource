package X;

import Y.AObjectS22S0000000_13;
import com.GlobalProxyLancet;
import com.bytedance.android.live.browser.jsbridge.newmethods.FetchV3Method;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0MCK, reason: invalid class name */
/* loaded from: classes6.dex */
public final class C0MCK {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(new AObjectS22S0000000_13(3));
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(new AObjectS22S0000000_13(4));
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(new AObjectS22S0000000_13(5));
    public static final Lazy LIZLLL = LazyKt__LazyJVMKt.lazy(new AObjectS22S0000000_13(6));
    public static final Lazy LJ = LazyKt__LazyJVMKt.lazy(new AObjectS22S0000000_13(7));
    public static final Lazy LJFF = LazyKt__LazyJVMKt.lazy(new AObjectS22S0000000_13(8));

    public static String LIZ(String str) {
        try {
            Class clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("android.os.SystemProperties");
            Object objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName.getMethod(FetchV3Method.METHOD_GET, String.class, String.class), clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName, new Object[]{str, null});
            Intrinsics.checkNotNull(objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke, "null cannot be cast to non-null type kotlin.String");
            return (String) objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.pro15.rom5", "gsyspro1", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            return null;
        }
    }
}
