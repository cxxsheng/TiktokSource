package X;

import android.view.View;
import androidx.core.view.ViewCompat;
import androidx.customview.widget.ViewDragHelper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.tools.view.widget.ViewPagerBottomSheetBehavior;

/* renamed from: X.1EBs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public class RunnableC2281491EBs implements Runnable {
    public CallbackRunnable _d_p;
    public final View a;
    public final int b;
    public final /* synthetic */ ViewPagerBottomSheetBehavior c;

    @Override // java.lang.Runnable
    public final void run() {
        ViewDragHelper viewDragHelper = this.c.mViewDragHelper;
        if (viewDragHelper != null && viewDragHelper.continueSettling(true)) {
            ViewCompat.postOnAnimation(this.a, this);
        } else {
            this.c.setStateInternal(this.b);
        }
    }

    public RunnableC2281491EBs(ViewPagerBottomSheetBehavior viewPagerBottomSheetBehavior, View view, int i) {
        this.c = viewPagerBottomSheetBehavior;
        this.a = view;
        this.b = i;
    }
}
