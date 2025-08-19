package Y;

import android.view.MotionEvent;
import android.view.View;
import kotlin.jvm.internal.Ref;

/* loaded from: classes34.dex */
public class ATListenerS81S0400000_3 implements View.OnTouchListener {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;
    public Object l3;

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

    public static final boolean onTouch$0(ATListenerS81S0400000_3 aTListenerS81S0400000_3, View view, MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            ((Ref.FloatRef) aTListenerS81S0400000_3.l0).element = motionEvent.getX();
            ((Ref.FloatRef) aTListenerS81S0400000_3.l1).element = motionEvent.getY();
            ((Ref.FloatRef) aTListenerS81S0400000_3.l2).element = motionEvent.getRawX();
            ((Ref.FloatRef) aTListenerS81S0400000_3.l3).element = motionEvent.getRawY();
            return false;
        }
        return false;
    }

    public static final boolean onTouch$1(ATListenerS81S0400000_3 aTListenerS81S0400000_3, View view, MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            ((Ref.FloatRef) aTListenerS81S0400000_3.l0).element = motionEvent.getX();
            ((Ref.FloatRef) aTListenerS81S0400000_3.l1).element = motionEvent.getY();
            ((Ref.FloatRef) aTListenerS81S0400000_3.l2).element = motionEvent.getRawX();
            ((Ref.FloatRef) aTListenerS81S0400000_3.l3).element = motionEvent.getRawY();
            return false;
        }
        return false;
    }

    public ATListenerS81S0400000_3(Ref.FloatRef floatRef, Ref.FloatRef floatRef2, Ref.FloatRef floatRef3, Ref.FloatRef floatRef4, int i) {
        this.$t = i;
        this.l0 = floatRef;
        this.l1 = floatRef2;
        this.l2 = floatRef3;
        this.l3 = floatRef4;
    }
}
