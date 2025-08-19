package X;

import android.database.DataSetObserver;
import android.view.View;
import android.view.ViewGroup;
import androidx.viewpager.widget.PagerAdapter;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1ASC, reason: invalid class name */
/* loaded from: classes42.dex */
public final class C1ASC extends PagerAdapter {
    public List<? extends PagerAdapter> a = CollectionsKt__CollectionsKt.emptyList();

    @Override // androidx.viewpager.widget.PagerAdapter
    public final int getCount() {
        Iterator<T> it = this.a.iterator();
        int count = 0;
        while (it.hasNext()) {
            count += ((PagerAdapter) it.next()).getCount();
        }
        return count;
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public final void notifyDataSetChanged() {
        Iterator<T> it = this.a.iterator();
        while (it.hasNext()) {
            ((PagerAdapter) it.next()).notifyDataSetChanged();
        }
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public final void startUpdate(View container) {
        Intrinsics.checkNotNullParameter(container, "container");
        super.startUpdate(container);
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public final void finishUpdate(ViewGroup container) {
        Intrinsics.checkNotNullParameter(container, "container");
        Iterator<T> it = this.a.iterator();
        while (it.hasNext()) {
            ((PagerAdapter) it.next()).finishUpdate(container);
        }
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public final void registerDataSetObserver(DataSetObserver observer) {
        Intrinsics.checkNotNullParameter(observer, "observer");
        Iterator<T> it = this.a.iterator();
        while (it.hasNext()) {
            ((PagerAdapter) it.next()).registerDataSetObserver(observer);
        }
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public final void startUpdate(ViewGroup container) {
        Intrinsics.checkNotNullParameter(container, "container");
        Iterator<T> it = this.a.iterator();
        while (it.hasNext()) {
            ((PagerAdapter) it.next()).startUpdate(container);
        }
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public final void unregisterDataSetObserver(DataSetObserver observer) {
        Intrinsics.checkNotNullParameter(observer, "observer");
        Iterator<T> it = this.a.iterator();
        while (it.hasNext()) {
            ((PagerAdapter) it.next()).unregisterDataSetObserver(observer);
        }
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public final CharSequence getPageTitle(int i) {
        int i2 = 0;
        for (PagerAdapter pagerAdapter : this.a) {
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
        for (PagerAdapter pagerAdapter : this.a) {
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

    @Override // androidx.viewpager.widget.PagerAdapter
    public final boolean isViewFromObject(View view, Object item) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(item, "item");
        List<? extends PagerAdapter> list = this.a;
        if (!(list instanceof Collection) || !list.isEmpty()) {
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                if (((PagerAdapter) it.next()).isViewFromObject(view, item)) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public final Object instantiateItem(ViewGroup container, int i) {
        Intrinsics.checkNotNullParameter(container, "container");
        int i2 = 0;
        for (PagerAdapter pagerAdapter : this.a) {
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
        for (PagerAdapter pagerAdapter : this.a) {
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

    @Override // androidx.viewpager.widget.PagerAdapter
    public final void setPrimaryItem(ViewGroup container, int i, Object item) {
        Intrinsics.checkNotNullParameter(container, "container");
        Intrinsics.checkNotNullParameter(item, "item");
        int i2 = 0;
        for (PagerAdapter pagerAdapter : this.a) {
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
