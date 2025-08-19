package Y;

import X.C1362970lSm;
import android.view.MotionEvent;
import android.view.View;

/* loaded from: classes24.dex */
public class ATListenerS254S0000000_29 implements View.OnTouchListener {
    public final int $t;

    public static final boolean onTouch$0(ATListenerS254S0000000_29 aTListenerS254S0000000_29, View view, MotionEvent motionEvent) {
        return true;
    }

    public static final boolean onTouch$1(ATListenerS254S0000000_29 aTListenerS254S0000000_29, View view, MotionEvent motionEvent) {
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
            case 3:
                return onTouch$3(this, view, motionEvent);
            default:
                return false;
        }
    }

    public ATListenerS254S0000000_29(int i) {
        this.$t = i;
    }

    public static final boolean onTouch$2(ATListenerS254S0000000_29 aTListenerS254S0000000_29, View view, MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        if (action != 0) {
            if (action != 1 && action != 3) {
                return false;
            }
            C1362970lSm.LIZLLL(view, false);
            return false;
        }
        C1362970lSm.LIZLLL(view, true);
        return false;
    }

    public static final boolean onTouch$3(ATListenerS254S0000000_29 aTListenerS254S0000000_29, View view, MotionEvent motionEvent) {
        if (view.getTag() != null && !((Boolean) view.getTag()).booleanValue()) {
            return false;
        }
        int action = motionEvent.getAction();
        if (action != 0) {
            if (action != 1 && action != 3) {
                return false;
            }
            C1362970lSm.LIZLLL(view, false);
            return false;
        }
        C1362970lSm.LIZLLL(view, true);
        return false;
    }
}
