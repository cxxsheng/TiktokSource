package X;

import android.content.res.Resources;
import androidx.viewpager.widget.PagerAdapter;
import androidx.viewpager.widget.ViewPager;
import com.bytedance.dux.indicator.DuxBaseIndicator;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1ECR, reason: invalid class name */
/* loaded from: classes46.dex */
public final class C1ECR implements InterfaceC2281771ECu {
    public C1ECQ LIZ;
    public final /* synthetic */ ViewPager LIZIZ;
    public final /* synthetic */ DuxBaseIndicator LIZJ;
    public final /* synthetic */ Function0<Integer> LIZLLL;

    @Override // X.InterfaceC2281771ECu
    public final void LIZIZ() {
        C1ECQ c1ecq = this.LIZ;
        if (c1ecq != null) {
            this.LIZIZ.removeOnPageChangeListener(c1ecq);
        }
    }

    @Override // X.InterfaceC2281771ECu
    public final int getCount() {
        return this.LIZLLL.invoke().intValue();
    }

    @Override // X.InterfaceC2281771ECu
    public final boolean LIZ() {
        ViewPager viewPager = this.LIZIZ;
        Intrinsics.checkNotNullParameter(viewPager, "<this>");
        PagerAdapter adapter = viewPager.getAdapter();
        if (adapter == null || adapter.getCount() <= 0) {
            return false;
        }
        return true;
    }

    @Override // X.InterfaceC2281771ECu
    public final int getCurrentItem() {
        return this.LIZJ.LIZJ(this.LIZIZ.getCurrentItem(), getCount());
    }

    @Override // X.InterfaceC2281771ECu
    public final void setCurrentItem(int i) throws Resources.NotFoundException {
        this.LIZIZ.setCurrentItem(i, false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [X.1ECQ, androidx.viewpager.widget.ViewPager$OnPageChangeListener, java.lang.Object] */
    @Override // X.InterfaceC2281771ECu
    public final void LIZJ(final AbstractC1251500iYz onPageChangeListenerHelper) {
        Intrinsics.checkNotNullParameter(onPageChangeListenerHelper, "onPageChangeListenerHelper");
        final DuxBaseIndicator duxBaseIndicator = this.LIZJ;
        ?? r1 = new ViewPager.OnPageChangeListener() { // from class: X.1ECQ
            @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
            public final void onPageScrollStateChanged(int i) {
            }

            @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
            public final void onPageSelected(int i) {
            }

            @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
            public final void onPageScrolled(int i, float f, int i2) {
                onPageChangeListenerHelper.LIZJ(f, duxBaseIndicator.LIZJ(i, this.getCount()));
            }
        };
        this.LIZ = r1;
        ViewPager viewPager = this.LIZIZ;
        Intrinsics.checkNotNull(r1);
        viewPager.addOnPageChangeListener(r1);
    }

    public C1ECR(ViewPager viewPager, DuxBaseIndicator duxBaseIndicator, Function0<Integer> function0) {
        this.LIZIZ = viewPager;
        this.LIZJ = duxBaseIndicator;
        this.LIZLLL = function0;
    }
}
