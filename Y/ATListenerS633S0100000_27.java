package Y;

import android.view.MotionEvent;
import android.view.View;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* loaded from: classes21.dex */
public class ATListenerS633S0100000_27 implements View.OnTouchListener {
    public final int $t;
    public Object l0;

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        switch (this.$t) {
            case 0:
                return onTouch$0(this, view, motionEvent);
            case 1:
                return onTouch$1(this, view, motionEvent);
            default:
                return false;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ATListenerS633S0100000_27(Function0 function0, Function0<Unit> function02) {
        this.$t = function02;
        this.l0 = function0;
    }

    public static final boolean onTouch$0(ATListenerS633S0100000_27 aTListenerS633S0100000_27, View view, MotionEvent motionEvent) {
        ((Function0) aTListenerS633S0100000_27.l0).invoke();
        return true;
    }

    public static final boolean onTouch$1(ATListenerS633S0100000_27 aTListenerS633S0100000_27, View view, MotionEvent motionEvent) {
        ((Function0) aTListenerS633S0100000_27.l0).invoke();
        return true;
    }
}
