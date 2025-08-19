package X;

import com.bytedance.ies.ugc.aweme.commercialize.splash.ab.SplashAdBlockBrandExperiment;
import com.bytedance.ies.ugc.aweme.commercialize.splash.ab.SplashAdDowngradeRadicalOpt;
import com.bytedance.ies.ugc.aweme.commercialize.splash.service.ISplashAdANRService;
import com.bytedance.ies.ugc.aweme.commercialize.splash.service.SplashAdANRServiceImpl;
import com.bytedance.ies.ugc.aweme.commercialize.splash.util.SplashAdDowngradeController;
import com.bytedance.ies.ugc.aweme.commercialize.splash.util.SplashAdLogger;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallResult;
import com.ss.aweme.paas.CallScope;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.18T8, reason: invalid class name */
/* loaded from: classes40.dex */
public final class C18T8 implements C18T0 {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v34, types: [T, java.lang.Integer] */
    /* JADX WARN: Type inference failed for: r0v43, types: [T, java.lang.Integer] */
    /* JADX WARN: Type inference failed for: r1v6, types: [T, kotlin.Unit] */
    @Override // X.C18T0
    public final C21330518Su LIZ(C21330618Sv interceptorContext) {
        int i;
        ISplashAdANRService iSplashAdANRServiceLIZJ;
        boolean z;
        ISplashAdANRService iSplashAdANRServiceLIZJ2;
        Intrinsics.checkNotNullParameter(interceptorContext, "interceptorContext");
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        CallResult callResult = callScope.getCallResult();
        Lazy lazy = SplashAdDowngradeController.LIZ;
        boolean z2 = interceptorContext.LIZIZ;
        CallScope callScope2 = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        CallResult callResult2 = callScope2.getCallResult();
        if (!z2) {
            SplashAdDowngradeController.LIZJ = 0;
            i = 0;
        } else if (SplashAdDowngradeController.LIZIZ) {
            i = SplashAdDowngradeController.LIZJ;
        } else {
            if (((Boolean) SplashAdDowngradeRadicalOpt.LIZ.getValue()).booleanValue()) {
                SplashAdLogger.PICK.i("SplashAdDowngradeController", "brand delay by radical opt");
                i = 20020;
            } else if (((Boolean) SplashAdBlockBrandExperiment.LIZIZ.getValue()).booleanValue()) {
                Object serviceFromMap = MonsterSingleTon.getServiceFromMap(ISplashAdANRService.class, false);
                if (serviceFromMap != null) {
                    iSplashAdANRServiceLIZJ = (ISplashAdANRService) serviceFromMap;
                } else {
                    iSplashAdANRServiceLIZJ = SplashAdANRServiceImpl.LIZJ();
                }
                if (iSplashAdANRServiceLIZJ != null && iSplashAdANRServiceLIZJ.LIZIZ()) {
                    z = true;
                } else {
                    z = false;
                }
                Object serviceFromMap2 = MonsterSingleTon.getServiceFromMap(ISplashAdANRService.class, false);
                if (serviceFromMap2 != null) {
                    iSplashAdANRServiceLIZJ2 = (ISplashAdANRService) serviceFromMap2;
                } else {
                    iSplashAdANRServiceLIZJ2 = SplashAdANRServiceImpl.LIZJ();
                }
                if (iSplashAdANRServiceLIZJ2 != null) {
                    iSplashAdANRServiceLIZJ2.LIZ();
                }
                if (!z && (C18SD.LIZIZ() || C18SD.LIZ())) {
                    SplashAdLogger.PICK.i("SplashAdDowngradeController", "brand is not blocked");
                    i = 0;
                } else {
                    SplashAdLogger.PICK.i("SplashAdDowngradeController", "brand is delayed");
                    i = 20008;
                }
            } else {
                i = 0;
            }
            SplashAdDowngradeController.LIZJ = i;
            SplashAdDowngradeController.LIZIZ = true;
        }
        callResult2.value = Integer.valueOf(i);
        callScope2.setHasMatched(true);
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope2.getHasMatched()) {
            CallResult callResult3 = callScope2.getCallResult();
            SplashAdDowngradeController.LIZJ = 0;
            callResult3.value = 0;
        }
        int iIntValue = ((Number) callScope2.getCallResult().value).intValue();
        if (iIntValue != 0) {
            return new C21330518Su(iIntValue, iIntValue, "抖音降级");
        }
        ?? r1 = Unit.INSTANCE;
        callResult.value = r1;
        callScope.setHasMatched(true);
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = r1;
        }
        callScope.getCallResult();
        return new C21330518Su();
    }
}
