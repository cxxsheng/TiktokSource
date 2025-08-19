package Y;

import X.C0W6I;
import X.C0W6M;
import X.C821320W3r;
import kotlin.jvm.functions.Function1;

/* loaded from: classes13.dex */
public class AObjectS5S1101000_19 implements Function1 {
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

    public static final Object invoke$0(AObjectS5S1101000_19 aObjectS5S1101000_19, Object obj) {
        C0W6I c0w6i = (C0W6I) aObjectS5S1101000_19.l1;
        int i = aObjectS5S1101000_19.i2;
        String str = aObjectS5S1101000_19.s0;
        C821320W3r c821320W3r = (C821320W3r) obj;
        c821320W3r.LIZLLL = c0w6i.a;
        c821320W3r.LJ = i;
        c821320W3r.LJFF = str;
        return null;
    }

    public static final Object invoke$1(AObjectS5S1101000_19 aObjectS5S1101000_19, Object obj) {
        int i;
        C0W6M c0w6m = (C0W6M) aObjectS5S1101000_19.l1;
        int i2 = aObjectS5S1101000_19.i2;
        String str = aObjectS5S1101000_19.s0;
        C821320W3r c821320W3r = (C821320W3r) obj;
        if (c0w6m.a == 0) {
            i = 1;
        } else {
            i = 0;
        }
        c821320W3r.LIZLLL = i;
        c821320W3r.LJ = i2;
        c821320W3r.LJFF = str;
        return null;
    }

    public AObjectS5S1101000_19(int i, Object obj, String str, int i2) {
        this.$t = i2;
        this.l1 = obj;
        this.i2 = i;
        this.s0 = str;
    }
}
