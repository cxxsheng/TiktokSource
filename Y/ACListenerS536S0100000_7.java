package Y;

import X.C0DRL;
import android.content.DialogInterface;
import com.bytedance.android.ui.ec.widget.dialog.ECAlertDialog;
import com.ss.android.ShowDialogActivity;
import kotlin.jvm.functions.Function2;

/* loaded from: classes53.dex */
public class ACListenerS536S0100000_7 implements DialogInterface.OnClickListener {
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
        }
    }

    public ACListenerS536S0100000_7(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }

    public static final void onClick$0(ACListenerS536S0100000_7 aCListenerS536S0100000_7, DialogInterface dialogInterface, int i) {
        ((ECAlertDialog) aCListenerS536S0100000_7.l0).cancel();
    }

    public static final void onClick$2(ACListenerS536S0100000_7 aCListenerS536S0100000_7, DialogInterface dialogInterface, int i) {
        ((ShowDialogActivity) aCListenerS536S0100000_7.l0).finish();
    }

    public static final void onClick$1(ACListenerS536S0100000_7 aCListenerS536S0100000_7, DialogInterface dialogInterface, int i) {
        C0DRL c0drl = new C0DRL();
        c0drl.a = "cancel";
        c0drl.post(null, null);
        ((Function2) aCListenerS536S0100000_7.l0).invoke(Boolean.FALSE, Boolean.TRUE);
    }
}
