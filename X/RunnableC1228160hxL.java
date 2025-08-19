package X;

import android.view.View;
import androidx.customview.widget.ViewDragHelper;
import com.bytedance.locallife.aweme.groupon.basic.ui.BottomSheetBehavior;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.0hxL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class RunnableC1228160hxL implements Runnable {
    public CallbackRunnable _d_p;
    public final View a;
    public final int b;
    public final /* synthetic */ BottomSheetBehavior<V> c;

    @Override // java.lang.Runnable
    public final void run() {
        ViewDragHelper viewDragHelper = this.c.o;
        if (viewDragHelper == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dragHelper");
            viewDragHelper = null;
        }
        if (viewDragHelper.continueSettling(true)) {
            TimonTransmit.android_view_View_postOnAnimation(this.a, this);
        } else {
            this.c.setStateInternal(this.b);
        }
    }

    public RunnableC1228160hxL(BottomSheetBehavior bottomSheetBehavior, View view, int i) {
        Intrinsics.checkNotNullParameter(view, "view");
        this.c = bottomSheetBehavior;
        this.a = view;
        this.b = i;
    }
}
