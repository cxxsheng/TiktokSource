package Y;

import X.InterfaceC1992507kW;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.metrics.ClickMoreButtonEvent;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* loaded from: classes18.dex */
public class AObjectS743S0100000_24 implements Function2 {
    public final int $t;
    public Object l0;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj, obj2);
            case 1:
                return invoke$1(this, obj, obj2);
            default:
                return null;
        }
    }

    public AObjectS743S0100000_24(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }

    public static final Object invoke$1(AObjectS743S0100000_24 aObjectS743S0100000_24, Object obj, Object obj2) {
        ((EventMapBuilder) aObjectS743S0100000_24.l0).appendParam((String) obj, (String) obj2);
        return Unit.INSTANCE;
    }

    public static final Object invoke$0(AObjectS743S0100000_24 aObjectS743S0100000_24, Object obj, Object obj2) {
        ClickMoreButtonEvent clickMoreButtonEvent = (ClickMoreButtonEvent) aObjectS743S0100000_24.l0;
        clickMoreButtonEvent.getClass();
        clickMoreButtonEvent.LJ((String) obj, (String) obj2, InterfaceC1992507kW.LIZ);
        return clickMoreButtonEvent;
    }
}
