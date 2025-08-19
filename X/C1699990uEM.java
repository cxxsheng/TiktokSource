package X;

import android.view.View;
import androidx.core.view.ViewCompat;
import androidx.recyclerview.widget.RecyclerView;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0uEM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1699990uEM {
    public static void LIZ(final RecyclerView recyclerView, InterfaceC1700010uEO listener) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        Intrinsics.checkNotNullParameter(listener, "listener");
        if (ViewCompat.isAttachedToWindow(recyclerView)) {
            recyclerView.addOnScrollListener(new C1363380lTR(recyclerView.getContext()));
        } else {
            recyclerView.addOnAttachStateChangeListener(new View.OnAttachStateChangeListener() { // from class: X.0Llt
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
        C1701980uHZ c1701980uHZ = new C1701980uHZ(recyclerView, listener);
        c1701980uHZ.LJI = 6;
        c1701980uHZ.LJII = 6;
        Object adapter = recyclerView.getAdapter();
        if (adapter instanceof InterfaceC1698850uCW) {
            ((InterfaceC1698850uCW) adapter).LLJILJIL(c1701980uHZ);
        } else {
            if (adapter instanceof AbstractC1700000uEN) {
                AbstractC1700000uEN abstractC1700000uEN = (AbstractC1700000uEN) adapter;
                abstractC1700000uEN.getClass();
                abstractC1700000uEN.a = c1701980uHZ;
                return;
            }
            throw new RuntimeException("RecyclerView'adapter must implement VerticalPreloadAdapter ");
        }
    }
}
