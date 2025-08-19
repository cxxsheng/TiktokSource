package X;

import android.view.MotionEvent;
import android.view.View;

/* renamed from: X.05CB, reason: invalid class name */
/* loaded from: classes23.dex */
public final class C05CB implements View.OnTouchListener {
    public final float a;
    public final long b;

    public C05CB(float f, long j) {
        this.a = f;
        this.b = j;
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        if (action != 0) {
            if (action != 1 && action != 3) {
                return false;
            }
            view.animate().alpha(1.0f).setDuration(this.b).start();
            return false;
        }
        view.animate().alpha(this.a).setDuration(this.b).start();
        return false;
    }
}
