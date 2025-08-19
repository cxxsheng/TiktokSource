package X;

import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleRegistry;
import com.bytedance.android.horizon.adapter.HorizonPagerAdapter;
import com.bytedance.android.horizon.base.model.HorizonStruct;
import com.bytedance.android.horizon.vm.HorizonVHOwner;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0tHi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public class C1663630tHi extends HorizonPagerAdapter.Holder implements InterfaceC1663610tHg {
    public final C1663620tHh k;

    @Override // X.InterfaceC1660690tCy
    public final void onViewHolderUnSelected() {
        this.k.onViewHolderUnSelected();
    }

    @Override // X.InterfaceC1663610tHg, androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public final void onPageScrollStateChanged(int i) {
        this.k.onPageScrollStateChanged(i);
    }

    @Override // X.InterfaceC1663610tHg, androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public final void onPageSelected(int i) {
        this.k.onPageSelected(i);
    }

    @Override // X.InterfaceC1660690tCy
    public final void onViewHolderSelected(int i) {
        this.k.onViewHolderSelected(i);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1663630tHi(C1662890tGW vhContext) {
        super(vhContext);
        Intrinsics.checkNotNullParameter(vhContext, "vhContext");
        this.k = new C1663620tHh(vhContext);
    }

    public final void LIZ(InterfaceC1662780tGL presenter) {
        Intrinsics.checkNotNullParameter(presenter, "presenter");
        this.k.LIZ(presenter);
    }

    @Override // X.InterfaceC1663700tHp
    public final void LIZLLL(boolean z) {
        HorizonVHOwner innerOwner = getInnerOwner();
        LifecycleRegistry lifecycleRegistry = innerOwner.a;
        if (lifecycleRegistry == null) {
            Intrinsics.throwUninitializedPropertyAccessException("lifecycle");
        }
        lifecycleRegistry.handleLifecycleEvent(Lifecycle.Event.ON_DESTROY);
        innerOwner.a = new LifecycleRegistry(innerOwner);
        LifecycleRegistry lifecycleRegistry2 = innerOwner.a;
        if (lifecycleRegistry2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("lifecycle");
        }
        lifecycleRegistry2.handleLifecycleEvent(Lifecycle.Event.ON_CREATE);
        this.k.LIZLLL(z);
    }

    @Override // X.InterfaceC1663700tHp
    public final void LIZIZ(Object obj, int i) {
        HorizonStruct data = (HorizonStruct) obj;
        Intrinsics.checkNotNullParameter(data, "data");
        LifecycleRegistry lifecycleRegistry = getInnerOwner().a;
        if (lifecycleRegistry == null) {
            Intrinsics.throwUninitializedPropertyAccessException("lifecycle");
        }
        lifecycleRegistry.handleLifecycleEvent(Lifecycle.Event.ON_START);
        this.k.LIZIZ(i, data);
    }

    @Override // X.InterfaceC1663610tHg, androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public final void onPageScrolled(int i, float f, int i2) {
        this.k.onPageScrolled(i, f, i2);
    }
}
