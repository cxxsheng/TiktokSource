package Y;

import X.C916303bK;
import android.animation.ObjectAnimator;
import android.view.MotionEvent;
import android.view.View;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public class ATListenerS246S0000000_1 implements View.OnTouchListener {
    public final int $t;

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

    public ATListenerS246S0000000_1(int i) {
        this.$t = i;
    }

    public static final boolean onTouch$0(ATListenerS246S0000000_1 aTListenerS246S0000000_1, View view, MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        if (action != 0) {
            if (action != 1 && action != 3) {
                return false;
            }
            C916303bK.LIZ(view, false);
            return false;
        }
        C916303bK.LIZ(view, true);
        return false;
    }

    public static final boolean onTouch$1(ATListenerS246S0000000_1 aTListenerS246S0000000_1, View v, MotionEvent event) {
        ObjectAnimator objectAnimatorOfFloat;
        Intrinsics.checkNotNullParameter(v, "v");
        Intrinsics.checkNotNullParameter(event, "event");
        int action = event.getAction();
        if (action != 0) {
            if (action != 1 && action != 3) {
                return false;
            }
            objectAnimatorOfFloat = ObjectAnimator.ofFloat(v, "alpha", 0.5f, 1.0f);
        } else {
            objectAnimatorOfFloat = ObjectAnimator.ofFloat(v, "alpha", 1.0f, 0.5f);
        }
        if (objectAnimatorOfFloat == null) {
            return false;
        }
        objectAnimatorOfFloat.setDuration(100L);
        objectAnimatorOfFloat.start();
        return false;
    }

    public static final boolean onTouch$2(ATListenerS246S0000000_1 aTListenerS246S0000000_1, View view, MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        if (action != 0) {
            if (action != 1 && action != 3) {
                return false;
            }
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, "scaleX", view.getScaleX(), 1.0f);
            ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(view, "scaleY", view.getScaleY(), 1.0f);
            ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(view, "alpha", 0.75f, 1.0f);
            objectAnimatorOfFloat.setDuration(150L);
            objectAnimatorOfFloat2.setDuration(150L);
            objectAnimatorOfFloat.start();
            objectAnimatorOfFloat2.start();
            objectAnimatorOfFloat3.start();
            return false;
        }
        ObjectAnimator objectAnimatorOfFloat4 = ObjectAnimator.ofFloat(view, "scaleX", 1.0f, 0.92f);
        ObjectAnimator objectAnimatorOfFloat5 = ObjectAnimator.ofFloat(view, "scaleY", 1.0f, 0.92f);
        ObjectAnimator objectAnimatorOfFloat6 = ObjectAnimator.ofFloat(view, "alpha", 1.0f, 0.75f);
        objectAnimatorOfFloat4.setDuration(150L);
        objectAnimatorOfFloat5.setDuration(150L);
        objectAnimatorOfFloat4.start();
        objectAnimatorOfFloat5.start();
        objectAnimatorOfFloat6.start();
        return false;
    }
}
