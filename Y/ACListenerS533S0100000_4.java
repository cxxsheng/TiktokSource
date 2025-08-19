package Y;

import android.app.Dialog;
import android.content.DialogInterface;
import com.ss.android.ugc.aweme.im.filescan.FileDownloadAndScanActivity;
import kotlin.Result;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes45.dex */
public class ACListenerS533S0100000_4 implements DialogInterface.OnClickListener {
    public final int $t;
    public Object l0;

    public static final /* synthetic */ void onClick$3(ACListenerS533S0100000_4 aCListenerS533S0100000_4, DialogInterface dialogInterface, int i) {
        ((Function2) aCListenerS533S0100000_4.l0).invoke(dialogInterface, Integer.valueOf(i));
    }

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
            case 3:
                onClick$3(this, dialogInterface, i);
                break;
            case 4:
                onClick$4(this, dialogInterface, i);
                break;
            case 5:
                onClick$5(this, dialogInterface, i);
                break;
            case 6:
                onClick$6(this, dialogInterface, i);
                break;
            case 7:
                onClick$7(this, dialogInterface, i);
                break;
            case 8:
                onClick$8(this, dialogInterface, i);
                break;
            case 9:
                onClick$9(this, dialogInterface, i);
                break;
            case 10:
                onClick$10(this, dialogInterface, i);
                break;
            case 11:
                onClick$11(this, dialogInterface, i);
                break;
        }
    }

    public ACListenerS533S0100000_4(Function2 function, int i) {
        this.$t = i;
        Intrinsics.checkNotNullParameter(function, "function");
        this.l0 = function;
    }

    public ACListenerS533S0100000_4(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }

    public static final void onClick$4(ACListenerS533S0100000_4 aCListenerS533S0100000_4, DialogInterface dialogInterface, int i) {
        ((Function0) aCListenerS533S0100000_4.l0).invoke();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void onClick$0(ACListenerS533S0100000_4 aCListenerS533S0100000_4, DialogInterface dialogInterface, int i) {
        Dialog dialog = (Dialog) ((Ref.ObjectRef) aCListenerS533S0100000_4.l0).element;
        if (dialog != null) {
            dialog.dismiss();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void onClick$1(ACListenerS533S0100000_4 aCListenerS533S0100000_4, DialogInterface dialogInterface, int i) {
        Dialog dialog = (Dialog) ((Ref.ObjectRef) aCListenerS533S0100000_4.l0).element;
        if (dialog != null) {
            dialog.dismiss();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void onClick$2(ACListenerS533S0100000_4 aCListenerS533S0100000_4, DialogInterface dialogInterface, int i) {
        Dialog dialog = (Dialog) ((Ref.ObjectRef) aCListenerS533S0100000_4.l0).element;
        if (dialog != null) {
            dialog.dismiss();
        }
    }

    public static final void onClick$6(ACListenerS533S0100000_4 aCListenerS533S0100000_4, DialogInterface dialogInterface, int i) {
        Continuation continuation = (Continuation) aCListenerS533S0100000_4.l0;
        Boolean bool = Boolean.FALSE;
        Result.m1866constructorimpl(bool);
        continuation.resumeWith(bool);
        dialogInterface.dismiss();
    }

    public static final void onClick$7(ACListenerS533S0100000_4 aCListenerS533S0100000_4, DialogInterface dialogInterface, int i) {
        Continuation continuation = (Continuation) aCListenerS533S0100000_4.l0;
        Boolean bool = Boolean.TRUE;
        Result.m1866constructorimpl(bool);
        continuation.resumeWith(bool);
        dialogInterface.dismiss();
    }

    public static final void onClick$8(ACListenerS533S0100000_4 aCListenerS533S0100000_4, DialogInterface dialogInterface, int i) {
        Continuation continuation = (Continuation) aCListenerS533S0100000_4.l0;
        Boolean bool = Boolean.FALSE;
        Result.m1866constructorimpl(bool);
        continuation.resumeWith(bool);
        dialogInterface.dismiss();
    }

    public static final void onClick$9(ACListenerS533S0100000_4 aCListenerS533S0100000_4, DialogInterface dialogInterface, int i) {
        Continuation continuation = (Continuation) aCListenerS533S0100000_4.l0;
        Boolean bool = Boolean.TRUE;
        Result.m1866constructorimpl(bool);
        continuation.resumeWith(bool);
        dialogInterface.dismiss();
    }

    public static final void onClick$10(ACListenerS533S0100000_4 aCListenerS533S0100000_4, DialogInterface dialogInterface, int i) {
        Continuation continuation = (Continuation) aCListenerS533S0100000_4.l0;
        Boolean bool = Boolean.FALSE;
        Intrinsics.checkNotNullParameter(continuation, "<this>");
        Result.m1866constructorimpl(bool);
        continuation.resumeWith(bool);
    }

    public static final void onClick$11(ACListenerS533S0100000_4 aCListenerS533S0100000_4, DialogInterface dialogInterface, int i) {
        Continuation continuation = (Continuation) aCListenerS533S0100000_4.l0;
        Boolean bool = Boolean.TRUE;
        Intrinsics.checkNotNullParameter(continuation, "<this>");
        Result.m1866constructorimpl(bool);
        continuation.resumeWith(bool);
    }

    public static final void onClick$5(ACListenerS533S0100000_4 aCListenerS533S0100000_4, DialogInterface dialogInterface, int i) {
        Integer value = ((FileDownloadAndScanActivity) aCListenerS533S0100000_4.l0).h4().f.getValue();
        if (value != null && value.intValue() == 3) {
            ((FileDownloadAndScanActivity) aCListenerS533S0100000_4.l0).h4().cl1();
        }
        dialogInterface.dismiss();
    }
}
