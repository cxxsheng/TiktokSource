package X;

import android.view.MotionEvent;
import android.view.View;

/* renamed from: X.03gh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class ViewOnTouchListenerC949603gh implements View.OnTouchListener {
    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        if (action != 0 && action != 1 && action != 2) {
            return false;
        }
        throw null;
    }
}
