package X;

import android.view.View;
import androidx.core.view.ViewCompat;
import androidx.recyclerview.widget.RecyclerView;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0kDk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1315210kDk {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(final RecyclerView recyclerView, InterfaceC1313810kBU listener, int i, int i2) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        Intrinsics.checkNotNullParameter(listener, "listener");
        if (ViewCompat.isAttachedToWindow(recyclerView)) {
            recyclerView.addOnScrollListener(new C1363380lTR(recyclerView.getContext()));
        } else {
            recyclerView.addOnAttachStateChangeListener(new View.OnAttachStateChangeListener() { // from class: X.0Llv
                @Override // android.view.View.OnAttachStateChangeListener
                public final void onViewDetachedFromWindow(View view) {
                }

                @Override // android.view.View.OnAttachStateChangeListener
                public final void onViewAttachedToWindow(View view) {
                    recyclerView.removeOnAttachStateChangeListener(this);
                    recyclerView.addOnScrollListener(new C1363380lTR(view.getContext()));
                }
            });
        }
        C1315230kDm c1315230kDm = new C1315230kDm(recyclerView, listener);
        if (i <= 0) {
            i = -1;
        }
        c1315230kDm.LJI = i;
        if (i2 <= 0) {
            i2 = -1;
        }
        c1315230kDm.LJII = i2;
        Object adapter = recyclerView.getAdapter();
        if (adapter instanceof InterfaceC1315220kDl) {
            ((InterfaceC1315220kDl) adapter).LIZ();
        } else {
            if (adapter instanceof AbstractC1307730k1g) {
                AbstractC1307730k1g abstractC1307730k1g = (AbstractC1307730k1g) adapter;
                abstractC1307730k1g.getClass();
                abstractC1307730k1g.a = c1315230kDm;
                return;
            }
            throw new RuntimeException("RecyclerView'adapter must implement VerticalPreloadAdapter ");
        }
    }
}
