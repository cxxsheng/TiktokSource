package Y;

import X.C20878916gK;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;

/* loaded from: classes39.dex */
public class AObjectS291S0000000_43 implements Function3 {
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

    public AObjectS291S0000000_43(int i) {
        this.$t = i;
    }

    public static final Object invoke$0(AObjectS291S0000000_43 aObjectS291S0000000_43, Object obj, Object obj2, Object obj3) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("load annie banner failed, url=");
        sb.append((String) obj2);
        sb.append(", reason=");
        sb.append((String) obj3);
        C20878916gK.LIZIZ("ttlive_recharge", StringBuilderCache.release(sb), null);
        return Unit.INSTANCE;
    }

    public static final Object invoke$1(AObjectS291S0000000_43 aObjectS291S0000000_43, Object obj, Object obj2, Object obj3) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("load anniex banner failed, url=");
        sb.append((String) obj2);
        sb.append(", reason=");
        sb.append((String) obj3);
        C20878916gK.LIZIZ("ttlive_recharge", StringBuilderCache.release(sb), null);
        return Unit.INSTANCE;
    }
}
