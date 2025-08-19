package Y;

import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import kotlin.jvm.functions.Function1;

/* loaded from: classes9.dex */
public class AObjectS0S0000100_16 implements Function1 {
    public final int $t;
    public long j0;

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

    public AObjectS0S0000100_16(long j, int i) {
        this.$t = i;
        this.j0 = j;
    }

    public static final Object invoke$0(AObjectS0S0000100_16 aObjectS0S0000100_16, Object obj) {
        ((EventMapBuilder) obj).appendParam("duration", aObjectS0S0000100_16.j0);
        return null;
    }

    public static final Object invoke$1(AObjectS0S0000100_16 aObjectS0S0000100_16, Object obj) {
        ((EventMapBuilder) obj).appendParam("duration", aObjectS0S0000100_16.j0);
        return null;
    }
}
