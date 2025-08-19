package X;

import android.view.MotionEvent;
import android.view.View;

/* renamed from: X.06vt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class ViewOnTouchListenerC1808206vt implements View.OnTouchListener {
    public final /* synthetic */ View a;
    public final /* synthetic */ float b = 0.5f;

    public ViewOnTouchListenerC1808206vt(View view) {
        this.a = view;
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        if (action != 0) {
            if (action != 1 && action != 3) {
                return false;
            }
            C1808106vs.LIZ(this.b, this.a, false);
            return false;
        }
        C1808106vs.LIZ(this.b, this.a, true);
        return false;
    }
}
