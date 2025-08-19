package X;

import android.content.Context;
import android.view.GestureDetector;
import android.view.MotionEvent;
import com.bytedance.ies.ugc.aweme.classroom.course.video.gesture.listener.VideoGestureListener;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Wuy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public abstract class AbstractC842730Wuy extends GestureDetector {
    public final AbstractC842720Wux LIZ;

    @Override // android.view.GestureDetector
    public boolean onTouchEvent(MotionEvent ev) {
        Intrinsics.checkNotNullParameter(ev, "ev");
        boolean zOnTouchEvent = super.onTouchEvent(ev);
        if (ev.getAction() == 1 || ev.getAction() == 3) {
            this.LIZ.LIZ();
        }
        return zOnTouchEvent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractC842730Wuy(Context context, VideoGestureListener listener) {
        super(context, listener);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.LIZ = listener;
    }
}
