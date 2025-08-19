package Y;

import android.view.MotionEvent;
import android.view.View;

/* loaded from: classes40.dex */
public class ATListenerS256S0000000_44 implements View.OnTouchListener {
    public final int $t;

    public static final boolean onTouch$0(ATListenerS256S0000000_44 aTListenerS256S0000000_44, View view, MotionEvent motionEvent) {
        return false;
    }

    public static final boolean onTouch$1(ATListenerS256S0000000_44 aTListenerS256S0000000_44, View view, MotionEvent motionEvent) {
        return true;
    }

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

    public ATListenerS256S0000000_44(int i) {
        this.$t = i;
    }
}
