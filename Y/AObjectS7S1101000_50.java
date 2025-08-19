package Y;

import X.C2307071FCc;
import X.C2307081FCd;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import t.TimonTransmit;

/* loaded from: classes47.dex */
public class AObjectS7S1101000_50 implements Function1 {
    public final int $t;
    public int i2;
    public Object l1;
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

    public static final Object invoke$0(AObjectS7S1101000_50 aObjectS7S1101000_50, Object obj) {
        C2307071FCc c2307071FCc = (C2307071FCc) aObjectS7S1101000_50.l1;
        TimonTransmit.android_app_Activity_runOnUiThread(c2307071FCc.LJFF, new ARunnableS11S1201000_50(aObjectS7S1101000_50.i2, c2307071FCc, (Integer) obj, aObjectS7S1101000_50.s0, 0));
        return Unit.INSTANCE;
    }

    public static final Object invoke$1(AObjectS7S1101000_50 aObjectS7S1101000_50, Object obj) {
        C2307081FCd c2307081FCd = (C2307081FCd) aObjectS7S1101000_50.l1;
        TimonTransmit.android_app_Activity_runOnUiThread(c2307081FCd.LJFF, new ARunnableS11S1201000_50(aObjectS7S1101000_50.i2, c2307081FCd, (Integer) obj, aObjectS7S1101000_50.s0, 1));
        return Unit.INSTANCE;
    }

    public AObjectS7S1101000_50(Object obj, int i, String str, int i2) {
        this.$t = i2;
        this.l1 = obj;
        this.i2 = i;
        this.s0 = str;
    }
}
