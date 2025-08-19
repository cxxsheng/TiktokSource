package X;

import androidx.viewpager.widget.PagerAdapter;
import androidx.viewpager.widget.ViewPager;
import com.bytedance.creativex.mediaimport.view.internal.main.MaterialSelectView;
import com.bytedance.creativex.mediaimport.view.internal.pager.MediaSelectMainPagerView;
import com.ss.android.ugc.aweme.shortvideo.sticker.widget.tablayout.TabLayout;
import java.util.List;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0led, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1370320led extends MediaSelectMainPagerView {
    public final /* synthetic */ MaterialSelectView LJIIIZ;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1370320led(ViewPager viewPager, TabLayout tabLayout, MaterialSelectView materialSelectView, Function1<? super List<? extends Pair<C568500MBh<C0M99>, ? extends Function1<? super Boolean, Unit>>>, ? extends PagerAdapter> function1, Function1<? super List<? extends Pair<C568500MBh<Object>, ? extends Function1<? super Boolean, Unit>>>, ? extends PagerAdapter> function12, Function1<? super C1370340lef, Unit> function13) {
        super(viewPager, tabLayout, function1, function12, function13);
        this.LJIIIZ = materialSelectView;
        Intrinsics.checkNotNull(viewPager);
        Intrinsics.checkNotNull(tabLayout);
    }
}
