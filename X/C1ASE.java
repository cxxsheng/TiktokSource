package X;

import android.database.DataSetObserver;
import android.os.Parcelable;
import android.view.View;
import android.view.ViewGroup;
import androidx.viewpager.widget.PagerAdapter;
import com.bytedance.creativex.mediaimport.view.internal.pager.ConcatenateAdapter;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1ASE, reason: invalid class name */
/* loaded from: classes42.dex */
public final class C1ASE extends C0B8E<Object> implements InterfaceC1370350leg<C0B8E<?>> {
    public List<? extends C0B8E<?>> c = CollectionsKt__CollectionsKt.emptyList();

    @Override // X.InterfaceC1370350leg
    public final PagerAdapter LIZIZ() {
        return this;
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public final int getCount() {
        Iterator<T> it = this.c.iterator();
        int count = 0;
        while (it.hasNext()) {
            count += ((PagerAdapter) it.next()).getCount();
        }
        return count;
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public final void notifyDataSetChanged() {
        Iterator<T> it = this.c.iterator();
        while (it.hasNext()) {
            ((PagerAdapter) it.next()).notifyDataSetChanged();
        }
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public final Parcelable saveState() {
        List<? extends C0B8E<?>> list = this.c;
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
        Iterator<T> it = list.iterator();
        boolean z = false;
        while (it.hasNext()) {
            Parcelable parcelableSaveState = ((PagerAdapter) it.next()).saveState();
            if (parcelableSaveState != null) {
                z = true;
            }
            arrayList.add(parcelableSaveState);
        }
        if (z) {
            return new ConcatenateAdapter.ConcatenateState(arrayList);
        }
        return super.saveState();
    }

    @Override // X.InterfaceC1370350leg
    public final void LJIILIIL(List<? extends C0B8E<?>> list) {
        Intrinsics.checkNotNullParameter(list, "list");
        this.c = list;
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public final void finishUpdate(View container) {
        Intrinsics.checkNotNullParameter(container, "container");
        super.finishUpdate(container);
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public final void startUpdate(View container) {
        Intrinsics.checkNotNullParameter(container, "container");
        super.startUpdate(container);
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public final void finishUpdate(ViewGroup container) {
        Intrinsics.checkNotNullParameter(container, "container");
        Iterator<T> it = this.c.iterator();
        while (it.hasNext()) {
            ((PagerAdapter) it.next()).finishUpdate(container);
        }
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public final void registerDataSetObserver(DataSetObserver observer) {
        Intrinsics.checkNotNullParameter(observer, "observer");
        Iterator<T> it = this.c.iterator();
        while (it.hasNext()) {
            ((PagerAdapter) it.next()).registerDataSetObserver(observer);
        }
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public final void startUpdate(ViewGroup container) {
        Intrinsics.checkNotNullParameter(container, "container");
        Iterator<T> it = this.c.iterator();
        while (it.hasNext()) {
            ((PagerAdapter) it.next()).startUpdate(container);
        }
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public final void unregisterDataSetObserver(DataSetObserver observer) {
        Intrinsics.checkNotNullParameter(observer, "observer");
        Iterator<T> it = this.c.iterator();
        while (it.hasNext()) {
            ((PagerAdapter) it.next()).unregisterDataSetObserver(observer);
        }
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public final int getItemPosition(Object item) {
        Object next;
        Intrinsics.checkNotNullParameter(item, "item");
        Iterator<T> it = this.c.iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                Object obj = (C0B8E) next;
                if ((obj instanceof ConcatenateAdapter) && ((ConcatenateAdapter) obj).LIZ(item)) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        PagerAdapter pagerAdapter = (PagerAdapter) next;
        if (pagerAdapter != null) {
            return pagerAdapter.getItemPosition(item);
        }
        return super.getItemPosition(item);
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public final CharSequence getPageTitle(int i) {
        int i2 = 0;
        for (PagerAdapter pagerAdapter : this.c) {
            int count = pagerAdapter.getCount() + i2;
            if (i2 <= i && i < count) {
                return pagerAdapter.getPageTitle(i - i2);
            }
            i2 = count;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("position");
        sb.append(i);
        sb.append(" not available while count is ");
        sb.append(getCount());
        throw new IllegalStateException(StringBuilderCache.release(sb));
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public final float getPageWidth(int i) {
        int i2 = 0;
        for (PagerAdapter pagerAdapter : this.c) {
            int count = pagerAdapter.getCount() + i2;
            if (i2 <= i && i < count) {
                return pagerAdapter.getPageWidth(i - i2);
            }
            i2 = count;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("position");
        sb.append(i);
        sb.append(" not available while count is ");
        sb.append(getCount());
        throw new IllegalStateException(StringBuilderCache.release(sb));
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public final Object instantiateItem(View container, int i) {
        Intrinsics.checkNotNullParameter(container, "container");
        Object objInstantiateItem = super.instantiateItem(container, i);
        Intrinsics.checkNotNullExpressionValue(objInstantiateItem, "instantiateItem(...)");
        return objInstantiateItem;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.viewpager.widget.PagerAdapter
    public final boolean isViewFromObject(View view, Object item) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(item, "item");
        List<? extends C0B8E<?>> list = this.c;
        if (!(list instanceof Collection) || !list.isEmpty()) {
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                C0B8E c0b8e = (C0B8E) it.next();
                if ((c0b8e instanceof ConcatenateAdapter) && ((ConcatenateAdapter) c0b8e).LIZ(item) && c0b8e.isViewFromObject(view, item)) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public final void restoreState(Parcelable parcelable, ClassLoader classLoader) {
        ConcatenateAdapter.ConcatenateState concatenateState;
        if ((parcelable instanceof ConcatenateAdapter.ConcatenateState) && (concatenateState = (ConcatenateAdapter.ConcatenateState) parcelable) != null) {
            int i = 0;
            for (Object obj : concatenateState.a) {
                int i2 = i + 1;
                if (i < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                this.c.get(i).restoreState((Parcelable) obj, classLoader);
                i = i2;
            }
        }
    }

    @Override // X.C0B8E
    public final Object addLazyItem(ViewGroup viewGroup, int i) {
        Iterator<T> it = this.c.iterator();
        int i2 = 0;
        while (it.hasNext()) {
            C0B8E c0b8e = (C0B8E) it.next();
            int count = c0b8e.getCount() + i2;
            if (i2 <= i && i < count) {
                Object objAddLazyItem = c0b8e.addLazyItem(viewGroup, i - i2);
                if (objAddLazyItem != null) {
                    return objAddLazyItem;
                }
                "Required value was null.".toString();
                throw new IllegalArgumentException("Required value was null.");
            }
            i2 = count;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("position");
        sb.append(i);
        sb.append(" not available while count is ");
        sb.append(getCount());
        throw new IllegalStateException(StringBuilderCache.release(sb));
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public final Object instantiateItem(ViewGroup container, int i) {
        Intrinsics.checkNotNullParameter(container, "container");
        int i2 = 0;
        for (PagerAdapter pagerAdapter : this.c) {
            int count = pagerAdapter.getCount() + i2;
            if (i2 <= i && i < count) {
                Object objInstantiateItem = pagerAdapter.instantiateItem(container, i - i2);
                if (objInstantiateItem == null) {
                    Object objInstantiateItem2 = super.instantiateItem(container, i);
                    Intrinsics.checkNotNullExpressionValue(objInstantiateItem2, "instantiateItem(...)");
                    return objInstantiateItem2;
                }
                return objInstantiateItem;
            }
            i2 = count;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("position");
        sb.append(i);
        sb.append(" not available while count is ");
        sb.append(getCount());
        throw new IllegalStateException(StringBuilderCache.release(sb));
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public final void destroyItem(View container, int i, Object item) {
        Intrinsics.checkNotNullParameter(container, "container");
        Intrinsics.checkNotNullParameter(item, "item");
        super.destroyItem(container, i, item);
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public final void setPrimaryItem(View container, int i, Object item) {
        Intrinsics.checkNotNullParameter(container, "container");
        Intrinsics.checkNotNullParameter(item, "item");
        super.setPrimaryItem(container, i, item);
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public final void destroyItem(ViewGroup container, int i, Object item) {
        Intrinsics.checkNotNullParameter(container, "container");
        Intrinsics.checkNotNullParameter(item, "item");
        int i2 = 0;
        for (PagerAdapter pagerAdapter : this.c) {
            int count = pagerAdapter.getCount() + i2;
            if (i2 <= i && i < count) {
                pagerAdapter.destroyItem(container, i - i2, item);
                return;
            }
            i2 = count;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("position");
        sb.append(i);
        sb.append(" not available while count is ");
        sb.append(getCount());
        throw new IllegalStateException(StringBuilderCache.release(sb));
    }

    @Override // X.C0B8E, androidx.viewpager.widget.PagerAdapter
    public final void setPrimaryItem(ViewGroup container, int i, Object item) {
        Intrinsics.checkNotNullParameter(container, "container");
        Intrinsics.checkNotNullParameter(item, "item");
        int i2 = 0;
        for (PagerAdapter pagerAdapter : this.c) {
            int count = pagerAdapter.getCount() + i2;
            if (i2 <= i && i < count) {
                pagerAdapter.setPrimaryItem(container, i - i2, item);
                return;
            }
            i2 = count;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("position");
        sb.append(i);
        sb.append(" not available while count is ");
        sb.append(getCount());
        throw new IllegalStateException(StringBuilderCache.release(sb));
    }
}
