package X;

import android.util.SparseArray;
import android.view.ViewGroup;
import androidx.viewpager.widget.PagerAdapter;

/* renamed from: X.0Azz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public abstract class AbstractC285280Azz<T> extends PagerAdapter {
    public T a;

    public abstract T addLazyItem(ViewGroup viewGroup, int i);

    public AbstractC285280Azz() {
        new SparseArray();
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public final void setPrimaryItem(ViewGroup viewGroup, int i, Object obj) {
        this.a = addLazyItem(viewGroup, i);
    }
}
