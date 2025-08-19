package X;

import android.view.View;
import androidx.core.view.ViewCompat;
import androidx.customview.widget.ViewDragHelper;
import com.ss.android.ugc.aweme.bottomsheet.behavior.AdBottomSheetBehavior;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.1EBm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public class RunnableC2281431EBm implements Runnable {
    public CallbackRunnable _d_p;
    public final View a;
    public final int b;
    public final /* synthetic */ AdBottomSheetBehavior c;

    @Override // java.lang.Runnable
    public final void run() {
        ViewDragHelper viewDragHelper = this.c.j;
        if (viewDragHelper != null && viewDragHelper.continueSettling(true)) {
            ViewCompat.postOnAnimation(this.a, this);
        } else {
            this.c.setStateInternal(this.b);
        }
    }

    public RunnableC2281431EBm(AdBottomSheetBehavior adBottomSheetBehavior, View view, int i) {
        this.c = adBottomSheetBehavior;
        this.a = view;
        this.b = i;
    }
}
