package Y;

import android.view.MotionEvent;
import android.view.View;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public class ATListenerS5S0100002_1 implements View.OnTouchListener {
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
            case 2:
                return onTouch$2(this, view, motionEvent);
            case 3:
                return onTouch$3(this, view, motionEvent);
            default:
                return false;
        }
    }

    public ATListenerS5S0100002_1(View view, float f, int i) {
        this.$t = i;
        if (i != 0) {
            this.l0 = view;
            this.f1 = 0.75f;
            this.f2 = f;
        } else {
            this.l0 = view;
            this.f2 = f;
            this.f1 = view.getAlpha();
        }
    }

    public static final boolean onTouch$0(ATListenerS5S0100002_1 aTListenerS5S0100002_1, View v, MotionEvent event) {
        Intrinsics.checkNotNullParameter(v, "v");
        Intrinsics.checkNotNullParameter(event, "event");
        int action = event.getAction();
        if (action != 0) {
            if (action != 1 && action != 3) {
                return false;
            }
            ((View) aTListenerS5S0100002_1.l0).setAlpha(aTListenerS5S0100002_1.f1);
            return false;
        }
        aTListenerS5S0100002_1.f1 = ((View) aTListenerS5S0100002_1.l0).getAlpha();
        ((View) aTListenerS5S0100002_1.l0).setAlpha(aTListenerS5S0100002_1.f2);
        return false;
    }

    public static final boolean onTouch$1(ATListenerS5S0100002_1 aTListenerS5S0100002_1, View view, MotionEvent motionEvent) {
        View view2 = (View) aTListenerS5S0100002_1.l0;
        float f = aTListenerS5S0100002_1.f1;
        float f2 = aTListenerS5S0100002_1.f2;
        int action = motionEvent.getAction();
        if (action != 0) {
            if (action != 1 && action != 3) {
                return false;
            }
            view2.animate().alpha(f2).setDuration(150L).start();
            return false;
        }
        view2.animate().alpha(f).setDuration(150L).start();
        return false;
    }

    public static final boolean onTouch$2(ATListenerS5S0100002_1 aTListenerS5S0100002_1, View view, MotionEvent event) {
        View view2 = (View) aTListenerS5S0100002_1.l0;
        float f = aTListenerS5S0100002_1.f1;
        float f2 = aTListenerS5S0100002_1.f2;
        Intrinsics.checkNotNullParameter(event, "event");
        int action = event.getAction();
        if (action != 0) {
            if (action != 1 && action != 3) {
                return false;
            }
            view2.animate().alpha(f2).setDuration(150L).start();
            return false;
        }
        view2.animate().alpha(f).setDuration(150L).start();
        return false;
    }

    public static final boolean onTouch$3(ATListenerS5S0100002_1 aTListenerS5S0100002_1, View view, MotionEvent motionEvent) {
        View view2 = (View) aTListenerS5S0100002_1.l0;
        float f = aTListenerS5S0100002_1.f1;
        float f2 = aTListenerS5S0100002_1.f2;
        int action = motionEvent.getAction();
        if (action != 0) {
            if (action != 1 && action != 3) {
                return false;
            }
            view2.animate().alpha(f2).setDuration(150L).start();
            return false;
        }
        view2.animate().alpha(f).setDuration(150L).start();
        return false;
    }
}
