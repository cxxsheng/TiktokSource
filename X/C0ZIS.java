package X;

import android.util.SparseIntArray;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.ss.android.ugc.aweme.utils.scrollcontroller.BaseScrollViewController;

/* renamed from: X.0ZIS, reason: invalid class name */
/* loaded from: classes15.dex */
public final class C0ZIS implements View.OnLayoutChangeListener {
    public final /* synthetic */ BaseScrollViewController<RecyclerView.LayoutManager, Object> a;
    public final /* synthetic */ int b;
    public final /* synthetic */ RecyclerView.ViewHolder c;

    public C0ZIS(BaseScrollViewController<RecyclerView.LayoutManager, Object> baseScrollViewController, int i, RecyclerView.ViewHolder viewHolder) {
        this.a = baseScrollViewController;
        this.b = i;
        this.c = viewHolder;
    }

    @Override // android.view.View.OnLayoutChangeListener
    public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        int decoratedMeasuredHeight;
        SparseIntArray sparseIntArrayAl1 = this.a.al1();
        int i9 = this.b;
        RecyclerView.LayoutManager layoutManagerEl1 = this.a.el1();
        if (layoutManagerEl1 != null) {
            decoratedMeasuredHeight = layoutManagerEl1.getDecoratedMeasuredHeight(this.c.itemView);
        } else {
            decoratedMeasuredHeight = 0;
        }
        sparseIntArrayAl1.put(i9, decoratedMeasuredHeight + this.a.cl1(this.c.itemView));
        if (!this.a.dl1().isEmpty()) {
            RecyclerView recyclerViewGl1 = this.a.gl1();
            if (recyclerViewGl1 != null) {
                this.a.Yk1(recyclerViewGl1);
            }
            this.a.Va();
        }
    }
}
