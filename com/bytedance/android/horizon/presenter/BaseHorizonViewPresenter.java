package com.bytedance.android.horizon.presenter;

import X.C1657430t7i;
import X.InterfaceC1660280tCJ;
import X.InterfaceC1660310tCM;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.android.horizon.api.IHorizonView;
import com.bytedance.android.horizon.base.model.HorizonModel;
import com.bytedance.android.horizon.base.model.HorizonParams;
import com.bytedance.android.horizon.viewmodel.HorizonItemViewModel;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS864S0100000_33;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public abstract class BaseHorizonViewPresenter implements IHorizonViewPresenter, InterfaceC1660280tCJ, InterfaceC1660310tCM {
    public boolean a;
    public boolean b;
    public Fragment c;
    public final FragmentActivity d;
    public HorizonModel e;
    public final Lazy f;
    public final String g;
    public final HorizonParams h;

    public final HorizonItemViewModel getHorizonItemViewModel() {
        return (HorizonItemViewModel) this.f.getValue();
    }

    public void observeVM(Fragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
    }

    public void onBindInner$horizon_release(HorizonModel model) {
        Intrinsics.checkNotNullParameter(model, "model");
    }

    @Override // com.bytedance.android.horizon.presenter.IHorizonViewPresenter
    public void onConfigChanged() {
    }

    @Override // com.bytedance.android.horizon.presenter.IHorizonViewPresenter
    public void onDestroy() {
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public void onPageScrollStateChanged(int i) {
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public void onPageScrolled(int i, float f, int i2) {
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public void onPageSelected(int i) {
    }

    @Override // com.bytedance.android.horizon.presenter.IHorizonViewPresenter
    public void onSelected(boolean z) {
    }

    public abstract void onUnbind();

    @Override // com.bytedance.android.horizon.presenter.IHorizonViewPresenter
    public void reset() {
    }

    public final FragmentActivity getActivity() {
        return this.d;
    }

    public final Fragment getFragment() {
        return this.c;
    }

    public final boolean getHasBind() {
        return this.a;
    }

    public final boolean getHasObserved() {
        return this.b;
    }

    public final HorizonModel getHorizonModel$horizon_release() {
        return this.e;
    }

    public final HorizonParams getParams$horizon_release() {
        return this.h;
    }

    @Override // X.InterfaceC1660310tCM
    public String getTag() {
        return this.g;
    }

    @Override // com.bytedance.android.horizon.presenter.IHorizonViewPresenter
    public boolean hasBind() {
        return this.a;
    }

    @Override // X.InterfaceC1657510t7q
    public C1657430t7i LJJII() {
        return this.h.LJIILL;
    }

    @Override // com.bytedance.android.horizon.presenter.IHorizonViewPresenter
    public void unbind() {
        onUnbind();
        this.a = false;
    }

    @Override // com.bytedance.android.horizon.base.HorizonItemViewModelOwner
    public String getUniqueKey() {
        String uniqueKey;
        IHorizonView iHorizonView = this.h.LJIIIZ;
        if (iHorizonView == null || (uniqueKey = iHorizonView.getUniqueKey()) == null) {
            return "";
        }
        return uniqueKey;
    }

    public final void setFragment(Fragment fragment) {
        this.c = fragment;
    }

    public final void setHasBind(boolean z) {
        this.a = z;
    }

    public final void setHasObserved(boolean z) {
        this.b = z;
    }

    public final void setHorizonModel$horizon_release(HorizonModel horizonModel) {
        this.e = horizonModel;
    }

    @Override // com.bytedance.android.horizon.presenter.IHorizonViewPresenter
    public void bind(HorizonModel model) {
        Intrinsics.checkNotNullParameter(model, "model");
        this.e = model;
        if (!this.b) {
            Fragment fragment = this.c;
            if (fragment != null) {
                observeVM(fragment);
            }
            this.b = true;
        }
        onBindInner$horizon_release(model);
        this.a = true;
    }

    public BaseHorizonViewPresenter(HorizonParams params) {
        Intrinsics.checkNotNullParameter(params, "params");
        this.h = params;
        this.c = params.getFragment();
        FragmentActivity activity = params.LIZIZ;
        if (activity == null) {
            Fragment fragment = params.getFragment();
            if (fragment != null) {
                activity = fragment.getActivity();
            } else {
                activity = null;
            }
        }
        this.d = activity;
        this.f = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new ALambdaS864S0100000_33(this, 30));
        this.g = "BaseHorizonViewPresenter";
    }
}
