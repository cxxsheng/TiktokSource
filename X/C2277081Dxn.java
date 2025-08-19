package X;

import androidx.viewpager2.widget.ViewPager2;
import com.bytedance.dux.indicator.DuxBaseIndicator;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Dxn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public final class C2277081Dxn implements InterfaceC2281771ECu {
    public C2277091Dxo LIZ;
    public final /* synthetic */ ViewPager2 LIZIZ;
    public final /* synthetic */ DuxBaseIndicator LIZJ;
    public final /* synthetic */ Function0<Integer> LIZLLL;

    @Override // X.InterfaceC2281771ECu
    public final boolean LIZ() {
        if (this.LIZIZ.getChildCount() != 0) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC2281771ECu
    public final void LIZIZ() {
        C2277091Dxo c2277091Dxo = this.LIZ;
        if (c2277091Dxo != null) {
            this.LIZIZ.unregisterOnPageChangeCallback(c2277091Dxo);
        }
    }

    @Override // X.InterfaceC2281771ECu
    public final int getCount() {
        return this.LIZLLL.invoke().intValue();
    }

    @Override // X.InterfaceC2281771ECu
    public final int getCurrentItem() {
        return this.LIZJ.LIZJ(this.LIZIZ.getCurrentItem(), getCount());
    }

    @Override // X.InterfaceC2281771ECu
    public final void setCurrentItem(int i) {
        this.LIZIZ.setCurrentItem(i, false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [X.1Dxo, androidx.viewpager2.widget.ViewPager2$OnPageChangeCallback, java.lang.Object] */
    @Override // X.InterfaceC2281771ECu
    public final void LIZJ(final AbstractC1251500iYz onPageChangeListenerHelper) {
        Intrinsics.checkNotNullParameter(onPageChangeListenerHelper, "onPageChangeListenerHelper");
        final DuxBaseIndicator duxBaseIndicator = this.LIZJ;
        ?? r1 = new ViewPager2.OnPageChangeCallback() { // from class: X.1Dxo
            @Override // androidx.viewpager2.widget.ViewPager2.OnPageChangeCallback
            public final void onPageScrollStateChanged(int i) {
            }

            @Override // androidx.viewpager2.widget.ViewPager2.OnPageChangeCallback
            public final void onPageSelected(int i) {
            }

            @Override // androidx.viewpager2.widget.ViewPager2.OnPageChangeCallback
            public final void onPageScrolled(int i, float f, int i2) {
                onPageChangeListenerHelper.LIZJ(f, duxBaseIndicator.LIZJ(i, this.getCount()));
            }
        };
        this.LIZ = r1;
        ViewPager2 viewPager2 = this.LIZIZ;
        Intrinsics.checkNotNull(r1);
        viewPager2.registerOnPageChangeCallback(r1);
    }

    public C2277081Dxn(ViewPager2 viewPager2, DuxBaseIndicator duxBaseIndicator, Function0<Integer> function0) {
        this.LIZIZ = viewPager2;
        this.LIZJ = duxBaseIndicator;
        this.LIZLLL = function0;
    }
}
