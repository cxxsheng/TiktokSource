package Y;

import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes8.dex */
public class AObjectS306S0100000_15 implements Function1 {
    public final int $t;
    public Object l0;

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

    public AObjectS306S0100000_15(Long l, int i) {
        this.$t = i;
        this.l0 = l;
    }

    public static final Object invoke$0(AObjectS306S0100000_15 aObjectS306S0100000_15, Object obj) {
        Long l = (Long) aObjectS306S0100000_15.l0;
        Map it = (Map) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        it.put("type", "remain_time");
        it.put("data", l);
        return Unit.INSTANCE;
    }

    public static final Object invoke$1(AObjectS306S0100000_15 aObjectS306S0100000_15, Object obj) {
        Long l = (Long) aObjectS306S0100000_15.l0;
        Map it = (Map) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        it.put("type", "remain_time");
        it.put("data", l);
        return Unit.INSTANCE;
    }
}
