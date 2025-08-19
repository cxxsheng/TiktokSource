package X;

import android.view.View;
import androidx.core.view.ViewCompat;
import androidx.customview.widget.ViewDragHelper;
import com.bytedance.android.livesdk.pannel.BottomSheetBehavior;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.1ECD, reason: invalid class name */
/* loaded from: classes46.dex */
public final class C1ECD implements Runnable {
    public CallbackRunnable _d_p;
    public final View a;
    public final int b;
    public final /* synthetic */ BottomSheetBehavior c;

    @Override // java.lang.Runnable
    public final void run() {
        ViewDragHelper viewDragHelper = this.c.q;
        if (viewDragHelper != null && viewDragHelper.continueSettling(true)) {
            ViewCompat.postOnAnimation(this.a, this);
        } else {
            this.c.setStateInternal(this.b);
        }
    }

    public C1ECD(BottomSheetBehavior bottomSheetBehavior, View view, int i) {
        this.c = bottomSheetBehavior;
        this.a = view;
        this.b = i;
    }
}
