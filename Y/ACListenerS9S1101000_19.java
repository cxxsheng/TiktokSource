package Y;

import X.C0VSY;
import X.C0W66;
import X.C0W6I;
import android.content.DialogInterface;

/* loaded from: classes13.dex */
public class ACListenerS9S1101000_19 implements DialogInterface.OnClickListener {
    public final int $t;
    public int i2;
    public Object l1;
    public String s0;

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) {
        switch (this.$t) {
            case 0:
                onClick$0(this, dialogInterface, i);
                break;
            case 1:
                onClick$1(this, dialogInterface, i);
                break;
        }
    }

    public static final void onClick$0(ACListenerS9S1101000_19 aCListenerS9S1101000_19, DialogInterface dialogInterface, int i) {
        ((C0VSY) aCListenerS9S1101000_19.l1).LIZ(aCListenerS9S1101000_19.i2, aCListenerS9S1101000_19.s0);
    }

    public static final void onClick$1(ACListenerS9S1101000_19 aCListenerS9S1101000_19, DialogInterface dialogInterface, int i) {
        int i2 = aCListenerS9S1101000_19.i2;
        C0W6I c0w6i = (C0W6I) aCListenerS9S1101000_19.l1;
        C0W66.LIZ(i2, c0w6i.a, aCListenerS9S1101000_19.s0);
    }

    public ACListenerS9S1101000_19(int i, Object obj, String str, int i2) {
        this.$t = i2;
        this.i2 = i;
        this.l1 = obj;
        this.s0 = str;
    }
}
