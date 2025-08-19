package X;

import android.graphics.drawable.ColorDrawable;
import android.view.View;
import android.widget.PopupWindow;

/* renamed from: X.0vGy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1740050vGy extends PopupWindow {
    public View LIZ;
    public int LIZIZ;
    public int LIZJ;

    public final void LIZ(View view) {
        this.LIZ = view;
        setContentView(view);
        setWidth(-2);
        setHeight(-2);
        setOutsideTouchable(true);
        setFocusable(true);
        view.measure(0, 0);
        view.getMeasuredWidth();
        this.LIZJ = view.getMeasuredHeight();
        setBackgroundDrawable(new ColorDrawable());
    }
}
