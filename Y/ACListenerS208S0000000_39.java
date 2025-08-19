package Y;

import android.content.DialogInterface;

/* loaded from: classes35.dex */
public class ACListenerS208S0000000_39 implements DialogInterface.OnClickListener {
    public final int $t;

    public static final void onClick$0(ACListenerS208S0000000_39 aCListenerS208S0000000_39, DialogInterface dialogInterface, int i) {
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) {
        switch (this.$t) {
            case 0:
                onClick$0(this, dialogInterface, i);
                break;
            case 1:
                dialogInterface.dismiss();
                break;
        }
    }

    public ACListenerS208S0000000_39(int i) {
        this.$t = i;
    }
}
