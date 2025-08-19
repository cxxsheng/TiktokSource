package Y;

import X.C0FP5;
import android.content.DialogInterface;
import com.ss.android.ugc.aweme.base.utils.KeyboardUtils;
import com.ss.android.ugc.aweme.utils.RelationLog;
import kotlin.Result;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes54.dex */
public class ACListenerS537S0100000_8 implements DialogInterface.OnClickListener {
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
        }
    }

    public ACListenerS537S0100000_8(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }

    public static final void onClick$0(ACListenerS537S0100000_8 aCListenerS537S0100000_8, DialogInterface dialogInterface, int i) {
        if (dialogInterface != null) {
            dialogInterface.dismiss();
        }
        ((Function0) aCListenerS537S0100000_8.l0).invoke();
    }

    public static final void onClick$1(ACListenerS537S0100000_8 aCListenerS537S0100000_8, DialogInterface dialogInterface, int i) {
        if (dialogInterface != null) {
            dialogInterface.dismiss();
        }
        ((Function0) aCListenerS537S0100000_8.l0).invoke();
    }

    public static final void onClick$3(ACListenerS537S0100000_8 aCListenerS537S0100000_8, DialogInterface dialogInterface, int i) {
        Continuation continuation = (Continuation) aCListenerS537S0100000_8.l0;
        Unit unit = Unit.INSTANCE;
        Result.m1866constructorimpl(unit);
        continuation.resumeWith(unit);
    }

    public static final void onClick$4(ACListenerS537S0100000_8 aCListenerS537S0100000_8, DialogInterface dialogInterface, int i) {
        Continuation continuation = (Continuation) aCListenerS537S0100000_8.l0;
        Boolean bool = Boolean.TRUE;
        Result.m1866constructorimpl(bool);
        continuation.resumeWith(bool);
    }

    public static final void onClick$5(ACListenerS537S0100000_8 aCListenerS537S0100000_8, DialogInterface dialogInterface, int i) {
        Continuation continuation = (Continuation) aCListenerS537S0100000_8.l0;
        Boolean bool = Boolean.FALSE;
        Result.m1866constructorimpl(bool);
        continuation.resumeWith(bool);
    }

    public static final void onClick$2(ACListenerS537S0100000_8 aCListenerS537S0100000_8, DialogInterface dialogInterface, int i) {
        RelationLog.i("Social_Friends_MateApplyReplyDialog", "negativeButton onClick");
        KeyboardUtils.dismissKeyboard(((C0FP5) aCListenerS537S0100000_8.l0).LIZJ);
        dialogInterface.dismiss();
    }

    public static final void onClick$6(ACListenerS537S0100000_8 aCListenerS537S0100000_8, DialogInterface dialogInterface, int i) {
        Continuation continuation = (Continuation) aCListenerS537S0100000_8.l0;
        Boolean bool = Boolean.TRUE;
        Intrinsics.checkNotNullParameter(continuation, "<this>");
        Result.m1866constructorimpl(bool);
        continuation.resumeWith(bool);
    }
}
