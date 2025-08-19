package Y;

import com.byted.mgl.merge.service.api.aweme.BdpAwemeService;
import com.bytedance.bdp.serviceapi.hostimpl.aweme.BdpAwemeService;
import kotlin.jvm.functions.Function3;

/* loaded from: classes47.dex */
public class AObjectS831S0100000_50 implements Function3 {
    public final int $t;
    public Object l0;

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj, obj2, obj3);
            case 1:
                return invoke$1(this, obj, obj2, obj3);
            default:
                return null;
        }
    }

    public AObjectS831S0100000_50(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }

    public static final Object invoke$0(AObjectS831S0100000_50 aObjectS831S0100000_50, Object obj, Object obj2, Object obj3) {
        Integer num = (Integer) obj;
        String str = (String) obj2;
        if (num.intValue() == 0) {
            ((BdpAwemeService.JoinFansGroupListener) aObjectS831S0100000_50.l0).onSuccess();
            return null;
        }
        ((BdpAwemeService.JoinFansGroupListener) aObjectS831S0100000_50.l0).onError(num.intValue(), str);
        return null;
    }

    public static final Object invoke$1(AObjectS831S0100000_50 aObjectS831S0100000_50, Object obj, Object obj2, Object obj3) {
        BdpAwemeService.JoinFansGroupListener joinFansGroupListener = (BdpAwemeService.JoinFansGroupListener) aObjectS831S0100000_50.l0;
        Integer num = (Integer) obj;
        String str = (String) obj2;
        String str2 = (String) obj3;
        if (num.intValue() == 0) {
            joinFansGroupListener.onSuccess(str2);
            return null;
        }
        joinFansGroupListener.onError(num.intValue(), str);
        return null;
    }
}
