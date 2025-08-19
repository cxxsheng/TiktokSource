package Y;

import X.C2397161Ilz;
import io.reactivex.functions.Action;

/* loaded from: classes50.dex */
public class AActionS611S0100000_53 implements Action {
    public final int $t;
    public Object l0;

    @Override // io.reactivex.functions.Action
    public final void run() {
        switch (this.$t) {
            case 0:
                run$0(this);
                break;
            case 1:
                run$1(this);
                break;
            case 2:
                run$2(this);
                break;
        }
    }

    public static final void run$1(AActionS611S0100000_53 aActionS611S0100000_53) {
        ((C2397161Ilz) aActionS611S0100000_53.l0).a.onComplete();
    }

    public static final void run$0(AActionS611S0100000_53 aActionS611S0100000_53) {
        ((C2397161Ilz) aActionS611S0100000_53.l0).a.onNext(null);
        ((C2397161Ilz) aActionS611S0100000_53.l0).a.onComplete();
    }

    public static final void run$2(AActionS611S0100000_53 aActionS611S0100000_53) {
        ((C2397161Ilz) aActionS611S0100000_53.l0).a.onNext(null);
        ((C2397161Ilz) aActionS611S0100000_53.l0).a.onComplete();
    }

    public AActionS611S0100000_53(C2397161Ilz c2397161Ilz, int i) {
        this.$t = i;
        this.l0 = c2397161Ilz;
    }
}
