package X;

import android.content.Context;
import android.view.MotionEvent;
import android.view.ScaleGestureDetector;
import com.bytedance.android.live.broadcast.preview.PreviewFocusScaleGestureListener;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ni5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1449340ni5 extends ScaleGestureDetector {
    @Override // android.view.ScaleGestureDetector
    public final boolean onTouchEvent(MotionEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        return super.onTouchEvent(event);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1449340ni5(Context context, PreviewFocusScaleGestureListener scaleGestureListener) {
        super(context, scaleGestureListener);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(scaleGestureListener, "scaleGestureListener");
    }
}
