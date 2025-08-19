package X;

import androidx.recyclerview.widget.GridLayoutManager;

/* renamed from: X.0c60, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1002890c60 extends GridLayoutManager.LayoutParams {
    public int a;
    public int b;

    @Override // androidx.recyclerview.widget.GridLayoutManager.LayoutParams
    public final int getSpanIndex() {
        return this.a;
    }

    @Override // androidx.recyclerview.widget.GridLayoutManager.LayoutParams
    public final int getSpanSize() {
        return this.b;
    }

    public C1002890c60(int i, int i2) {
        super(i, i2);
        this.a = -1;
    }
}
