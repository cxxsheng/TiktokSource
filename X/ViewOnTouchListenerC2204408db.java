package X;

import android.view.MotionEvent;
import android.view.View;

/* renamed from: X.08db, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class ViewOnTouchListenerC2204408db implements View.OnTouchListener {
    public final float a;
    public final float b;

    public ViewOnTouchListenerC2204408db(float f, float f2) {
        this.a = f;
        this.b = f2;
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        if (action != 0) {
            if ((action != 1 && action != 3) || view.getAlpha() != this.a) {
                return false;
            }
            view.setAlpha(this.b);
            return false;
        }
        view.setAlpha(this.a);
        return false;
    }
}
