package X;

import android.view.MotionEvent;
import android.view.View;

/* renamed from: X.1D33, reason: invalid class name */
/* loaded from: classes44.dex */
public final class C1D33 implements View.OnTouchListener {
    public static final C1D33 a = new C1D33();

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        if (action != 0) {
            if (action != 1 && action != 3) {
                return false;
            }
            C1D32.LIZIZ = System.currentTimeMillis() - C1D32.LIZ;
            return false;
        }
        C1D32.LIZ = System.currentTimeMillis();
        return false;
    }
}
