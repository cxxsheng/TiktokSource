package X;

import android.view.Choreographer;
import com.bytedance.android.shopping.orderlist.list.container.OrderListFragment;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0E1W, reason: invalid class name */
/* loaded from: classes53.dex */
public final class C0E1W {
    public static final void LIZ(final C0E1Y runner, final WeakReference<OrderListFragment> fragment) {
        Intrinsics.checkNotNullParameter(runner, "runner");
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Choreographer.getInstance().postFrameCallback(new Choreographer.FrameCallback() { // from class: X.0E1X
            @Override // android.view.Choreographer.FrameCallback
            public final void doFrame(long j) {
                OrderListFragment orderListFragment = fragment.get();
                if (orderListFragment != null && orderListFragment.isRemoving()) {
                    return;
                }
                C0E1Y c0e1y = runner;
                int i = c0e1y.LIZJ + 1;
                c0e1y.LIZJ = i;
                if (i >= c0e1y.LIZ) {
                    c0e1y.LIZIZ.run();
                } else {
                    C0E1W.LIZ(c0e1y, fragment);
                }
            }
        });
    }
}
