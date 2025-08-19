package Y;

import X.C20782516Ea;
import android.content.DialogInterface;

/* loaded from: classes38.dex */
public class ACListenerS209S0000000_42 implements DialogInterface.OnClickListener {
    public final int $t;

    public static final void onClick$5(ACListenerS209S0000000_42 aCListenerS209S0000000_42, DialogInterface dialogInterface, int i) {
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) {
        switch (this.$t) {
            case 0:
                C20782516Ea.LIZ();
                break;
            case 1:
                C20782516Ea.LIZ();
                break;
            case 2:
                C20782516Ea.LIZ();
                break;
            case 3:
                C20782516Ea.LIZ();
                break;
            case 4:
                dialogInterface.dismiss();
                break;
            case 5:
                onClick$5(this, dialogInterface, i);
                break;
        }
    }

    public ACListenerS209S0000000_42(int i) {
        this.$t = i;
    }
}
