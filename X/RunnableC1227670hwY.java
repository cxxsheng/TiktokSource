package X;

import android.view.View;
import androidx.core.view.ViewCompat;
import androidx.customview.widget.ViewDragHelper;
import com.ss.android.ugc.aweme.im.share.sharelist.MultiNestedBottomSheetBehavior;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.0hwY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public class RunnableC1227670hwY implements Runnable {
    public CallbackRunnable _d_p;
    public final View a;
    public final int b;
    public final /* synthetic */ MultiNestedBottomSheetBehavior c;

    @Override // java.lang.Runnable
    public final void run() {
        ViewDragHelper viewDragHelper = this.c.f10900m;
        if (viewDragHelper != null && viewDragHelper.continueSettling(true)) {
            ViewCompat.postOnAnimation(this.a, this);
        } else {
            this.c.setStateInternal(this.b);
        }
    }

    public RunnableC1227670hwY(MultiNestedBottomSheetBehavior multiNestedBottomSheetBehavior, View view, int i) {
        this.c = multiNestedBottomSheetBehavior;
        this.a = view;
        this.b = i;
    }
}
