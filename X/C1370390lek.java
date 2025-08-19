package X;

import androidx.viewpager.widget.ViewPager;
import com.bytedance.creativex.mediaimport.preview.internal.base.BasePreviewMainPagerView;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0lek, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1370390lek extends BasePreviewMainPagerView<InterfaceC568000M9j> {
    public final Function2<Integer, InterfaceC568000M9j, InterfaceC1370420len<InterfaceC568000M9j>> LJII;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public C1370390lek(ViewPager innerViewPager, Function2<? super Integer, ? super InterfaceC568000M9j, ? extends InterfaceC1370420len<InterfaceC568000M9j>> pageViewProvider) {
        super(innerViewPager);
        Intrinsics.checkNotNullParameter(innerViewPager, "innerViewPager");
        Intrinsics.checkNotNullParameter(pageViewProvider, "pageViewProvider");
        this.LJII = pageViewProvider;
    }
}
