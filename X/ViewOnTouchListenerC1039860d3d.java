package X;

import android.view.MotionEvent;
import android.view.View;
import androidx.core.view.ViewCompat;
import com.ss.android.ugc.aweme.comment.adapter.vh.components.VHSharedDataComponent;
import com.ss.android.ugc.aweme.comment.model.Comment;
import com.ss.android.ugc.aweme.comment.model.CommentItemViewState;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.0d3d, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class ViewOnTouchListenerC1039860d3d implements View.OnTouchListener {
    public RunnableC1039870d3e a;
    public final /* synthetic */ C1039820d3Z b;

    public ViewOnTouchListenerC1039860d3d(C1039820d3Z c1039820d3Z) {
        this.b = c1039820d3Z;
    }

    /* JADX WARN: Type inference failed for: r0v5, types: [X.0d3e] */
    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(final View v, MotionEvent event) {
        RunnableC1039870d3e runnableC1039870d3e;
        Intrinsics.checkNotNullParameter(v, "v");
        Intrinsics.checkNotNullParameter(event, "event");
        int action = event.getAction();
        if (action != 0) {
            if ((action != 1 && action != 3) || (runnableC1039870d3e = this.a) == null) {
                return false;
            }
            TimonTransmit.android_view_View_removeCallbacks(v, runnableC1039870d3e);
            return false;
        }
        if (this.a == null) {
            this.a = new Runnable(this, v) { // from class: X.0d3e
                public CallbackRunnable _d_p;
                public final View a;
                public final /* synthetic */ ViewOnTouchListenerC1039860d3d b;

                @Override // java.lang.Runnable
                public final void run() {
                    C1037960d0Z c1037960d0Z;
                    CommentItemViewState commentItemViewState;
                    Comment comment;
                    C644350P9a c644350P9a;
                    if (ViewCompat.isAttachedToWindow(this.a) && (c1037960d0Z = (C1037960d0Z) this.b.b.LIZLLL) != null && (commentItemViewState = c1037960d0Z.LIZ) != null && (comment = commentItemViewState.getComment()) != null) {
                        VHSharedDataComponent vHSharedDataComponentLIZIZ = C1038390d1G.LIZIZ(this.b.b);
                        if (vHSharedDataComponentLIZIZ != null) {
                            c644350P9a = vHSharedDataComponentLIZIZ.LJIIIIZZ;
                        } else {
                            c644350P9a = null;
                        }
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
