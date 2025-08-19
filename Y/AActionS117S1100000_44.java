package Y;

import X.C2194221AnR;
import io.reactivex.functions.Action;

/* loaded from: classes40.dex */
public class AActionS117S1100000_44 implements Action {
    public final int $t;
    public Object l1;
    public String s0;

    @Override // io.reactivex.functions.Action
    public final void run() {
        switch (this.$t) {
            case 0:
                run$0(this);
                break;
            case 1:
                run$1(this);
                break;
        }
    }

    public static final void run$0(AActionS117S1100000_44 aActionS117S1100000_44) {
        ((C2194221AnR) aActionS117S1100000_44.l1).LJJJLZIJ().remove(aActionS117S1100000_44.s0);
    }

    public static final void run$1(AActionS117S1100000_44 aActionS117S1100000_44) {
        ((C2194221AnR) aActionS117S1100000_44.l1).LJJJLZIJ().remove(aActionS117S1100000_44.s0);
    }

    public AActionS117S1100000_44(C2194221AnR c2194221AnR, String str, int i) {
        this.$t = i;
        this.l1 = c2194221AnR;
        this.s0 = str;
    }
}
