package X;

import android.view.MotionEvent;
import android.view.View;

/* renamed from: X.0zN0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class ViewOnTouchListenerC1897550zN0 implements View.OnTouchListener {
    public static final ViewOnTouchListenerC1897550zN0 a = new ViewOnTouchListenerC1897550zN0();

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
