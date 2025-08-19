package X;

import android.content.Context;
import android.view.GestureDetector;
import android.view.MotionEvent;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0hXb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1212200hXb extends GestureDetector {
    public final AbstractGestureDetectorOnGestureListenerC1212220hXd LIZ;

    @Override // android.view.GestureDetector
    public final boolean onTouchEvent(MotionEvent ev) {
        Intrinsics.checkNotNullParameter(ev, "ev");
        boolean zOnTouchEvent = super.onTouchEvent(ev);
        if (ev.getActionMasked() == 1 || ev.getActionMasked() == 3) {
            this.LIZ.LIZ();
        }
        return zOnTouchEvent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1212200hXb(Context context, AbstractGestureDetectorOnGestureListenerC1212220hXd listener) {
        super(context, listener);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.LIZ = listener;
    }
}
