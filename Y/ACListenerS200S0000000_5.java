package Y;

import X.C270050AbQ;
import android.content.DialogInterface;
import com.bytedance.android.livesdk.rxbus.RxBus;

/* loaded from: classes51.dex */
public class ACListenerS200S0000000_5 implements DialogInterface.OnClickListener {
    public final int $t;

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

    public ACListenerS200S0000000_5(int i) {
        this.$t = i;
    }

    public static final void onClick$0(ACListenerS200S0000000_5 aCListenerS200S0000000_5, DialogInterface dialogInterface, int i) {
        RxBus.LIZJ().LIZ(new C270050AbQ(false));
        dialogInterface.dismiss();
    }

    public static final void onClick$1(ACListenerS200S0000000_5 aCListenerS200S0000000_5, DialogInterface dialogInterface, int i) {
        RxBus.LIZJ().LIZ(new C270050AbQ(false));
        dialogInterface.dismiss();
    }
}
