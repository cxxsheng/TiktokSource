package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0pM5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1512580pM5 {
    public static InterfaceC1541850q7I LIZ;
    public static InterfaceC1506300pBx LIZIZ;

    public static InterfaceC1541850q7I LIZ() {
        Object objCreateFailure;
        InterfaceC1541850q7I interfaceC1541850q7I = LIZ;
        if (interfaceC1541850q7I != null) {
            return interfaceC1541850q7I;
        }
        try {
            Object objNewInstance = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.bytedance.android.sif.SifLynxImplProvider").getConstructor(new Class[0]).newInstance(new Object[0]);
            Intrinsics.checkNotNull(objNewInstance, "null cannot be cast to non-null type com.bytedance.android.sif.lynx.ISifLynxImplProvider");
            objCreateFailure = (InterfaceC1541850q7I) objNewInstance;
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.sif.SifImplProviders", "getLynxImplProvider", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            objCreateFailure = null;
        }
        InterfaceC1541850q7I interfaceC1541850q7I2 = (InterfaceC1541850q7I) objCreateFailure;
        LIZ = interfaceC1541850q7I2;
        return interfaceC1541850q7I2;
    }
}
