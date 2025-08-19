package Y;

import com.ss.android.ugc.aweme.feed.model.Aweme;
import kotlin.jvm.functions.Function1;

/* loaded from: classes15.dex */
public class AObjectS115S0000000_21 implements Function1 {
    public final int $t;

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

    public AObjectS115S0000000_21(int i) {
        this.$t = i;
    }

    public static final Object invoke$0(AObjectS115S0000000_21 aObjectS115S0000000_21, Object obj) {
        Aweme aweme = (Aweme) obj;
        if (aweme != null) {
            return aweme.getAid();
        }
        return null;
    }

    public static final Object invoke$1(AObjectS115S0000000_21 aObjectS115S0000000_21, Object obj) {
        Aweme aweme = (Aweme) obj;
        if (aweme != null) {
            return aweme.getAid();
        }
        return null;
    }
}
