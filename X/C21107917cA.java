package X;

import X.InterfaceC289520BGh;
import android.view.ViewGroup;
import androidx.viewpager.widget.ViewPager;
import com.bytedance.android.anya.MVIState;
import com.bytedance.android.anya.MVIViewPagerAdapter;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;

/* renamed from: X.17cA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21107917cA<SUPER_STATE extends MVIState<?>, PAGE_STATE extends MVIState<?>, PAGE_ACTION extends InterfaceC289520BGh> {
    public final Function2<C21105317bk<SUPER_STATE>, SUPER_STATE, InterfaceC21118117do<SUPER_STATE, PAGE_STATE>> LIZ;
    public final Function3<ViewGroup, Integer, Integer, AbstractC21111417cj<PAGE_STATE, PAGE_ACTION>> LIZIZ;
    public final ViewPager LIZJ;
    public final Function1<Function3<? super ViewGroup, ? super Integer, ? super Integer, ? extends AbstractC21111417cj<PAGE_STATE, PAGE_ACTION>>, MVIViewPagerAdapter<PAGE_STATE, PAGE_ACTION>> LIZLLL;

    public C21107917cA(Function2 function2, Function3 function3, ViewPager viewPager, Function1 function1) {
        this.LIZ = function2;
        this.LIZIZ = function3;
        this.LIZJ = viewPager;
        this.LIZLLL = function1;
    }
}
