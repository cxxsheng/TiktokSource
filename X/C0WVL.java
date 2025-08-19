package X;

import android.view.View;
import android.widget.AbsListView;

/* renamed from: X.0WVL, reason: invalid class name */
/* loaded from: classes14.dex */
public final class C0WVL implements AbsListView.OnScrollListener {
    public final /* synthetic */ View a;
    public final /* synthetic */ View b;

    @Override // android.widget.AbsListView.OnScrollListener
    public final void onScrollStateChanged(AbsListView absListView, int i) {
    }

    public C0WVL(View view, View view2) {
        this.a = view;
        this.b = view2;
    }

    @Override // android.widget.AbsListView.OnScrollListener
    public final void onScroll(AbsListView absListView, int i, int i2, int i3) {
        C0WVI.LIZIZ(absListView, this.a, this.b);
    }
}
