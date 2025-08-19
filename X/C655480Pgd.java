package X;

import com.bytedance.android.live.ktv.common.karaokestation.model.FirstLevelTab;
import com.bytedance.android.live.ktv.common.karaokestation.model.SecondLevelTabViewSelectedType;
import com.bytedance.android.live.ktv.common.karaokestation.view.ScrollControlViewPager;
import com.bytedance.android.live.ktv.common.karaokestation.view.secondleveltab.SecondLevelTabView;
import com.bytedance.android.live.soloktv.karaokestation.view.SoloKtvHomeFragment;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.ALambdaS846S0100000_15;

/* renamed from: X.0Pgd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C655480Pgd extends AbstractC655170Pg8 {
    public final /* synthetic */ SoloKtvHomeFragment a;

    public C655480Pgd(SoloKtvHomeFragment soloKtvHomeFragment) {
        this.a = soloKtvHomeFragment;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public final void onPageSelected(int i) {
        List<C270860Acj> listZi1;
        C270860Acj c270860AcjTj;
        SoloKtvHomeFragment soloKtvHomeFragment = this.a;
        ScrollControlViewPager scrollControlViewPager = soloKtvHomeFragment.N;
        if (scrollControlViewPager == null || i != scrollControlViewPager.getCurrentItem()) {
            ScrollControlViewPager scrollControlViewPager2 = soloKtvHomeFragment.N;
            if (scrollControlViewPager2 != null) {
                scrollControlViewPager2.LJII(i, new ALambdaS846S0100000_15(soloKtvHomeFragment, 221));
            }
            SecondLevelTabView secondLevelTabView = soloKtvHomeFragment.M;
            if (secondLevelTabView != null) {
                secondLevelTabView.scrollToPosition(i);
            }
        }
        InterfaceC271390Ada interfaceC271390Ada = soloKtvHomeFragment.d;
        if (interfaceC271390Ada != null && (c270860AcjTj = interfaceC271390Ada.Tj(FirstLevelTab.OrderSongTab.getValue())) != null && c270860AcjTj.LJIIJJI == i) {
            return;
        }
        InterfaceC271390Ada interfaceC271390Ada2 = soloKtvHomeFragment.d;
        C270860Acj c270860Acj = null;
        if (interfaceC271390Ada2 != null && (listZi1 = interfaceC271390Ada2.Zi1(FirstLevelTab.OrderSongTab.getValue())) != null) {
            Iterator<T> it = listZi1.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Object next = it.next();
                C270860Acj c270860Acj2 = (C270860Acj) next;
                ScrollControlViewPager scrollControlViewPager3 = soloKtvHomeFragment.N;
                if (scrollControlViewPager3 != null && c270860Acj2.LJIIJJI == scrollControlViewPager3.getCurrentItem()) {
                    c270860Acj = next;
                    break;
                }
            }
            c270860Acj = c270860Acj;
        }
        soloKtvHomeFragment.wV(false, SecondLevelTabViewSelectedType.SLIDE, c270860Acj);
    }
}
