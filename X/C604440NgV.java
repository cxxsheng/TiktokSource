package X;

import com.GlobalProxyLancet;
import com.bytedance.android.ec.local.api.tabkit.IECTabKitDebugService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Result;
import kotlin.ResultKt;

/* renamed from: X.0NgV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C604440NgV {
    public static final /* synthetic */ C604440NgV LIZ = new C604440NgV();
    public static IECTabKitDebugService LIZIZ;
    public static boolean LIZJ;

    public static IECTabKitDebugService LIZ() {
        Object objCreateFailure;
        IECTabKitDebugService iECTabKitDebugService = LIZIZ;
        if (iECTabKitDebugService == null && !LIZJ) {
            Object obj = null;
            try {
                Object objNewInstance = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.bytedance.android.ec.local.impl.tabkit.ECTabKitDebugService").getDeclaredConstructor(new Class[0]).newInstance(new Object[0]);
                if (objNewInstance instanceof IECTabKitDebugService) {
                    objCreateFailure = (IECTabKitDebugService) objNewInstance;
                } else {
                    objCreateFailure = null;
                }
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.e.loc1.api.tab1.IECTabKitDebugService$Companion", "gser", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            if (Result.m1869exceptionOrNullimpl(objCreateFailure) != null) {
                LIZJ = true;
            }
            if (!Result.m1872isFailureimpl(objCreateFailure)) {
                obj = objCreateFailure;
            }
            IECTabKitDebugService iECTabKitDebugService2 = (IECTabKitDebugService) obj;
            LIZIZ = iECTabKitDebugService2;
            return iECTabKitDebugService2;
        }
        return iECTabKitDebugService;
    }
}
