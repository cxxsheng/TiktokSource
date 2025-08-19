package Y;

import X.C19326610cX;
import X.C21223317um;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes38.dex */
public class AObjectS5S0001000_42 implements Function1 {
    public final int $t;
    public int i0;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            case 2:
                return invoke$2(this, obj);
            default:
                return null;
        }
    }

    public AObjectS5S0001000_42(int i, int i2) {
        this.$t = i2;
        this.i0 = i;
    }

    public static final Object invoke$0(AObjectS5S0001000_42 aObjectS5S0001000_42, Object obj) {
        C19326610cX c19326610cX = (C19326610cX) obj;
        c19326610cX.LIZ = aObjectS5S0001000_42.i0;
        c19326610cX.LIZIZ = 1005;
        return null;
    }

    public static final Object invoke$1(AObjectS5S0001000_42 aObjectS5S0001000_42, Object obj) {
        int i = aObjectS5S0001000_42.i0;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("cancelMatch ");
        sb.append(i);
        sb.append(" success");
        C21223317um.LIZJ(4, "ttlive_anchor_link_match", StringBuilderCache.release(sb), null);
        return Unit.INSTANCE;
    }

    public static final Object invoke$2(AObjectS5S0001000_42 aObjectS5S0001000_42, Object obj) {
        int i = aObjectS5S0001000_42.i0;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("cancelMatch ");
        sb.append(i);
        sb.append(" failed ");
        sb.append(obj);
        C21223317um.LIZJ(4, "ttlive_anchor_link_match", StringBuilderCache.release(sb), null);
        return Unit.INSTANCE;
    }
}
