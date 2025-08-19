package X;

import android.util.SparseArray;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;

/* renamed from: X.0Atx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C281540Atx extends AbstractC281520Atv {
    public final List<String> d;
    public WeakReference<Object> e;
    public Fragment f;
    public int g;
    public final int h;
    public final SparseArray<C2352821Gwf> i;

    @Override // androidx.viewpager.widget.PagerAdapter
    public final int getItemPosition(Object obj) {
        return -2;
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public final int getCount() {
        List<String> list = this.d;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public final CharSequence getPageTitle(int i) {
        List<String> list = this.d;
        if (list != null && !list.isEmpty() && i >= 0 && i < this.d.size()) {
            return this.d.get(i);
        }
        return null;
    }

    public C281540Atx(FragmentManager fragmentManager, List<String> list) {
        super(fragmentManager);
        this.h = 1;
        this.i = new SparseArray<>();
        this.d = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.AbstractC281520Atv, androidx.viewpager.widget.PagerAdapter
    public final Object instantiateItem(ViewGroup viewGroup, int i) {
        Object objInstantiateItem = super.instantiateItem(viewGroup, i);
        this.i.put(i, objInstantiateItem);
        return objInstantiateItem;
    }

    @Override // X.AbstractC281520Atv, androidx.viewpager.widget.PagerAdapter
    public final void destroyItem(ViewGroup viewGroup, int i, Object obj) {
        super.destroyItem(viewGroup, i, obj);
        this.i.remove(i);
    }

    @Override // X.AbstractC281520Atv, androidx.viewpager.widget.PagerAdapter
    public final void setPrimaryItem(ViewGroup viewGroup, int i, Object obj) {
        Object obj2 = null;
        if (obj != null) {
            WeakReference<Object> weakReference = this.e;
            if (weakReference == null || (obj2 = weakReference.get()) != obj) {
                if (obj2 instanceof C2352821Gwf) {
                    obj2.getClass();
                }
                this.e = new WeakReference<>(obj);
                if ((obj2 != null || this.g == i) && (obj instanceof C2352821Gwf)) {
                    C2352821Gwf c2352821Gwf = (C2352821Gwf) obj;
                    if (c2352821Gwf.d && ((ArrayList) c2352821Gwf.o).isEmpty()) {
                        c2352821Gwf.EV();
                    }
                    this.f = (Fragment) obj;
                }
            }
        } else {
            this.e = null;
        }
        super.setPrimaryItem(viewGroup, i, obj);
    }
}
