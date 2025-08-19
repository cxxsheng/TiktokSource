package Y;

import android.content.DialogInterface;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Result;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Ref;

/* loaded from: classes45.dex */
public class ACListenerS240S0200000_4 implements DialogInterface.OnClickListener {
    public final int $t;
    public Object l0;
    public Object l1;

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

    /* JADX WARN: Multi-variable type inference failed */
    public ACListenerS240S0200000_4(Object obj, AtomicBoolean atomicBoolean, Function1<? super Boolean, Unit> function1) {
        this.$t = function1;
        this.l0 = obj;
        this.l1 = atomicBoolean;
    }

    public static final void onClick$0(ACListenerS240S0200000_4 aCListenerS240S0200000_4, DialogInterface dialogInterface, int i) {
        Ref.BooleanRef booleanRef = (Ref.BooleanRef) aCListenerS240S0200000_4.l0;
        if (!booleanRef.element) {
            booleanRef.element = true;
            Continuation continuation = (Continuation) aCListenerS240S0200000_4.l1;
            Boolean bool = Boolean.FALSE;
            Result.m1866constructorimpl(bool);
            continuation.resumeWith(bool);
        }
    }

    public static final void onClick$1(ACListenerS240S0200000_4 aCListenerS240S0200000_4, DialogInterface dialogInterface, int i) {
        if (i != -3) {
            if (i == -1) {
                ((AtomicBoolean) aCListenerS240S0200000_4.l0).set(true);
                Function1 function1 = (Function1) aCListenerS240S0200000_4.l1;
                if (function1 != null) {
                    function1.invoke(Boolean.FALSE);
                }
            }
        } else {
            ((AtomicBoolean) aCListenerS240S0200000_4.l0).set(true);
            Function1 function12 = (Function1) aCListenerS240S0200000_4.l1;
            if (function12 != null) {
                function12.invoke(Boolean.TRUE);
            }
        }
        if (dialogInterface != null) {
            dialogInterface.dismiss();
        }
    }
}
