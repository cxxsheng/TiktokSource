package X;

import android.view.View;
import androidx.core.view.ViewCompat;
import androidx.customview.widget.ViewDragHelper;
import com.bytedance.android.livesdk.widget.LiveBottomSheetBehavior;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.1EBg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public class RunnableC2281371EBg implements Runnable {
    public CallbackRunnable _d_p;
    public final View a;
    public final int b;
    public final /* synthetic */ LiveBottomSheetBehavior c;

    @Override // java.lang.Runnable
    public final void run() {
        ViewDragHelper viewDragHelper = this.c.f6938m;
        if (viewDragHelper != null && viewDragHelper.continueSettling(true)) {
            ViewCompat.postOnAnimation(this.a, this);
        } else {
            this.c.setStateInternal(this.b);
        }
    }

    public RunnableC2281371EBg(LiveBottomSheetBehavior liveBottomSheetBehavior, View view, int i) {
        this.c = liveBottomSheetBehavior;
        this.a = view;
        this.b = i;
    }
}
