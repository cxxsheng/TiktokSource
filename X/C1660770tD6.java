package X;

import com.bytedance.android.horizon.base.model.HorizonModel;
import com.bytedance.android.horizon.presenter.IHorizonViewPresenter;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0tD6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public class C1660770tD6 implements IHorizonViewPresenter {
    @Override // com.bytedance.android.horizon.presenter.IHorizonViewPresenter
    public final void bind(HorizonModel model) {
        Intrinsics.checkNotNullParameter(model, "model");
    }

    @Override // com.bytedance.android.horizon.base.HorizonItemViewModelOwner
    public final String getUniqueKey() {
        return "";
    }

    @Override // com.bytedance.android.horizon.presenter.IHorizonViewPresenter
    public final boolean hasBind() {
        return true;
    }

    @Override // com.bytedance.android.horizon.presenter.IHorizonViewPresenter
    public final void onConfigChanged() {
    }

    @Override // com.bytedance.android.horizon.presenter.IHorizonViewPresenter
    public final void onDestroy() {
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

    @Override // com.bytedance.android.horizon.presenter.IHorizonViewPresenter
    public final void onSelected(boolean z) {
    }

    @Override // com.bytedance.android.horizon.presenter.IHorizonViewPresenter
    public final void reset() {
    }

    @Override // com.bytedance.android.horizon.presenter.IHorizonViewPresenter
    public final void unbind() {
    }
}
