package Y;

import X.AnonymousClass1587;
import X.C155W;
import X.C158B;
import kotlin.jvm.functions.Function0;

/* loaded from: classes37.dex */
public class AObjectS344S0200000_41 implements Function0 {
    public final int $t;
    public Object l0;
    public Object l1;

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

    public static final Object invoke$0(AObjectS344S0200000_41 aObjectS344S0200000_41) {
        AnonymousClass1587 anonymousClass1587 = (AnonymousClass1587) aObjectS344S0200000_41.l0;
        return anonymousClass1587.LJI.LIZ((C155W) aObjectS344S0200000_41.l1);
    }

    public static final Object invoke$1(AObjectS344S0200000_41 aObjectS344S0200000_41) {
        AnonymousClass1587 anonymousClass1587 = (AnonymousClass1587) aObjectS344S0200000_41.l0;
        C155W c155w = (C155W) aObjectS344S0200000_41.l1;
        C158B c158b = anonymousClass1587.LJII.get(c155w.getService());
        if (c158b != null) {
            return c158b.LIZ(c155w);
        }
        return null;
    }

    public AObjectS344S0200000_41(AnonymousClass1587 anonymousClass1587, C155W c155w, int i) {
        this.$t = i;
        this.l0 = anonymousClass1587;
        this.l1 = c155w;
    }
}
