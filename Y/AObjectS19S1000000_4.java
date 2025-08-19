package Y;

import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes45.dex */
public class AObjectS19S1000000_4 implements Function1 {
    public final int $t;
    public String s0;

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

    public AObjectS19S1000000_4(String str, int i) {
        this.$t = i;
        this.s0 = str;
    }

    public static final Object invoke$0(AObjectS19S1000000_4 aObjectS19S1000000_4, Object obj) {
        String str = aObjectS19S1000000_4.s0;
        Map it = (Map) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        it.put("type", "refresh");
        it.put("data", str);
        return Unit.INSTANCE;
    }

    public static final Object invoke$1(AObjectS19S1000000_4 aObjectS19S1000000_4, Object obj) {
        String str = aObjectS19S1000000_4.s0;
        Map it = (Map) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        it.put("type", "refresh");
        it.put("data", str);
        return Unit.INSTANCE;
    }
}
