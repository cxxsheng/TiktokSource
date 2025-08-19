package Y;

import X.C0C57;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* loaded from: classes52.dex */
public class AObjectS152S0300000_6 implements Function0 {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.$t) {
            case 0:
                return invoke$0(this);
            case 1:
                return invoke$1(this);
            default:
                return null;
        }
    }

    public static final Object invoke$0(AObjectS152S0300000_6 aObjectS152S0300000_6) {
        ((C0C57) aObjectS152S0300000_6.l0).LJJLI((IRoom) aObjectS152S0300000_6.l1, (Runnable) aObjectS152S0300000_6.l2);
        return null;
    }

    public static final Object invoke$1(AObjectS152S0300000_6 aObjectS152S0300000_6) {
        AtomicInteger atomicInteger = (AtomicInteger) aObjectS152S0300000_6.l0;
        Function1 function1 = (Function1) aObjectS152S0300000_6.l1;
        List list = (List) aObjectS152S0300000_6.l2;
        atomicInteger.getAndIncrement();
        if (function1 != null && atomicInteger.get() == list.size()) {
            function1.invoke(Boolean.TRUE);
            return null;
        }
        return null;
    }

    public AObjectS152S0300000_6(Object obj, Object obj2, Object obj3, int i) {
        this.$t = i;
        this.l0 = obj;
        this.l1 = obj2;
        this.l2 = obj3;
    }
}
