package X;

import android.view.View;
import androidx.customview.widget.ViewDragHelper;
import com.bytedance.android.ec.window.base.shop.WindowTabKitBottomSheetBehavior;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.0O91, reason: invalid class name */
/* loaded from: classes7.dex */
public final class C0O91 implements Runnable {
    public CallbackRunnable _d_p;
    public final View a;
    public final int b;
    public final /* synthetic */ WindowTabKitBottomSheetBehavior<V> c;

    @Override // java.lang.Runnable
    public final void run() {
        ViewDragHelper viewDragHelper = this.c.p;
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

    public C0O91(WindowTabKitBottomSheetBehavior windowTabKitBottomSheetBehavior, View view, int i) {
        Intrinsics.checkNotNullParameter(view, "view");
        this.c = windowTabKitBottomSheetBehavior;
        this.a = view;
        this.b = i;
    }
}
