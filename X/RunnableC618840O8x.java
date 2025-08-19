package X;

import android.view.View;
import androidx.customview.widget.ViewDragHelper;
import com.bytedance.android.shopping.store.tabkit.container.TabKitBottomSheetBehavior;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.0O8x, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class RunnableC618840O8x implements Runnable {
    public CallbackRunnable _d_p;
    public final View a;
    public final int b;
    public final /* synthetic */ TabKitBottomSheetBehavior<V> c;

    @Override // java.lang.Runnable
    public final void run() {
        ViewDragHelper viewDragHelper = this.c.s;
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

    public RunnableC618840O8x(TabKitBottomSheetBehavior tabKitBottomSheetBehavior, View view, int i) {
        Intrinsics.checkNotNullParameter(view, "view");
        this.c = tabKitBottomSheetBehavior;
        this.a = view;
        this.b = i;
    }
}
