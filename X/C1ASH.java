package X;

import android.database.DataSetObserver;
import android.view.View;
import android.view.ViewGroup;
import androidx.viewpager.widget.PagerAdapter;
import kotlin.Deprecated;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1ASH, reason: invalid class name */
/* loaded from: classes42.dex */
public final class C1ASH extends PagerAdapter {
    public final PagerAdapter a;
    public boolean b;

    public final void superNotifyDataSetChanged() {
        super.notifyDataSetChanged();
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public final int getCount() {
        return this.a.getCount();
    }

    public C1ASH(PagerAdapter mDelegete) {
        Intrinsics.checkNotNullParameter(mDelegete, "mDelegete");
        this.a = mDelegete;
        mDelegete.registerDataSetObserver(new DataSetObserver(this) { // from class: X.1ASI
            public final C1ASH LIZ;

            @Override // android.database.DataSetObserver
            public final void onInvalidated() {
                onChanged();
            }

            @Override // android.database.DataSetObserver
            public final void onChanged() {
                C1ASH c1ash = this.LIZ;
                if (c1ash != null) {
                    c1ash.superNotifyDataSetChanged();
                }
            }

            {
                Intrinsics.checkNotNullParameter(this, "mParent");
                this.LIZ = this;
            }
        });
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public final int getItemPosition(Object object) {
        Intrinsics.checkNotNullParameter(object, "object");
        int itemPosition = this.a.getItemPosition(object);
        if (this.b) {
            if (itemPosition == -2 || itemPosition == -1) {
                return -2;
            }
            return (getCount() - itemPosition) - 1;
        }
        return itemPosition;
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public final CharSequence getPageTitle(int i) {
        if (this.b) {
            i = (getCount() - i) - 1;
        }
        return this.a.getPageTitle(i);
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public final float getPageWidth(int i) {
        if (this.b) {
            i = (getCount() - i) - 1;
        }
        return this.a.getPageWidth(i);
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    @Deprecated(message = "")
    public final Object instantiateItem(View container, int i) {
        Intrinsics.checkNotNullParameter(container, "container");
        if (this.b) {
            i = (getCount() - i) - 1;
        }
        Object objInstantiateItem = this.a.instantiateItem(container, i);
        Intrinsics.checkNotNullExpressionValue(objInstantiateItem, "mDelegete.instantiateItem(container, position)");
        return objInstantiateItem;
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public final boolean isViewFromObject(View view, Object o) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(o, "o");
        return this.a.isViewFromObject(view, o);
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public final Object instantiateItem(ViewGroup container, int i) {
        Intrinsics.checkNotNullParameter(container, "container");
        if (this.b) {
            i = (getCount() - i) - 1;
        }
        Object objInstantiateItem = this.a.instantiateItem(container, i);
        Intrinsics.checkNotNullExpressionValue(objInstantiateItem, "mDelegete.instantiateItem(container, position)");
        return objInstantiateItem;
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public final void destroyItem(ViewGroup container, int i, Object object) {
        Intrinsics.checkNotNullParameter(container, "container");
        Intrinsics.checkNotNullParameter(object, "object");
        if (this.b) {
            i = (getCount() - i) - 1;
        }
        this.a.destroyItem(container, i, object);
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public final void setPrimaryItem(ViewGroup container, int i, Object object) {
        Intrinsics.checkNotNullParameter(container, "container");
        Intrinsics.checkNotNullParameter(object, "object");
        if (this.b) {
            i = (getCount() - i) - 1;
        }
        this.a.setPrimaryItem(container, i, object);
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    @Deprecated(message = "")
    public final void destroyItem(View container, int i, Object object) {
        Intrinsics.checkNotNullParameter(container, "container");
        Intrinsics.checkNotNullParameter(object, "object");
        if (this.b) {
            i = (getCount() - i) - 1;
        }
        this.a.destroyItem(container, i, object);
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    @Deprecated(message = "")
    public final void setPrimaryItem(View container, int i, Object object) {
        Intrinsics.checkNotNullParameter(container, "container");
        Intrinsics.checkNotNullParameter(object, "object");
        if (this.b) {
            i = (getCount() - i) - 1;
        }
        this.a.setPrimaryItem(container, i, object);
    }
}
