package com.bytedance.android.annie.bridge.method;

import X.AbstractC1422560n0t;
import X.AbstractC1432180nGP;
import X.C1413320mlz;
import X.C1422620n0z;
import X.InterfaceC1422570n0u;
import android.content.Context;
import com.bytedance.android.annie.Annie;
import com.bytedance.android.annie.bridge.method.abs.ShowLoadingResultModel;
import com.bytedance.android.annie.container.fragment.IInnerHybridFragment;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.web.jsbridge2.CallContext;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes25.dex */
public final class LoadingMethods$ShowLoadingMethod extends AbstractC1422560n0t<C1413320mlz, ShowLoadingResultModel> {
    public IInnerHybridFragment fragment;

    @Override // X.AbstractC1422560n0t, com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
    public void onTerminate() {
    }

    public final IInnerHybridFragment getFragment() {
        return this.fragment;
    }

    public final void setFragment(IInnerHybridFragment iInnerHybridFragment) {
        this.fragment = iInnerHybridFragment;
    }

    public LoadingMethods$ShowLoadingMethod(IInnerHybridFragment iInnerHybridFragment) {
        this.fragment = iInnerHybridFragment;
    }

    public LoadingMethods$ShowLoadingMethod(ContextProviderFactory providerFactory) {
        Intrinsics.checkNotNullParameter(providerFactory, "providerFactory");
        IInnerHybridFragment iInnerHybridFragment = (IInnerHybridFragment) providerFactory.provideInstance(IInnerHybridFragment.class);
        if (iInnerHybridFragment != null) {
            this.fragment = iInnerHybridFragment;
        }
    }

    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
    public void invoke(C1413320mlz params, CallContext context) {
        AbstractC1432180nGP loadingFragment;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(context, "context");
        IInnerHybridFragment iInnerHybridFragment = this.fragment;
        if (iInnerHybridFragment != null) {
            loadingFragment = iInnerHybridFragment.getLoadingFragment();
        } else {
            loadingFragment = null;
        }
        InterfaceC1422570n0u interfaceC1422570n0u = (InterfaceC1422570n0u) Annie.LJIIIZ(InterfaceC1422570n0u.class, "host");
        Context context2 = context.getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "context.context");
        interfaceC1422570n0u.LJIILLIIL(context2, loadingFragment, params, new C1422620n0z(this));
    }
}
