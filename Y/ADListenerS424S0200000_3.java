package Y;

import X.C07EM;
import android.app.Dialog;
import android.content.DialogInterface;
import com.bytedance.android.livesdk.chatroom.multitask.LiveIndependentDialog;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Ref;

/* loaded from: classes34.dex */
public class ADListenerS424S0200000_3 implements DialogInterface.OnDismissListener {
    public final int $t;
    public Object l0;
    public Object l1;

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

    public static final void onDismiss$1(ADListenerS424S0200000_3 aDListenerS424S0200000_3, DialogInterface dialogInterface) {
        ((Function1) aDListenerS424S0200000_3.l0).invoke(((Ref.ObjectRef) aDListenerS424S0200000_3.l1).element);
    }

    public static final void onDismiss$0(ADListenerS424S0200000_3 aDListenerS424S0200000_3, DialogInterface dialogInterface) {
        Function1<? super Dialog, Unit> function1 = ((C07EM) aDListenerS424S0200000_3.l0).LIZIZ.LJ;
        if (function1 != null) {
            function1.invoke((LiveIndependentDialog) aDListenerS424S0200000_3.l1);
        }
    }

    public ADListenerS424S0200000_3(Object obj, Object obj2, int i) {
        this.$t = i;
        this.l0 = obj;
        this.l1 = obj2;
    }
}
