package com.bytedance.android.annie.api.bridge;

import android.content.Intent;
import com.bytedance.android.annie.api.container.HybridFragment;
import com.bytedance.ies.web.jsbridge2.BaseStatefulMethod;

/* loaded from: classes25.dex */
public abstract class FragmentStateFulProvider<T extends BaseStatefulMethod<?, ?>> implements BaseStatefulMethod.Provider, HybridFragment.ILifeCycleListener {
    public T mRealMethod;

    public abstract void onActivityResult(int i, int i2, Intent intent);

    public abstract BaseStatefulMethod<?, ?> provideRealMethod();

    public final T getMRealMethod() {
        return this.mRealMethod;
    }

    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
    public BaseStatefulMethod<?, ?> provideMethod() {
        T t2;
        BaseStatefulMethod<?, ?> baseStatefulMethodProvideRealMethod = provideRealMethod();
        if (baseStatefulMethodProvideRealMethod instanceof BaseStatefulMethod) {
            t2 = (T) baseStatefulMethodProvideRealMethod;
        } else {
            t2 = null;
        }
        this.mRealMethod = t2;
        return baseStatefulMethodProvideRealMethod;
    }

    public final void setMRealMethod(T t2) {
        this.mRealMethod = t2;
    }
}
