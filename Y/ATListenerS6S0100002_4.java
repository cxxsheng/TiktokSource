package Y;

import android.view.MotionEvent;
import android.view.View;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes45.dex */
public class ATListenerS6S0100002_4 implements View.OnTouchListener {
    public final int $t;
    public float f1;
    public float f2;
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

    public ATListenerS6S0100002_4(View view, int i) {
        this.$t = i;
        this.l0 = view;
        this.f1 = 0.75f;
        this.f2 = 1.0f;
    }

    public ATListenerS6S0100002_4(View view, float f, int i) {
        this.$t = i;
        this.l0 = view;
        this.f2 = f;
        this.f1 = view.getAlpha();
    }

    public static final boolean onTouch$0(ATListenerS6S0100002_4 aTListenerS6S0100002_4, View v, MotionEvent event) {
        Intrinsics.checkNotNullParameter(v, "v");
        Intrinsics.checkNotNullParameter(event, "event");
        int action = event.getAction();
        if (action != 0) {
            if (action != 1 && action != 3) {
                return false;
            }
            ((View) aTListenerS6S0100002_4.l0).setAlpha(aTListenerS6S0100002_4.f1);
            return false;
        }
        aTListenerS6S0100002_4.f1 = ((View) aTListenerS6S0100002_4.l0).getAlpha();
        ((View) aTListenerS6S0100002_4.l0).setAlpha(aTListenerS6S0100002_4.f2);
        return false;
    }

    public static final boolean onTouch$1(ATListenerS6S0100002_4 aTListenerS6S0100002_4, View view, MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        if (action != 0) {
            if (action != 1 && action != 3) {
                return false;
            }
            ((View) aTListenerS6S0100002_4.l0).setAlpha(aTListenerS6S0100002_4.f2);
            return false;
        }
        ((View) aTListenerS6S0100002_4.l0).setAlpha(aTListenerS6S0100002_4.f1);
        return false;
    }
}
