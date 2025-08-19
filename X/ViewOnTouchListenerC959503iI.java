package X;

import android.view.MotionEvent;
import android.view.View;

/* renamed from: X.03iI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final /* synthetic */ class ViewOnTouchListenerC959503iI implements View.OnTouchListener {
    public final /* synthetic */ View a;
    public final /* synthetic */ float b;

    public /* synthetic */ ViewOnTouchListenerC959503iI(View view, float f) {
        this.a = view;
        this.b = f;
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        View view2 = this.a;
        float f = this.b;
        if (motionEvent.getAction() == 0) {
            C959403iH.LIZ(1.0f, f, view2);
            return false;
        }
        if (motionEvent.getAction() != 1 && motionEvent.getAction() != 3) {
            return false;
        }
        C959403iH.LIZ(f, 1.0f, view2);
        return false;
    }
}
