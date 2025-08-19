package X;

import android.view.MotionEvent;
import android.view.View;
import com.ss.android.ugc.aweme.comment.model.Comment;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.0d4e, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class ViewOnTouchListenerC1040490d4e implements View.OnTouchListener {
    public RunnableC1040480d4d a;
    public final /* synthetic */ ViewOnClickListenerC1042180d7N b;

    public ViewOnTouchListenerC1040490d4e(ViewOnClickListenerC1042180d7N viewOnClickListenerC1042180d7N) {
        this.b = viewOnClickListenerC1042180d7N;
    }

    /* JADX WARN: Type inference failed for: r0v5, types: [X.0d4d] */
    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(final View v, MotionEvent event) {
        RunnableC1040480d4d runnableC1040480d4d;
        Intrinsics.checkNotNullParameter(v, "v");
        Intrinsics.checkNotNullParameter(event, "event");
        int action = event.getAction();
        if (action != 0) {
            if ((action != 1 && action != 3) || (runnableC1040480d4d = this.a) == null) {
                return false;
            }
            TimonTransmit.android_view_View_removeCallbacks(v, runnableC1040480d4d);
            return false;
        }
        if (this.a == null) {
            this.a = new Runnable(this, v) { // from class: X.0d4d
                public CallbackRunnable _d_p;
                public final View a;
                public final /* synthetic */ ViewOnTouchListenerC1040490d4e b;

                @Override // java.lang.Runnable
                public final void run() {
                    ViewOnClickListenerC1042180d7N viewOnClickListenerC1042180d7N;
                    Comment comment;
                    if (this.a.isAttachedToWindow() && (comment = (viewOnClickListenerC1042180d7N = this.b.b).d) != null) {
                        C644350P9a c644350P9a = viewOnClickListenerC1042180d7N.a;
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
