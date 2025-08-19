package Y;

import X.C1361020lPd;
import X.C1361030lPe;
import android.content.Context;
import androidx.core.content.ContextCompat;
import io.reactivex.functions.Action;

/* loaded from: classes24.dex */
public class AActionS51S0201000_29 implements Action {
    public final int $t;
    public int i2;
    public Object l0;
    public Object l1;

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

    public static final void run$0(AActionS51S0201000_29 aActionS51S0201000_29) {
        ((C1361020lPd) aActionS51S0201000_29.l0).LIZ.setBackground(ContextCompat.getDrawable((Context) aActionS51S0201000_29.l1, aActionS51S0201000_29.i2));
    }

    public static final void run$1(AActionS51S0201000_29 aActionS51S0201000_29) {
        ((C1361030lPe) aActionS51S0201000_29.l0).LIZ.setBackground(ContextCompat.getDrawable((Context) aActionS51S0201000_29.l1, aActionS51S0201000_29.i2));
    }

    public AActionS51S0201000_29(Object obj, Object obj2, int i, int i2) {
        this.$t = i2;
        this.l0 = obj;
        this.l1 = obj2;
        this.i2 = i;
    }
}
