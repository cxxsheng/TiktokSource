package X;

import android.view.MotionEvent;
import android.view.View;

/* renamed from: X.0lNz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class ViewOnTouchListenerC1360000lNz implements View.OnTouchListener {
    public final /* synthetic */ View a;
    public final /* synthetic */ float b;
    public final /* synthetic */ float c;
    public final /* synthetic */ float d;

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        if (action != 0) {
            if (action != 1) {
                if (action == 3) {
                    this.a.setAlpha(this.d);
                    return false;
                }
                return false;
            }
            this.a.setAlpha(this.c);
            return false;
        }
        this.a.setAlpha(this.b);
        return false;
    }

    public ViewOnTouchListenerC1360000lNz(View view, float f, float f2, float f3) {
        this.a = view;
        this.b = f;
        this.c = f2;
        this.d = f3;
    }
}
