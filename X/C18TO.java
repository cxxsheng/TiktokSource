package X;

import Y.ACallableS13S1000000_31;
import Y.ACallableS226S0000000_44;
import Y.ACallableS418S0100000_31;
import android.text.TextUtils;
import bolts.Task;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.aweme.commercialize.splash.ab.SplashAdClearCacheExperiment;
import com.bytedance.ies.ugc.aweme.commercialize.splash.constant.TopViewSlideType;
import com.bytedance.ies.ugc.aweme.commercialize.splash.core.common.SplashSDKManager;
import com.bytedance.ies.ugc.aweme.commercialize.splash.init.SplashAdDataManagerSelector;
import com.bytedance.ies.ugc.aweme.commercialize.splash.pitaya.SplashSmartHelper;
import com.bytedance.ies.ugc.aweme.commercialize.splash.service.SplashAdServices;
import com.bytedance.ies.ugc.aweme.commercialize.splash.util.SplashAdDowngradeController;
import com.bytedance.ies.ugc.aweme.commercialize.splash.util.SplashAdLogger;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import java.util.HashMap;
import java.util.List;
import kotlin.Lazy;
import kotlin.Result;
import kotlin.ResultKt;
import org.json.JSONObject;

/* renamed from: X.18TO, reason: invalid class name */
/* loaded from: classes40.dex */
public final class C18TO extends C18TP {
    public final /* synthetic */ SplashSDKManager LIZ;

    @Override // X.C18TP
    public final void LIZIZ() {
        Lazy lazy = SplashSmartHelper.LIZ;
        long jCurrentTimeMillis = System.currentTimeMillis();
        if ((SplashSmartHelper.LIZIZ == 0 && SplashSmartHelper.LIZJ == 0 && SplashSmartHelper.LIZLLL == -1) || ((jCurrentTimeMillis - SplashSmartHelper.LIZIZ > 60000 && jCurrentTimeMillis - SplashSmartHelper.LIZJ > 60000) || (SplashSmartHelper.LIZLLL != 2 && SplashSmartHelper.LIZLLL != 4))) {
            if (!SplashSDKManager.LIZJ.LIZIZ) {
                SplashSmartHelper.LIZLLL = 1;
            } else {
                SplashSmartHelper.LIZLLL = 0;
            }
        }
        Keva.getRepo("splash_keva_repo").storeLong("splash_last_request_time_stamp", System.currentTimeMillis());
        Keva.getRepo("splash_keva_repo").storeInt("splash_last_request_scene", SplashSmartHelper.LIZLLL);
    }

    public C18TO(SplashSDKManager splashSDKManager) {
        this.LIZ = splashSDKManager;
    }

    @Override // X.C18TP
    public final void LIZ(InterfaceC1569450qpo interfaceC1569450qpo, HashMap<String, Object> map) {
        this.LIZ.LIZIZ = true;
        SplashAdDataManagerSelector.LIZ.LJIILL(interfaceC1569450qpo);
        if (interfaceC1569450qpo == null) {
            SplashAdLogger.PICK.i("SplashSDKManager", "alreadyTopViewSlipAway adModel is null,post NO_RESULT");
            SplashAdServices.getSplashAdService().LJJIJ().onNext(TopViewSlideType.NO_RESULT);
            C18NE.LIZ(new C18MH(map));
            return;
        }
        String strLJIILL = interfaceC1569450qpo.LJIILL();
        if (!TextUtils.isEmpty(strLJIILL)) {
            Task.callInBackground(new ACallableS13S1000000_31(strLJIILL, 1));
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("splashAid :");
        sb.append(interfaceC1569450qpo.LJJI());
        StringBuilderCache.release(sb);
        C21426618mT.LIZ("品牌开屏", "挑选结束");
    }

    @Override // X.C18TP
    public final void LIZJ(List list, JSONObject jSONObject) {
        Object objCreateFailure;
        SplashAdLogger.PICK.d("SplashSDKManager", "onSplashRequestSuccess");
        Lazy lazy = SplashAdDowngradeController.LIZ;
        if (jSONObject != null) {
            try {
                objCreateFailure = (SplashAdDowngradeController.DowngradeConfig) GsonUtil.fromJson(JSONObjectProtectorUtils.getString(jSONObject, "splash_task_config"), SplashAdDowngradeController.DowngradeConfig.class);
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.ie.u.aw.com1.spl.uti.spl45", "ucon", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            if (Result.m1872isFailureimpl(objCreateFailure)) {
                objCreateFailure = null;
            }
            SplashAdDowngradeController.DowngradeConfig downgradeConfig = (SplashAdDowngradeController.DowngradeConfig) objCreateFailure;
            if (downgradeConfig != null) {
                SplashAdDowngradeController.LIZIZ().storeInt("splash_task_config_mode", downgradeConfig.getMode());
                SplashAdDowngradeController.LIZIZ().storeLong("splash_task_config_end_time", downgradeConfig.getEndTime());
                SplashAdDowngradeController.LIZIZ().storeLong("splash_task_config_delay_time", downgradeConfig.getDelayTime());
            }
        }
        if (list != null && !list.isEmpty()) {
            SplashAdLogger splashAdLogger = SplashAdLogger.PICK;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onParseSplashAdFinished:");
            sb.append(list.size());
            splashAdLogger.d("SplashSDKManager", StringBuilderCache.release(sb));
            Task.callInBackground(new ACallableS418S0100000_31(list, (List<C1569400qpj>) 10));
            return;
        }
        if (((Number) SplashAdClearCacheExperiment.LIZ.getValue()).intValue() == 1) {
            Task.callInBackground(new ACallableS226S0000000_44(0));
        }
    }
}
