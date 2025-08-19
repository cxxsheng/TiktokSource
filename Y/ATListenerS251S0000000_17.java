package Y;

import X.C1362860lSb;
import X.C1362970lSm;
import android.view.MotionEvent;
import android.view.View;

/* loaded from: classes10.dex */
public class ATListenerS251S0000000_17 implements View.OnTouchListener {
    public final int $t;

    public static final boolean onTouch$0(ATListenerS251S0000000_17 aTListenerS251S0000000_17, View view, MotionEvent motionEvent) {
        return true;
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        switch (this.$t) {
            case 0:
                return onTouch$0(this, view, motionEvent);
            case 1:
                return onTouch$1(this, view, motionEvent);
            case 2:
                return onTouch$2(this, view, motionEvent);
            default:
                return false;
        }
    }

    public ATListenerS251S0000000_17(int i) {
        this.$t = i;
    }

    public static final boolean onTouch$1(ATListenerS251S0000000_17 aTListenerS251S0000000_17, View view, MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        if (action != 0) {
            if (action != 1 && action != 3) {
                return false;
            }
            C1362860lSb.LIZLLL(view, false);
            return false;
        }
        C1362860lSb.LIZLLL(view, true);
        return false;
    }

    public static final boolean onTouch$2(ATListenerS251S0000000_17 aTListenerS251S0000000_17, View view, MotionEvent motionEvent) {
        if (view.getTag() != null && !((Boolean) view.getTag()).booleanValue()) {
            return false;
        }
        int action = motionEvent.getAction();
        if (action != 0) {
            if (action != 1 && action != 3) {
                return false;
            }
            C1362970lSm.LIZ(view, false);
            return false;
        }
        C1362970lSm.LIZ(view, true);
        return false;
    }
}
