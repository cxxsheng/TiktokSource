package Y;

import X.C1775360wBv;
import X.C1795780wir;
import X.RunnableC1801290wrk;
import android.content.DialogInterface;
import androidx.fragment.app.FragmentActivity;

/* loaded from: classes30.dex */
public class ACListenerS557S0100000_35 implements DialogInterface.OnClickListener {
    public final int $t;
    public Object l0;

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) {
        switch (this.$t) {
            case 0:
                onClick$0(this, dialogInterface, i);
                break;
            case 1:
                onClick$1(this, dialogInterface, i);
                break;
            case 2:
                onClick$2(this, dialogInterface, i);
                break;
            case 3:
                onClick$3(this, dialogInterface, i);
                break;
            case 4:
                onClick$4(this, dialogInterface, i);
                break;
        }
    }

    public ACListenerS557S0100000_35(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }

    public static final void onClick$0(ACListenerS557S0100000_35 aCListenerS557S0100000_35, DialogInterface dialogInterface, int i) {
        ((C1775360wBv) aCListenerS557S0100000_35.l0).LIZ.finish();
    }

    public static final void onClick$1(ACListenerS557S0100000_35 aCListenerS557S0100000_35, DialogInterface dialogInterface, int i) {
        C1795780wir.LIZ().LJII().LJIIZILJ((FragmentActivity) aCListenerS557S0100000_35.l0);
    }

    public static final void onClick$2(ACListenerS557S0100000_35 aCListenerS557S0100000_35, DialogInterface dialogInterface, int i) {
        C1795780wir.LIZ().LJII().LJIIZILJ((FragmentActivity) aCListenerS557S0100000_35.l0);
    }

    public static final void onClick$3(ACListenerS557S0100000_35 aCListenerS557S0100000_35, DialogInterface dialogInterface, int i) {
        ((RunnableC1801290wrk) aCListenerS557S0100000_35.l0).c.onCancelClick();
    }

    public static final void onClick$4(ACListenerS557S0100000_35 aCListenerS557S0100000_35, DialogInterface dialogInterface, int i) {
        ((RunnableC1801290wrk) aCListenerS557S0100000_35.l0).c.onConfirmClick();
    }
}
