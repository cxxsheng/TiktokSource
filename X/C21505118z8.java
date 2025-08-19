package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.18z8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21505118z8 {
    public static final C21505118z8 LIZ = new C21505118z8();
    public static boolean LIZIZ;
    public static InterfaceC21505218z9 LIZJ;

    public final C190B LIZ() {
        InterfaceC21505218z9 interfaceC21505218z9LIZIZ = LIZIZ();
        if (interfaceC21505218z9LIZIZ == null) {
            return null;
        }
        return interfaceC21505218z9LIZIZ.getConfig();
    }

    public final synchronized InterfaceC21505218z9 LIZIZ() {
        Object objCreateFailure;
        Object objNewInstance;
        if (LIZJ == null) {
            try {
                objNewInstance = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.ss.android.mannor_core.MannorCore").newInstance();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.man1.api.Mannor", "getCore", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            if (objNewInstance != null) {
                objCreateFailure = (InterfaceC21505218z9) objNewInstance;
                Result.m1866constructorimpl(objCreateFailure);
                if (Result.m1872isFailureimpl(objCreateFailure)) {
                    objCreateFailure = null;
                }
                LIZJ = (InterfaceC21505218z9) objCreateFailure;
            } else {
                throw new NullPointerException("null cannot be cast to non-null type com.ss.android.mannor.api.IMannorCore");
            }
        }
        return LIZJ;
    }

    public final InterfaceC215114190j LIZJ(C21505918zG mannorPackage) {
        Intrinsics.checkNotNullParameter(mannorPackage, "mannorPackage");
        InterfaceC21505218z9 interfaceC21505218z9LIZIZ = LIZIZ();
        if (interfaceC21505218z9LIZIZ == null) {
            return null;
        }
        return interfaceC21505218z9LIZIZ.getMannorManager(mannorPackage);
    }

    public final void LIZLLL(C190B mannorConfig) {
        Intrinsics.checkNotNullParameter(mannorConfig, "mannorConfig");
        if (!LIZIZ) {
            InterfaceC21505218z9 interfaceC21505218z9LIZIZ = LIZIZ();
            if (interfaceC21505218z9LIZIZ != null) {
                interfaceC21505218z9LIZIZ.init(mannorConfig);
            }
            LIZIZ = true;
            C21504918z6.LIZLLL("Mannor_SDK_Mannor", C21504918z6.LIZ("Mannor", "init", null));
        }
    }
}
