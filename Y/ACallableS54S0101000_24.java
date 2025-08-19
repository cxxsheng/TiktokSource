package Y;

import X.C1091970ePg;
import X.C1091990ePi;
import com.ss.android.ugc.aweme.commercialize.service.CommercializeFeedServiceImpl;
import com.ss.android.ugc.aweme.commercialize.service.ICommercializeFeedService;
import java.util.concurrent.Callable;

/* loaded from: classes18.dex */
public class ACallableS54S0101000_24 implements Callable {
    public final int $t;
    public int i1;
    public Object l0;

    @Override // java.util.concurrent.Callable
    public final Object call() {
        switch (this.$t) {
            case 0:
                return call$0(this);
            case 1:
                return call$1(this);
            default:
                return null;
        }
    }

    public static final Object call$0(ACallableS54S0101000_24 aCallableS54S0101000_24) {
        int iIntValue;
        ICommercializeFeedService iCommercializeFeedServiceLJJJJZI = CommercializeFeedServiceImpl.LJJJJZI();
        C1091990ePi c1091990ePi = (C1091990ePi) aCallableS54S0101000_24.l0;
        String str = c1091990ePi.a;
        Integer num = c1091990ePi.b;
        if (num != null) {
            iIntValue = num.intValue();
        } else {
            iIntValue = 0;
        }
        return iCommercializeFeedServiceLJJJJZI.LJJ(iIntValue, aCallableS54S0101000_24.i1, str);
    }

    public static final Object call$1(ACallableS54S0101000_24 aCallableS54S0101000_24) {
        int iIntValue;
        ICommercializeFeedService iCommercializeFeedServiceLJJJJZI = CommercializeFeedServiceImpl.LJJJJZI();
        C1091970ePg c1091970ePg = (C1091970ePg) aCallableS54S0101000_24.l0;
        String str = c1091970ePg.a;
        Integer num = c1091970ePg.b;
        if (num != null) {
            iIntValue = num.intValue();
        } else {
            iIntValue = 0;
        }
        return iCommercializeFeedServiceLJJJJZI.LJJ(iIntValue, aCallableS54S0101000_24.i1, str);
    }

    public ACallableS54S0101000_24(Object obj, int i, int i2) {
        this.$t = i2;
        this.l0 = obj;
        this.i1 = i;
    }
}
