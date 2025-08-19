package Y;

import X.C215293197g;
import com.ss.android.ugc.aweme.feed.experiment.PitayaRefactoringAB;
import com.ss.android.ugc.aweme.rank.impl.recommend.RFRServiceImpl;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes21.dex */
public class AObjectS3S0001000_27 implements Function1 {
    public final int $t;
    public int i0;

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

    public AObjectS3S0001000_27(int i, int i2) {
        this.$t = i2;
        this.i0 = i;
    }

    public static final Object invoke$1(AObjectS3S0001000_27 aObjectS3S0001000_27, Object obj) {
        int i = aObjectS3S0001000_27.i0;
        Long sec = (Long) obj;
        Intrinsics.checkNotNullParameter(sec, "sec");
        return Long.valueOf(i - sec.longValue());
    }

    public static final Object invoke$0(AObjectS3S0001000_27 aObjectS3S0001000_27, Object obj) {
        int i = aObjectS3S0001000_27.i0;
        Integer num = (Integer) obj;
        C215293197g.LIZIZ.LJJIL().LJI(num.intValue(), i, 1, false);
        if (PitayaRefactoringAB.LIZ()) {
            RFRServiceImpl.LJIIIIZZ().LJII(num.intValue(), i);
            return null;
        }
        return null;
    }
}
