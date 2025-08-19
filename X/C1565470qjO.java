package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0qjO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1565470qjO {
    public static ClassLoader LIZ;
    public static InterfaceC1574810qyS LIZIZ;
    public static final C1565470qjO LIZJ = new C1565470qjO();

    public final synchronized InterfaceC1574810qyS LIZ() {
        Object objCreateFailure;
        Class clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName;
        Object objNewInstance;
        if (LIZIZ == null) {
            try {
                ClassLoader classLoader = LIZ;
                if (classLoader == null || (clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.bytedance.ies.android.loki_core.LokiCore", true, classLoader)) == null) {
                    clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.bytedance.ies.android.loki_core.LokiCore");
                }
                objNewInstance = clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName.newInstance();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.ie.a.loki_api.Loki", "getCore", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            if (objNewInstance != null) {
                objCreateFailure = (InterfaceC1574810qyS) objNewInstance;
                Result.m1866constructorimpl(objCreateFailure);
                if (Result.m1872isFailureimpl(objCreateFailure)) {
                    objCreateFailure = null;
                }
                LIZIZ = (InterfaceC1574810qyS) objCreateFailure;
            } else {
                throw new NullPointerException("null cannot be cast to non-null type com.bytedance.ies.android.loki_api.ILokiCore");
            }
        }
        return LIZIZ;
    }

    public final void LIZIZ(Function1<? super InterfaceC1564370qhc, Unit> block) {
        Intrinsics.checkNotNullParameter(block, "block");
        InterfaceC1574810qyS interfaceC1574810qySLIZ = LIZ();
        if (interfaceC1574810qySLIZ != null) {
            interfaceC1574810qySLIZ.init(block);
        }
    }

    public static C191Z LIZJ(C1574840qyV lokiResourcePackage) {
        C191Z c191zInstance;
        C1565470qjO c1565470qjO = LIZJ;
        Intrinsics.checkNotNullParameter(lokiResourcePackage, "lokiResourcePackage");
        InterfaceC1574810qyS interfaceC1574810qySLIZ = c1565470qjO.LIZ();
        if (interfaceC1574810qySLIZ == null || (c191zInstance = interfaceC1574810qySLIZ.instance(lokiResourcePackage)) == null) {
            return new C1565460qjN();
        }
        return c191zInstance;
    }
}
