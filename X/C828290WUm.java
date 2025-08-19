package X;

import android.view.MotionEvent;
import android.view.ViewConfiguration;
import android.widget.EditText;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0WUm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C828290WUm {
    public final EditText LIZ;
    public boolean LIZIZ;
    public float LIZJ;
    public float LIZLLL;

    public C828290WUm(EditText editText) {
        Intrinsics.checkNotNullParameter(editText, "editText");
        this.LIZ = editText;
        this.LIZJ = -1.0f;
        this.LIZLLL = -1.0f;
    }

    public final void onTouchEvent(MotionEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        int action = event.getAction();
        if (action != 0) {
            boolean z = false;
            if (action != 1) {
                if (action != 2) {
                    if (action != 3) {
                        return;
                    }
                } else {
                    if (this.LIZIZ) {
                        return;
                    }
                    float scaledTouchSlop = ViewConfiguration.get(this.LIZ.getContext()).getScaledTouchSlop();
                    if (Math.abs(event.getX() - this.LIZJ) > scaledTouchSlop || Math.abs(event.getY() - this.LIZLLL) > scaledTouchSlop) {
                        z = true;
                    }
                    this.LIZIZ = z;
                    if (!z) {
                        return;
                    }
                    this.LIZ.cancelLongPress();
                    return;
                }
            }
            this.LIZIZ = false;
            return;
        }
        this.LIZJ = event.getX();
        this.LIZLLL = event.getY();
    }
}
