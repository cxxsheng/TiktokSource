package Y;

import android.content.DialogInterface;

/* loaded from: classes48.dex */
public class ACListenerS211S0000000_51 implements DialogInterface.OnClickListener {
    public final int $t;

    public static final void onClick$1(ACListenerS211S0000000_51 aCListenerS211S0000000_51, DialogInterface dialogInterface, int i) {
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) {
        switch (this.$t) {
            case 0:
                dialogInterface.dismiss();
                break;
            case 1:
                onClick$1(this, dialogInterface, i);
                break;
            case 2:
                dialogInterface.dismiss();
                break;
            case 3:
                dialogInterface.dismiss();
                break;
            case 4:
                dialogInterface.dismiss();
                break;
        }
    }

    public ACListenerS211S0000000_51(int i) {
        this.$t = i;
    }
}
