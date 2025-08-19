package X;

import android.content.Context;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.ViewConfiguration;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.05xQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1562905xQ extends GestureDetector.SimpleOnGestureListener {
    public final Context a;
    public final Function0<Unit> b;
    public final int c;

    public C1562905xQ(Context context, Function0<Unit> action) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(action, "action");
        this.a = context;
        this.b = action;
        this.c = ViewConfiguration.get(context).getScaledTouchSlop();
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public final boolean onScroll(MotionEvent motionEvent, MotionEvent e2, float f, float f2) {
        Intrinsics.checkNotNullParameter(e2, "e2");
        if (motionEvent == null) {
            return true;
        }
        ViewConfiguration.get(this.a);
        if (e2.getY() - motionEvent.getY() > this.c && Math.abs(motionEvent.getX() - e2.getX()) / Math.abs(motionEvent.getY() - e2.getY()) < 0.5d) {
            this.b.invoke();
            return true;
        }
        return false;
    }
}
