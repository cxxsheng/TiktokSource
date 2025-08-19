package X;

import android.view.MotionEvent;
import android.view.View;

/* renamed from: X.0Wqo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class ViewOnTouchListenerC840150Wqo implements View.OnTouchListener {
    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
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
