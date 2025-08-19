package X;

import android.view.View;
import androidx.core.view.ViewCompat;
import androidx.customview.widget.ViewDragHelper;
import com.ss.android.ugc.aweme.feed.visual_speech.ui.behavior.VisualBottomSheetBehavior;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.0hwt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public class RunnableC1227880hwt implements Runnable {
    public CallbackRunnable _d_p;
    public final View a;
    public final int b;
    public final /* synthetic */ VisualBottomSheetBehavior c;

    @Override // java.lang.Runnable
    public final void run() {
        ViewDragHelper viewDragHelper = this.c.o;
        if (viewDragHelper != null && viewDragHelper.continueSettling(true)) {
            ViewCompat.postOnAnimation(this.a, this);
        } else {
            this.c.setStateInternal(this.b);
        }
    }

    public RunnableC1227880hwt(VisualBottomSheetBehavior visualBottomSheetBehavior, View view, int i) {
        this.c = visualBottomSheetBehavior;
        this.a = view;
        this.b = i;
    }
}
