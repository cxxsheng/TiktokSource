package X;

import com.bytedance.android.ec.hybrid.monitor.HybridAppInfoService;
import com.bytedance.pitaya.api.PTYCepCallback;
import com.bytedance.pitaya.api.PTYCepResult;
import com.bytedance.pitaya.api.PitayaCep;
import com.bytedance.pitaya.api.bean.PTYCepCallbackMode;
import com.bytedance.pitaya.api.bean.PTYError;
import com.bytedance.pitaya.api.feature.FeatureCoreFactory;
import com.bytedance.pitaya.api.feature.IFeatureCore;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Mov, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C584180Mov {
    public PitayaCep LIZ;

    public final boolean LIZ(final C582640MmR callback) {
        PitayaCep cepCore;
        Intrinsics.checkNotNullParameter(callback, "callback");
        String appId = HybridAppInfoService.INSTANCE.getAppId();
        if (appId == null) {
            return false;
        }
        IFeatureCore featureCore = FeatureCoreFactory.INSTANCE.getFeatureCore(appId);
        if (featureCore != null) {
            cepCore = featureCore.getCepCore();
        } else {
            cepCore = null;
        }
        this.LIZ = cepCore;
        if (cepCore == null) {
            return false;
        }
        cepCore.registerCallback(C582210Mlk.LIZ(), C582210Mlk.LIZIZ(), new PTYCepCallback() { // from class: com.bytedance.android.shopping.mall.CepProxy$registerCallBack$1$1
            @Override // com.bytedance.pitaya.api.PTYCepCallback
            public void onFinish(boolean z, PTYError pTYError, PTYCepResult result) {
                Intrinsics.checkNotNullParameter(result, "result");
                callback.invoke(z);
            }
        }, PTYCepCallbackMode.SUCCESS_AND_ERROR);
        return true;
    }
}
