package X;

import androidx.recyclerview.widget.GridLayoutManager;

/* renamed from: X.09Kk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2396309Kk extends GridLayoutManager.SpanSizeLookup {
    public final /* synthetic */ C2397409Kv LIZ;
    public final /* synthetic */ int LIZIZ;

    @Override // androidx.recyclerview.widget.GridLayoutManager.SpanSizeLookup
    public final int getSpanSize(int i) {
        C2397409Kv c2397409Kv = this.LIZ;
        return c2397409Kv.y.LJ(c2397409Kv.getItemViewType(i), this.LIZIZ);
    }

    public C2396309Kk(C2397409Kv c2397409Kv, int i) {
        this.LIZ = c2397409Kv;
        this.LIZIZ = i;
    }
}
