package X;

import android.view.View;
import androidx.core.view.ViewCompat;
import androidx.customview.widget.ViewDragHelper;
import com.ss.android.ugc.aweme.shortvideo.sticker.infoSticker.interact.consume.dialog.ViewPagerBottomSheetBehavior;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.0hxf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public class RunnableC1228360hxf implements Runnable {
    public CallbackRunnable _d_p;
    public final View a;
    public final int b;
    public final /* synthetic */ ViewPagerBottomSheetBehavior c;

    @Override // java.lang.Runnable
    public final void run() {
        ViewDragHelper viewDragHelper = this.c.j;
        if (viewDragHelper != null && viewDragHelper.continueSettling(true)) {
            ViewCompat.postOnAnimation(this.a, this);
        } else {
            this.c.setStateInternal(this.b);
        }
    }

    public RunnableC1228360hxf(ViewPagerBottomSheetBehavior viewPagerBottomSheetBehavior, View view, int i) {
        this.c = viewPagerBottomSheetBehavior;
        this.a = view;
        this.b = i;
    }
}
