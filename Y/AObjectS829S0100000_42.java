package Y;

import X.C15B2;
import X.C20523015Cf;
import X.C21223317um;
import com.bytedance.android.live.revlink.link.biz.component.BreakThroughBarUIOperation;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;

/* loaded from: classes38.dex */
public class AObjectS829S0100000_42 implements Function3 {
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

    public AObjectS829S0100000_42(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }

    public static final Object invoke$0(AObjectS829S0100000_42 aObjectS829S0100000_42, Object obj, Object obj2, Object obj3) {
        ((C15B2) aObjectS829S0100000_42.l0).LIZ();
        return null;
    }

    public static final Object invoke$1(AObjectS829S0100000_42 aObjectS829S0100000_42, Object obj, Object obj2, Object obj3) {
        BreakThroughBarUIOperation breakThroughBarUIOperation = (BreakThroughBarUIOperation) aObjectS829S0100000_42.l0;
        breakThroughBarUIOperation.getClass();
        String strLIZ = C20523015Cf.LIZ(breakThroughBarUIOperation);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("BreakThroughUIOperationImpl load fail with url: ");
        sb.append((String) obj2);
        sb.append(" and reason :");
        sb.append((String) obj3);
        C21223317um.LIZJ(4, strLIZ, StringBuilderCache.release(sb), null);
        return Unit.INSTANCE;
    }
}
