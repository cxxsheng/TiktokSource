package com.bytedance.android.annie.bridge.method;

import X.AbstractC1432180nGP;
import X.C1422610n0y;
import X.InterfaceC1422570n0u;
import android.content.Context;
import com.bytedance.android.annie.Annie;
import com.bytedance.android.annie.container.fragment.IInnerHybridFragment;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.web.jsbridge2.BaseStatefulMethod;
import com.bytedance.ies.web.jsbridge2.CallContext;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes25.dex */
public final class LoadingMethods$HideLoadingMethod extends BaseStatefulMethod<JSONObject, Object> {
    public IInnerHybridFragment fragment;

    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
    public void onTerminate() {
    }

    public final IInnerHybridFragment getFragment() {
        return this.fragment;
    }

    public final void setFragment(IInnerHybridFragment iInnerHybridFragment) {
        this.fragment = iInnerHybridFragment;
    }

    public LoadingMethods$HideLoadingMethod(IInnerHybridFragment iInnerHybridFragment) {
        this.fragment = iInnerHybridFragment;
    }

    public LoadingMethods$HideLoadingMethod(ContextProviderFactory providerFactory) {
        Intrinsics.checkNotNullParameter(providerFactory, "providerFactory");
        IInnerHybridFragment iInnerHybridFragment = (IInnerHybridFragment) providerFactory.provideInstance(IInnerHybridFragment.class);
        if (iInnerHybridFragment != null) {
            this.fragment = iInnerHybridFragment;
        }
    }

    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
    public void invoke(JSONObject params, CallContext context) {
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(context, "context");
        IInnerHybridFragment iInnerHybridFragment = this.fragment;
        AbstractC1432180nGP loadingFragment = null;
        if ((iInnerHybridFragment instanceof IInnerHybridFragment) && iInnerHybridFragment != null) {
            loadingFragment = iInnerHybridFragment.getLoadingFragment();
        }
        InterfaceC1422570n0u interfaceC1422570n0u = (InterfaceC1422570n0u) Annie.LJIIIZ(InterfaceC1422570n0u.class, "host");
        Context context2 = context.getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "context.context");
        interfaceC1422570n0u.LJL(context2, loadingFragment, new JSONObject(), new C1422610n0y(this));
    }
}
