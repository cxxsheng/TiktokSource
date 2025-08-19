package X;

import android.graphics.Canvas;
import androidx.recyclerview.widget.RecyclerView;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0l7g, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1349890l7g extends RecyclerView.ItemDecoration {
    public InterfaceC1349900l7h a;

    @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
    public final void onDraw(Canvas c, RecyclerView parent, RecyclerView.State state) {
        Intrinsics.checkNotNullParameter(c, "c");
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(state, "state");
        super.onDraw(c, parent, state);
        InterfaceC1349900l7h interfaceC1349900l7h = this.a;
        if (interfaceC1349900l7h != null) {
            interfaceC1349900l7h.LIZ(parent);
        }
    }
}
