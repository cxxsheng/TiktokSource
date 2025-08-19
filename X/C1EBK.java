package X;

import android.view.View;
import androidx.core.view.ViewCompat;
import androidx.customview.widget.ViewDragHelper;
import com.bytedance.android.shopping.yata.biz.popup.behavior.BottomSheetBehavior;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1EBK, reason: invalid class name */
/* loaded from: classes46.dex */
public final class C1EBK implements Runnable {
    public CallbackRunnable _d_p;
    public final View a;
    public final int b;
    public final /* synthetic */ BottomSheetBehavior<V> c;

    @Override // java.lang.Runnable
    public final void run() {
        ViewDragHelper viewDragHelper = this.c.r;
        if (viewDragHelper != null && viewDragHelper.continueSettling(true)) {
            ViewCompat.postOnAnimation(this.a, this);
        } else {
            this.c.setStateInternal(this.b);
        }
    }

    public C1EBK(BottomSheetBehavior bottomSheetBehavior, View view, int i) {
        Intrinsics.checkNotNullParameter(view, "view");
        this.c = bottomSheetBehavior;
        this.a = view;
        this.b = i;
    }
}
