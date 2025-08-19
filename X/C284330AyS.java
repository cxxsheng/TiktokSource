package X;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.android.live.strategy.api.IStrategyService;
import com.bytedance.android.live.utility.ServiceManager;
import kotlin.Pair;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.ALambdaS479S0200000_6;

/* renamed from: X.0AyS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C284330AyS {
    public static final double LIZ;
    public static final /* synthetic */ int LIZIZ = 0;

    static {
        double dDoubleValue;
        Double value = C060Z.LIZ.getValue();
        if (value != null) {
            dDoubleValue = value.doubleValue();
        } else {
            dDoubleValue = -1.0d;
        }
        LIZ = dDoubleValue;
    }

    @JvmStatic
    public static final MediatorLiveData LIZ() {
        LiveData mutableLiveData;
        LiveData mutableLiveData2;
        IStrategyService iStrategyService = (IStrategyService) ServiceManager.getService(IStrategyService.class);
        if (iStrategyService == null || (mutableLiveData = IStrategyService.DefaultImpls.getFactor$default(iStrategyService, "inner_slide_angle", Double.valueOf(LIZ), false, false, 12, null)) == null) {
            mutableLiveData = new MutableLiveData();
            mutableLiveData.setValue(Double.valueOf(LIZ));
        }
        IStrategyService iStrategyService2 = (IStrategyService) ServiceManager.getService(IStrategyService.class);
        Double dValueOf = Double.valueOf(0.0d);
        if (iStrategyService2 == null || (mutableLiveData2 = IStrategyService.DefaultImpls.getFactor$default(iStrategyService2, "inner_slide_angle_area_factor", dValueOf, false, false, 12, null)) == null) {
            mutableLiveData2 = new MutableLiveData();
            mutableLiveData2.setValue(dValueOf);
        }
        MediatorLiveData mediatorLiveData = new MediatorLiveData();
        mediatorLiveData.addSource(mutableLiveData, new C03KS(new ALambdaS479S0200000_6(mediatorLiveData, (MediatorLiveData<Pair<Double, Double>>) mutableLiveData2, (LiveData<Double>) 75)));
        mediatorLiveData.addSource(mutableLiveData2, new C03KS(new ALambdaS479S0200000_6(mediatorLiveData, (MediatorLiveData<Pair<Double, Double>>) mutableLiveData, (LiveData<Double>) 76)));
        return mediatorLiveData;
    }
}
