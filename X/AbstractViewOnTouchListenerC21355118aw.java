package X;

import android.view.MotionEvent;
import android.view.View;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.18aw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public abstract class AbstractViewOnTouchListenerC21355118aw implements View.OnTouchListener {
    public long a;

    public abstract boolean LIZ(MotionEvent motionEvent, View view);

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View v, MotionEvent event) {
        Intrinsics.checkNotNullParameter(v, "v");
        Intrinsics.checkNotNullParameter(event, "event");
        if (event.getAction() == 0) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (jCurrentTimeMillis - this.a < 1000) {
                return false;
            }
            this.a = jCurrentTimeMillis;
        }
        return LIZ(event, v);
    }
}
