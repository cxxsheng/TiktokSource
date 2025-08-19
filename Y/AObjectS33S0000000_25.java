package Y;

import X.C1108360eq7;
import X.C1486800ogV;
import X.C15979067i;
import X.InterfaceC15980067j;
import X.InterfaceC1642330sjM;
import android.graphics.Rect;
import com.ss.android.ugc.campaign.coin.manager.CoinGlobalManager;
import java.util.ArrayList;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* loaded from: classes19.dex */
public class AObjectS33S0000000_25 implements Function0 {
    public final int $t;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.$t) {
            case 0:
                return invoke$0(this);
            case 1:
                return invoke$1(this);
            case 2:
                return invoke$2(this);
            case 3:
                return invoke$3(this);
            default:
                return null;
        }
    }

    public static final /* bridge */ /* synthetic */ Object invoke$1(AObjectS33S0000000_25 aObjectS33S0000000_25) {
        return Unit.INSTANCE;
    }

    public AObjectS33S0000000_25(int i) {
        this.$t = i;
    }

    public static final Object invoke$2(AObjectS33S0000000_25 aObjectS33S0000000_25) {
        return new ArrayList();
    }

    public static final Object invoke$0(AObjectS33S0000000_25 aObjectS33S0000000_25) {
        Rect coinPendantPosition = CoinGlobalManager.LIZ().getCoinPendantPosition();
        if (coinPendantPosition != null) {
            return new C1108360eq7("douyinCoinPendant", coinPendantPosition);
        }
        return null;
    }

    public static final Object invoke$3(AObjectS33S0000000_25 aObjectS33S0000000_25) {
        InterfaceC15980067j.LJJLIL.getClass();
        InterfaceC1642330sjM interfaceC1642330sjM = (InterfaceC1642330sjM) C1486800ogV.LJ(C15979067i.LIZ(), InterfaceC1642330sjM.class);
        if (interfaceC1642330sjM != null) {
            return interfaceC1642330sjM.k6();
        }
        return null;
    }
}
