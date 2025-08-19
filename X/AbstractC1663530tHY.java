package X;

import android.view.View;
import androidx.viewpager.widget.ViewPager;
import com.bytedance.android.horizon.adapter.HorizonPagerAdapter;
import com.bytedance.android.horizon.vm.HorizonVHOwner;
import com.ss.android.ugc.aweme.horizon.model.CommonHorizonParams;
import com.ss.android.ugc.aweme.horizon.model.CommonHorizonStruct;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0tHY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public abstract class AbstractC1663530tHY extends HorizonPagerAdapter.Holder implements InterfaceC1663700tHp<CommonHorizonStruct>, InterfaceC1660690tCy, ViewPager.OnPageChangeListener {
    public final CommonHorizonParams k;

    @Override // X.InterfaceC1663700tHp
    /* renamed from: LIZ, reason: merged with bridge method [inline-methods] */
    public void LIZIZ(CommonHorizonStruct commonHorizonStruct, int i) {
    }

    @Override // X.InterfaceC1663700tHp
    public void LIZLLL(boolean z) {
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public final void onPageScrollStateChanged(int i) {
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public final void onPageScrolled(int i, float f, int i2) {
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public final void onPageSelected(int i) {
    }

    @Override // X.InterfaceC1660690tCy
    public final void onViewHolderSelected(int i) {
    }

    @Override // X.InterfaceC1660690tCy
    public final void onViewHolderUnSelected() {
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractC1663530tHY(View itemView, CommonHorizonParams params) {
        super(new C1662890tGW(itemView, params.LIZLLL(), params, new HorizonVHOwner(params.LIZLLL())));
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(params, "params");
        this.k = params;
    }
}
