package Y;

import X.C04CE;
import X.InterfaceC1107320eoR;
import com.ss.android.ugc.campaign.coin.pendant.CoinPendantManager;
import java.util.concurrent.Callable;
import kotlin.Unit;

/* loaded from: classes12.dex */
public class ACallableS7S0001000_1 implements Callable {
    public final int $t;
    public int i0 = 16;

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

    public ACallableS7S0001000_1(int i) {
        this.$t = i;
    }

    public static final Object call$0(ACallableS7S0001000_1 aCallableS7S0001000_1) {
        CoinPendantManager coinPendantManager;
        InterfaceC1107320eoR currentCoinManager = C04CE.LIZIZ.getCurrentCoinManager();
        if ((currentCoinManager instanceof CoinPendantManager) && (coinPendantManager = (CoinPendantManager) currentCoinManager) != null) {
            coinPendantManager.onClickBusinessBodyEvent(aCallableS7S0001000_1.i0);
        }
        return Unit.INSTANCE;
    }

    public static final Object call$1(ACallableS7S0001000_1 aCallableS7S0001000_1) {
        CoinPendantManager coinPendantManager;
        InterfaceC1107320eoR currentCoinManager = C04CE.LIZIZ.getCurrentCoinManager();
        if ((currentCoinManager instanceof CoinPendantManager) && (coinPendantManager = (CoinPendantManager) currentCoinManager) != null) {
            coinPendantManager.onShowBusinessBodyEvent(aCallableS7S0001000_1.i0);
        }
        return Unit.INSTANCE;
    }
}
