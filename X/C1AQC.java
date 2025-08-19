package X;

import android.content.res.Resources;
import com.bytedance.android.live.openplatform.impl.miniappanchor.choose.page.list.banner.SimpleCarouselIndicator;
import com.bytedance.android.live.openplatform.impl.miniappanchor.choose.page.list.banner.SimpleCarouselViewPager;

/* renamed from: X.1AQC, reason: invalid class name */
/* loaded from: classes42.dex */
public final class C1AQC implements InterfaceC2222108gS {
    public C1AQF LIZ;
    public final /* synthetic */ SimpleCarouselViewPager LIZIZ;
    public final /* synthetic */ SimpleCarouselIndicator LIZJ;

    @Override // X.InterfaceC2222108gS
    public final int getCount() {
        return this.LIZIZ.getCount();
    }

    @Override // X.InterfaceC2222108gS
    public final void setCurrentItem(int i) throws Resources.NotFoundException {
        SimpleCarouselViewPager simpleCarouselViewPager = this.LIZIZ;
        if (i >= 0 && i < simpleCarouselViewPager.getCount()) {
            simpleCarouselViewPager.e.setCurrentItem(simpleCarouselViewPager.e.getCurrentItem() + (i - simpleCarouselViewPager.getCurrentItem()), true);
            return;
        }
        simpleCarouselViewPager.getClass();
    }

    public C1AQC(SimpleCarouselViewPager simpleCarouselViewPager, SimpleCarouselIndicator simpleCarouselIndicator) {
        this.LIZIZ = simpleCarouselViewPager;
        this.LIZJ = simpleCarouselIndicator;
    }
}
