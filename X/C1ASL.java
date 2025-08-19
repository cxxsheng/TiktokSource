package X;

import android.database.DataSetObserver;
import android.os.Parcelable;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentPagerAdapter;
import androidx.viewpager.widget.PagerAdapter;
import dmt.viewpager.DmtRtlViewPager;

/* renamed from: X.1ASL, reason: invalid class name */
/* loaded from: classes42.dex */
public class C1ASL extends FragmentPagerAdapter {
    public final PagerAdapter a;
    public final /* synthetic */ DmtRtlViewPager b;

    public final void superNotifyDataSetChanged() {
        super.notifyDataSetChanged();
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public final int getCount() {
        return this.a.getCount();
    }

    @Override // androidx.fragment.app.FragmentPagerAdapter, androidx.viewpager.widget.PagerAdapter
    public final Parcelable saveState() {
        return this.a.saveState();
    }

    @Override // androidx.fragment.app.FragmentPagerAdapter, androidx.viewpager.widget.PagerAdapter
    public final void finishUpdate(ViewGroup viewGroup) {
        this.a.finishUpdate(viewGroup);
    }

    @Override // androidx.fragment.app.FragmentPagerAdapter, androidx.viewpager.widget.PagerAdapter
    public final void startUpdate(ViewGroup viewGroup) {
        this.a.startUpdate(viewGroup);
    }

    @Override // androidx.fragment.app.FragmentPagerAdapter
    public final Fragment getItem(int i) {
        if (this.b.LJJJJIZL()) {
            i = (getCount() - i) - 1;
        }
        return ((FragmentPagerAdapter) this.a).getItem(i);
    }

    @Override // androidx.fragment.app.FragmentPagerAdapter
    public final long getItemId(int i) {
        if (this.b.LJJJJIZL()) {
            i = (getCount() - i) - 1;
        }
        return super.getItemId(i);
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public final int getItemPosition(Object obj) {
        int itemPosition = this.a.getItemPosition(obj);
        if (this.b.LJJJJIZL()) {
            if (itemPosition != -1 && itemPosition != -2) {
                return (getCount() - itemPosition) - 1;
            }
            return -2;
        }
        return itemPosition;
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public final CharSequence getPageTitle(int i) {
        if (this.b.LJJJJIZL()) {
            i = (getCount() - i) - 1;
        }
        return this.a.getPageTitle(i);
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public final float getPageWidth(int i) {
        if (this.b.LJJJJIZL()) {
            i = (getCount() - i) - 1;
        }
        return this.a.getPageWidth(i);
    }

    @Override // androidx.fragment.app.FragmentPagerAdapter, androidx.viewpager.widget.PagerAdapter
    public final boolean isViewFromObject(View view, Object obj) {
        return this.a.isViewFromObject(view, obj);
    }

    @Override // androidx.fragment.app.FragmentPagerAdapter, androidx.viewpager.widget.PagerAdapter
    public final void restoreState(Parcelable parcelable, ClassLoader classLoader) {
        this.a.restoreState(parcelable, classLoader);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1ASL(DmtRtlViewPager dmtRtlViewPager, PagerAdapter pagerAdapter) {
        super(null);
        this.b = dmtRtlViewPager;
        this.a = pagerAdapter;
        pagerAdapter.registerDataSetObserver(new DataSetObserver(this) { // from class: X.1ASM
            public final C1ASL LIZ;

            @Override // android.database.DataSetObserver
            public final void onInvalidated() {
                onChanged();
            }

            @Override // android.database.DataSetObserver
            public final void onChanged() {
                C1ASL c1asl = this.LIZ;
                if (c1asl != null) {
                    c1asl.superNotifyDataSetChanged();
                }
            }

            {
                this.LIZ = this;
            }
        });
    }

    @Override // androidx.fragment.app.FragmentPagerAdapter, androidx.viewpager.widget.PagerAdapter
    public final Object instantiateItem(ViewGroup viewGroup, int i) {
        if (this.b.LJJJJIZL()) {
            i = (getCount() - i) - 1;
        }
        return this.a.instantiateItem(viewGroup, i);
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public final Object instantiateItem(View view, int i) {
        if (this.b.LJJJJIZL()) {
            i = (getCount() - i) - 1;
        }
        return this.a.instantiateItem(view, i);
    }

    @Override // androidx.fragment.app.FragmentPagerAdapter, androidx.viewpager.widget.PagerAdapter
    public final void destroyItem(ViewGroup viewGroup, int i, Object obj) {
        if (this.b.LJJJJIZL()) {
            i = (getCount() - i) - 1;
        }
        if (i < 0) {
            i = 0;
        }
        this.a.destroyItem(viewGroup, i, obj);
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public final void setPrimaryItem(View view, int i, Object obj) {
        if (this.b.LJJJJIZL()) {
            i = (getCount() - i) - 1;
        }
        this.a.setPrimaryItem(view, i, obj);
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public final void destroyItem(View view, int i, Object obj) {
        if (this.b.LJJJJIZL()) {
            i = (getCount() - i) - 1;
        }
        this.a.destroyItem(view, i, obj);
    }

    @Override // androidx.fragment.app.FragmentPagerAdapter, androidx.viewpager.widget.PagerAdapter
    public final void setPrimaryItem(ViewGroup viewGroup, int i, Object obj) {
        if (this.b.LJJJJIZL()) {
            i = (getCount() - i) - 1;
        }
        this.a.setPrimaryItem(viewGroup, i, obj);
    }
}
