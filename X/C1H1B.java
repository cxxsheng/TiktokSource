package X;

import android.content.Context;
import android.view.MotionEvent;
import android.view.ScaleGestureDetector;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1H1B, reason: invalid class name */
/* loaded from: classes48.dex */
public final class C1H1B extends ScaleGestureDetector {
    @Override // android.view.ScaleGestureDetector
    public final boolean onTouchEvent(MotionEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        return super.onTouchEvent(event);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1H1B(Context context, C1H18 scaleGestureListener) {
        super(context, scaleGestureListener);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(scaleGestureListener, "scaleGestureListener");
        new ScaleGestureDetector(context, scaleGestureListener);
    }
}
