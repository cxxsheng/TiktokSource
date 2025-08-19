package Y;

import android.content.DialogInterface;

/* loaded from: classes14.dex */
public class ACListenerS205S0000000_20 implements DialogInterface.OnClickListener {
    public final int $t;

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) {
        switch (this.$t) {
            case 0:
                dialogInterface.cancel();
                break;
            case 1:
                dialogInterface.cancel();
                break;
        }
    }

    public ACListenerS205S0000000_20(int i) {
        this.$t = i;
    }
}
