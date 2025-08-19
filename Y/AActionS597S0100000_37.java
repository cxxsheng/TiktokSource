package Y;

import X.C567980M9h;
import androidx.core.util.Consumer;
import io.reactivex.functions.Action;
import kotlin.jvm.functions.Function0;

/* loaded from: classes32.dex */
public class AActionS597S0100000_37 implements Action {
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

    public static final void run$0(AActionS597S0100000_37 aActionS597S0100000_37) {
        ((C567980M9h) aActionS597S0100000_37.l0).LIZ();
    }

    public static final void run$1(AActionS597S0100000_37 aActionS597S0100000_37) {
        ((Function0) aActionS597S0100000_37.l0).invoke();
    }

    public static final void run$2(AActionS597S0100000_37 aActionS597S0100000_37) {
        ((Consumer) aActionS597S0100000_37.l0).accept(Boolean.TRUE);
    }

    public AActionS597S0100000_37(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }
}
