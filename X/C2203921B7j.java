package X;

import android.view.View;
import androidx.core.view.ViewCompat;
import androidx.recyclerview.widget.RecyclerView;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1B7j, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2203921B7j {
    public static final void LIZ(final RecyclerView recyclerView, C1B8C loader) {
        Intrinsics.checkNotNullParameter(loader, "loader");
        if (ViewCompat.isAttachedToWindow(recyclerView)) {
            recyclerView.addOnScrollListener(new C1363380lTR(recyclerView.getContext()));
        } else {
            recyclerView.addOnAttachStateChangeListener(new View.OnAttachStateChangeListener() { // from class: X.0Llu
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
        RecyclerView.Adapter adapter = recyclerView.getAdapter();
        if (adapter instanceof C14CV) {
            ((C14CV) adapter).a = new C1B8B(recyclerView, loader);
            return;
        }
        throw new RuntimeException("RecyclerView's adapter must extends PreloadAdapter ");
    }
}
