package com.bytedance.android.ec.local.api;

import android.content.Context;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.local.api.buynow.IDebugShoppingService;
import com.bytedance.android.ec.local.api.debug.IECDebugContextRegistry;
import com.bytedance.android.ec.local.api.live.ligo.ILiveLigoDebugService;
import com.bytedance.android.ec.local.api.slice.ISliceDebugService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.functions.Function0;
import org.json.JSONObject;

/* loaded from: classes53.dex */
public interface IECLocalService {
    public static final Companion Companion = Companion.LIZ;

    void LIZ();

    void LIZIZ(String str);

    void LIZJ(String str, String str2, ErrorType errorType);

    void LIZLLL(Map map);

    void LJ();

    IECDebugContextRegistry debugContextRegistry();

    IDebugShoppingService debugShopping();

    <T> T getLiveSettingsValue(String str, T t2, Function0<? extends T> function0);

    Object getVmSdkSetting();

    void injectUIInfo(View view, Object obj);

    void insertAptInfo(int i, JSONObject jSONObject);

    boolean isExplainedPreloadPdp();

    ILiveLigoDebugService liveLigoDebugService();

    IECLocalLogApi localLog();

    <T> void registerLiveABData(Class<T> cls);

    void showABPanel(Context context);

    void showDebugFloatWindow();

    ISliceDebugService sliceDebugShopping();

    /* loaded from: classes52.dex */
    public static final class Companion {
        public static final /* synthetic */ Companion LIZ = new Companion();
        public static boolean LIZIZ;
        public static IECLocalService LIZJ;

        public final Map<Class<IECCoreDebugService>, Object> injectECCore() {
            Object objCreateFailure;
            try {
                objCreateFailure = MapsKt__MapsJVMKt.mapOf(TuplesKt.to(IECCoreDebugService.class, GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.bytedance.android.ec.core.debug.ECCoreDebugService").newInstance()));
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.e.loc1.api.iec", "injeccor", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            if (Result.m1872isFailureimpl(objCreateFailure)) {
                objCreateFailure = null;
            }
            return (Map) objCreateFailure;
        }

        public final IECLocalService getLocalService() {
            Object objCreateFailure;
            IECLocalService iECLocalService = LIZJ;
            if (iECLocalService == null && !LIZIZ) {
                Object obj = null;
                try {
                    Object objNewInstance = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.bytedance.android.ec.local.impl.ECLocalService").newInstance();
                    if (objNewInstance instanceof IECLocalService) {
                        objCreateFailure = (IECLocalService) objNewInstance;
                    } else {
                        objCreateFailure = null;
                    }
                    Result.m1866constructorimpl(objCreateFailure);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.a.e.loc1.api.iec", "glocser", "java/lang/Throwable", ProfileManager.VERSION);
                    objCreateFailure = ResultKt.createFailure(th);
                    Result.m1866constructorimpl(objCreateFailure);
                }
                if (Result.m1869exceptionOrNullimpl(objCreateFailure) != null) {
                    LIZIZ = true;
                }
                if (!Result.m1872isFailureimpl(objCreateFailure)) {
                    obj = objCreateFailure;
                }
                IECLocalService iECLocalService2 = (IECLocalService) obj;
                LIZJ = iECLocalService2;
                return iECLocalService2;
            }
            return iECLocalService;
        }
    }

    public static final class DefaultImpls {
        public static /* synthetic */ void reportErrorMsg$default(IECLocalService iECLocalService, String str, String str2, Map map, Throwable th, ErrorType errorType, int i, Object obj) {
            if (obj == null) {
                if ((i & 16) != 0) {
                    errorType = ErrorType.DEFAULT;
                }
                iECLocalService.LIZJ(str, str2, errorType);
                return;
            }
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: reportErrorMsg");
        }
    }
}
