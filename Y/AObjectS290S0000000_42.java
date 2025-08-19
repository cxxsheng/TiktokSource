package Y;

import X.C21223317um;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;

/* loaded from: classes38.dex */
public class AObjectS290S0000000_42 implements Function3 {
    public final int $t;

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

    public AObjectS290S0000000_42(int i) {
        this.$t = i;
    }

    public static final Object invoke$0(AObjectS290S0000000_42 aObjectS290S0000000_42, Object obj, Object obj2, Object obj3) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("BreakThroughUIOperationImpl load fail with url: ");
        sb.append((String) obj2);
        sb.append(" and reason :");
        sb.append((String) obj3);
        C21223317um.LIZJ(4, "DoubleNativeComponent", StringBuilderCache.release(sb), null);
        return Unit.INSTANCE;
    }

    public static final Object invoke$1(AObjectS290S0000000_42 aObjectS290S0000000_42, Object obj, Object obj2, Object obj3) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("load fail with url: ");
        sb.append((String) obj2);
        sb.append(" and reason :");
        sb.append((String) obj3);
        C21223317um.LIZJ(4, "DoubleNativeComponent", StringBuilderCache.release(sb), null);
        return Unit.INSTANCE;
    }
}
