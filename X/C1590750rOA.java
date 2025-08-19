package X;

import android.graphics.Canvas;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.ss.android.ugc.aweme.R;

/* renamed from: X.0rOA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1590750rOA extends RecyclerView.ItemDecoration {
    public C1590660rO1 a;

    @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
    public final void onDrawOver(Canvas canvas, RecyclerView recyclerView, RecyclerView.State state) {
        View childAt;
        InterfaceC1590650rO0 interfaceC1590650rO0;
        super.onDrawOver(canvas, recyclerView, state);
        if (this.a == null || (childAt = recyclerView.getChildAt(0)) == null) {
            return;
        }
        Object tag = childAt.getTag(R.id._1ci_res_0x7f0ab226);
        if (tag instanceof InterfaceC1590650rO0) {
            interfaceC1590650rO0 = (InterfaceC1590650rO0) tag;
        } else {
            interfaceC1590650rO0 = null;
        }
        this.a.LIZ(interfaceC1590650rO0);
    }
}
