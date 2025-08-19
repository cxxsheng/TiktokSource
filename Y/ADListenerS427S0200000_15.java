package Y;

import android.content.DialogInterface;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Ref;

/* loaded from: classes8.dex */
public class ADListenerS427S0200000_15 implements DialogInterface.OnDismissListener {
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
            case 2:
                onDismiss$2(this, dialogInterface);
                break;
        }
    }

    public static final void onDismiss$1(ADListenerS427S0200000_15 aDListenerS427S0200000_15, DialogInterface dialogInterface) {
        if (!((Ref.BooleanRef) aDListenerS427S0200000_15.l0).element) {
            ((Function0) aDListenerS427S0200000_15.l1).invoke();
        }
    }

    public static final void onDismiss$0(ADListenerS427S0200000_15 aDListenerS427S0200000_15, DialogInterface dialogInterface) {
        Function0 function0;
        if (!((Ref.BooleanRef) aDListenerS427S0200000_15.l0).element && (function0 = (Function0) aDListenerS427S0200000_15.l1) != null) {
            function0.invoke();
        }
    }

    public static final void onDismiss$2(ADListenerS427S0200000_15 aDListenerS427S0200000_15, DialogInterface dialogInterface) {
        Function0 function0;
        if (!((Ref.BooleanRef) aDListenerS427S0200000_15.l0).element && (function0 = (Function0) aDListenerS427S0200000_15.l1) != null) {
            function0.invoke();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ADListenerS427S0200000_15(Ref.BooleanRef booleanRef, Ref.BooleanRef booleanRef2, Function0<Unit> function0) {
        this.$t = function0;
        this.l0 = booleanRef;
        this.l1 = booleanRef2;
    }
}
