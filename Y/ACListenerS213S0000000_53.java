package Y;

import X.C0HZA;
import android.content.DialogInterface;

/* loaded from: classes50.dex */
public class ACListenerS213S0000000_53 implements DialogInterface.OnClickListener {
    public final int $t;

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) {
        switch (this.$t) {
            case 0:
                C0HZA.LIZIZ("MagicOsCustomPermissionDialogAbility", "[addButtonToFinalView]agree button click");
                break;
            case 1:
                C0HZA.LIZIZ("MagicOsCustomPermissionDialogAbility", "[addButtonToFinalView]reject button click");
                break;
        }
    }

    public ACListenerS213S0000000_53(int i) {
        this.$t = i;
    }
}
