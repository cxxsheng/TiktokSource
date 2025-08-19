package X;

import android.view.MotionEvent;
import android.view.View;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.03pn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class ViewOnTouchListenerC1006003pn implements View.OnTouchListener {
    public static final ViewOnTouchListenerC1006003pn a = new ViewOnTouchListenerC1006003pn();

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent event) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(event, "event");
        int action = event.getAction();
        if (action != 0) {
            if (action != 1 && action != 3) {
                return false;
            }
            view.animate().scaleX(1.0f).scaleY(1.0f).setDuration(40L).start();
            return false;
        }
        view.setScaleX(0.8f);
        view.setScaleY(0.8f);
        return false;
    }
}
