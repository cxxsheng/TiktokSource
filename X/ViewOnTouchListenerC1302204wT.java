package X;

import android.view.MotionEvent;
import android.view.View;

/* renamed from: X.04wT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes23.dex */
public final class ViewOnTouchListenerC1302204wT implements View.OnTouchListener {
    public final long a;

    public ViewOnTouchListenerC1302204wT(long j) {
        this.a = j;
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        if (action != 0) {
            if (action != 1 && action != 3) {
                return false;
            }
            view.animate().alpha(1.0f).setDuration(this.a).start();
            return false;
        }
        view.animate().alpha(0.5f).setDuration(this.a).start();
        return false;
    }
}
