package Y;

import X.C1148780ftJ;
import java.util.HashMap;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes19.dex */
public class AObjectS1S0000100_25 implements Function1 {
    public final int $t;
    public long j0;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            default:
                return null;
        }
    }

    public AObjectS1S0000100_25(long j, int i) {
        this.$t = i;
        this.j0 = j;
    }

    public static final Object invoke$0(AObjectS1S0000100_25 aObjectS1S0000100_25, Object obj) {
        long jCurrentTimeMillis = System.currentTimeMillis() - aObjectS1S0000100_25.j0;
        HashMap map = new HashMap();
        map.put("duration", String.valueOf(jCurrentTimeMillis));
        C1148780ftJ.LIZJ("livesdk_rd_recharge_lynx_banner_duration", map);
        return Unit.INSTANCE;
    }

    public static final Object invoke$1(AObjectS1S0000100_25 aObjectS1S0000100_25, Object obj) {
        long jCurrentTimeMillis = System.currentTimeMillis() - aObjectS1S0000100_25.j0;
        HashMap map = new HashMap();
        map.put("duration", String.valueOf(jCurrentTimeMillis));
        C1148780ftJ.LIZJ("livesdk_rd_recharge_lynx_banner_duration", map);
        return Unit.INSTANCE;
    }
}
