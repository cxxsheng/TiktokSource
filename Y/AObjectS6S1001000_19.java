package Y;

import X.C821170W3c;
import X.C821320W3r;
import kotlin.jvm.functions.Function1;

/* loaded from: classes13.dex */
public class AObjectS6S1001000_19 implements Function1 {
    public final int $t;
    public int i1;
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

    public static final Object invoke$0(AObjectS6S1001000_19 aObjectS6S1001000_19, Object obj) {
        int i = aObjectS6S1001000_19.i1;
        String str = aObjectS6S1001000_19.s0;
        C821170W3c c821170W3c = (C821170W3c) obj;
        c821170W3c.LIZIZ = i;
        c821170W3c.LIZJ = str;
        c821170W3c.LIZ = true;
        return null;
    }

    public static final Object invoke$1(AObjectS6S1001000_19 aObjectS6S1001000_19, Object obj) {
        int i = aObjectS6S1001000_19.i1;
        String str = aObjectS6S1001000_19.s0;
        C821320W3r c821320W3r = (C821320W3r) obj;
        c821320W3r.LJ = i;
        c821320W3r.LJFF = str;
        return null;
    }

    public AObjectS6S1001000_19(int i, String str, int i2) {
        this.$t = i2;
        this.i1 = i;
        this.s0 = str;
    }
}
