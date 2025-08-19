package X;

import android.view.MotionEvent;
import android.view.View;
import com.ss.android.ugc.aweme.comment.model.Comment;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.0d4X, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class ViewOnTouchListenerC1040420d4X implements View.OnTouchListener {
    public RunnableC1040430d4Y a;
    public final /* synthetic */ ViewOnClickListenerC1040410d4W b;

    public ViewOnTouchListenerC1040420d4X(ViewOnClickListenerC1040410d4W viewOnClickListenerC1040410d4W) {
        this.b = viewOnClickListenerC1040410d4W;
    }

    /* JADX WARN: Type inference failed for: r0v5, types: [X.0d4Y] */
    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(final View v, MotionEvent event) {
        RunnableC1040430d4Y runnableC1040430d4Y;
        Intrinsics.checkNotNullParameter(v, "v");
        Intrinsics.checkNotNullParameter(event, "event");
        int action = event.getAction();
        if (action != 0) {
            if ((action != 1 && action != 3) || (runnableC1040430d4Y = this.a) == null) {
                return false;
            }
            TimonTransmit.android_view_View_removeCallbacks(v, runnableC1040430d4Y);
            return false;
        }
        if (this.a == null) {
            this.a = new Runnable(this, v) { // from class: X.0d4Y
                public CallbackRunnable _d_p;
                public final View a;
                public final /* synthetic */ ViewOnTouchListenerC1040420d4X b;

                @Override // java.lang.Runnable
                public final void run() {
                    ViewOnClickListenerC1040410d4W viewOnClickListenerC1040410d4W;
                    Comment comment;
                    if (this.a.isAttachedToWindow() && (comment = (viewOnClickListenerC1040410d4W = this.b.b).d) != null) {
                        C644350P9a c644350P9a = viewOnClickListenerC1040410d4W.c;
                        Intrinsics.checkNotNull(comment);
                        C1039670d3K.LJIILLIIL(c644350P9a, comment);
                    }
                }

                {
                    Intrinsics.checkNotNullParameter(v, "target");
                    this.b = this;
                    this.a = v;
                }
            };
        }
        TimonTransmit.android_view_View_postDelayed(v, this.a, 100L);
        return false;
    }
}
