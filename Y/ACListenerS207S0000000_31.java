package Y;

import android.content.DialogInterface;

/* loaded from: classes26.dex */
public class ACListenerS207S0000000_31 implements DialogInterface.OnClickListener {
    public final int $t;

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

    public ACListenerS207S0000000_31(int i) {
        this.$t = i;
    }

    public static final void onClick$0(ACListenerS207S0000000_31 aCListenerS207S0000000_31, DialogInterface dialogInterface, int i) {
        if (dialogInterface != null) {
            dialogInterface.dismiss();
        }
    }
}
