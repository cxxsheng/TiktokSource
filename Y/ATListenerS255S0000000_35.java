package Y;

import android.view.MotionEvent;
import android.view.View;

/* loaded from: classes30.dex */
public class ATListenerS255S0000000_35 implements View.OnTouchListener {
    public final int $t;

    public static final boolean onTouch$2(ATListenerS255S0000000_35 aTListenerS255S0000000_35, View view, MotionEvent motionEvent) {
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

    public ATListenerS255S0000000_35(int i) {
        this.$t = i;
    }

    public static final boolean onTouch$0(ATListenerS255S0000000_35 aTListenerS255S0000000_35, View view, MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        if (action != 0) {
            if (action != 1 && action != 3) {
                return false;
            }
            view.setAlpha(1.0f);
            return false;
        }
        view.setAlpha(0.5f);
        return false;
    }

    public static final boolean onTouch$1(ATListenerS255S0000000_35 aTListenerS255S0000000_35, View view, MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        if (action != 0) {
            if (action != 1 && action != 3) {
                return false;
            }
            view.setAlpha(1.0f);
            return false;
        }
        view.setAlpha(0.5f);
        return false;
    }
}
