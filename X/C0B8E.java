package X;

import android.util.SparseArray;
import android.view.ViewGroup;
import androidx.viewpager.widget.PagerAdapter;

/* renamed from: X.0B8E, reason: invalid class name */
/* loaded from: classes52.dex */
public abstract class C0B8E<T> extends PagerAdapter {
    public final SparseArray<T> a = new SparseArray<>();
    public T b;

    public abstract T addLazyItem(ViewGroup viewGroup, int i);

    @Override // androidx.viewpager.widget.PagerAdapter
    public void setPrimaryItem(ViewGroup viewGroup, int i, Object obj) {
        this.b = addLazyItem(viewGroup, i);
    }
}
