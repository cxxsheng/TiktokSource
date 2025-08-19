package Y;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.functions.Function0;

/* loaded from: classes53.dex */
public class AObjectS11S0001000_7 implements Function0 {
    public final int $t;
    public int i0;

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

    public static final Object invoke$0(AObjectS11S0001000_7 aObjectS11S0001000_7) {
        int i = aObjectS11S0001000_7.i0;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("on delete pos ");
        sb.append(i);
        return StringBuilderCache.release(sb);
    }

    public static final Object invoke$1(AObjectS11S0001000_7 aObjectS11S0001000_7) {
        int i = aObjectS11S0001000_7.i0;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("on delete count ");
        sb.append(i);
        return StringBuilderCache.release(sb);
    }

    public AObjectS11S0001000_7(int i, int i2) {
        this.$t = i2;
        this.i0 = i;
    }
}
