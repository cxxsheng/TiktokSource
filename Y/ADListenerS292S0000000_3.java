package Y;

import X.C1805406vR;
import android.content.DialogInterface;
import com.bytedance.android.livesdk.rxbus.RxBus;

/* loaded from: classes34.dex */
public class ADListenerS292S0000000_3 implements DialogInterface.OnDismissListener {
    public final int $t;

    public static final void onDismiss$1(ADListenerS292S0000000_3 aDListenerS292S0000000_3, DialogInterface dialogInterface) {
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        switch (this.$t) {
            case 0:
                onDismiss$0(this, dialogInterface);
                break;
            case 1:
                onDismiss$1(this, dialogInterface);
                break;
        }
    }

    public ADListenerS292S0000000_3(int i) {
        this.$t = i;
    }

    public ADListenerS292S0000000_3(boolean z, int i) {
        this.$t = i;
    }

    public static final void onDismiss$0(ADListenerS292S0000000_3 aDListenerS292S0000000_3, DialogInterface dialogInterface) {
        RxBus.LIZJ().LIZ(new C1805406vR());
    }
}
