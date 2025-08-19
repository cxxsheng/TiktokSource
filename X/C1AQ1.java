package X;

import android.content.res.Resources;
import android.database.DataSetObserver;
import android.view.View;
import android.view.ViewGroup;
import androidx.viewpager.widget.PagerAdapter;
import com.bytedance.android.live.openplatform.impl.miniappanchor.choose.page.list.banner.SimpleCarouselViewPager;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1AQ1, reason: invalid class name */
/* loaded from: classes42.dex */
public final class C1AQ1 extends PagerAdapter {
    public final PagerAdapter a;
    public final /* synthetic */ SimpleCarouselViewPager b;

    @Override // androidx.viewpager.widget.PagerAdapter
    public final int getCount() {
        if (this.a.getCount() == 0) {
            return 0;
        }
        if (this.b.getEnableInfiniteCarousel()) {
            return UserPublishActiveness.INVALID_VALUE;
        }
        return this.a.getCount();
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public final void finishUpdate(ViewGroup container) {
        Intrinsics.checkNotNullParameter(container, "container");
        super.finishUpdate(container);
        this.b.LIZ();
    }

    public C1AQ1(final SimpleCarouselViewPager simpleCarouselViewPager, PagerAdapter realPagerAdapter) {
        Intrinsics.checkNotNullParameter(realPagerAdapter, "realPagerAdapter");
        this.b = simpleCarouselViewPager;
        this.a = realPagerAdapter;
        realPagerAdapter.registerDataSetObserver(new DataSetObserver() { // from class: X.1AQ0
            @Override // android.database.DataSetObserver
            public final void onChanged() throws Resources.NotFoundException {
                this.LIZ.notifyDataSetChanged();
                SimpleCarouselViewPager simpleCarouselViewPager2 = simpleCarouselViewPager;
                if (simpleCarouselViewPager2.d && simpleCarouselViewPager2.getCount() > 0) {
                    simpleCarouselViewPager2.e.setCurrentItem(1073741823 - (1073741823 % simpleCarouselViewPager2.getCount()));
                }
            }
        });
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public final Object instantiateItem(ViewGroup container, int i) {
        Intrinsics.checkNotNullParameter(container, "container");
        PagerAdapter pagerAdapter = this.a;
        Object objInstantiateItem = pagerAdapter.instantiateItem(container, i % pagerAdapter.getCount());
        Intrinsics.checkNotNullExpressionValue(objInstantiateItem, "instantiateItem(...)");
        return objInstantiateItem;
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public final boolean isViewFromObject(View view, Object object) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(object, "object");
        return this.a.isViewFromObject(view, object);
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public final void destroyItem(ViewGroup container, int i, Object object) {
        Intrinsics.checkNotNullParameter(container, "container");
        Intrinsics.checkNotNullParameter(object, "object");
        PagerAdapter pagerAdapter = this.a;
        pagerAdapter.destroyItem(container, i % pagerAdapter.getCount(), object);
    }
}
