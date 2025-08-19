package Y;

import X.C1B2O;
import X.C20234413zf;
import X.C20234513zg;
import X.C20234613zh;
import android.view.View;

/* loaded from: classes21.dex */
public class ACListenerS64S0100000_27 implements View.OnClickListener {
    public final int $t;
    public Object l0;

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.$t) {
            case 0:
                onClick$0(this, view);
                break;
            case 1:
                onClick$1(this, view);
                break;
            case 2:
                onClick$2(this, view);
                break;
        }
    }

    public ACListenerS64S0100000_27(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }

    public static final void onClick$1(ACListenerS64S0100000_27 aCListenerS64S0100000_27, View view) {
        ((C20234513zg) aCListenerS64S0100000_27.l0).nf(false);
    }

    public static final void onClick$2(ACListenerS64S0100000_27 aCListenerS64S0100000_27, View view) {
        C20234413zf c20234413zf = (C20234413zf) aCListenerS64S0100000_27.l0;
        int i = C20234413zf.Z;
        c20234413zf.nf(false);
    }

    public static final void onClick$0(ACListenerS64S0100000_27 aCListenerS64S0100000_27, View view) {
        C20234613zh c20234613zh = (C20234613zh) aCListenerS64S0100000_27.l0;
        if (c20234613zh.getFragment() instanceof C20234513zg) {
            ((C1B2O) c20234613zh.getFragment()).nf(false);
        }
    }
}
