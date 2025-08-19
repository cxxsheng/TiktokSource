package com.bytedance.android.ec.adapter.impl.strategy;

import X.C912910Zks;
import X.InterfaceC912590ZkM;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import com.bytedance.android.ec.adapter.api.strategy.FeatureType;
import com.bytedance.android.ec.adapter.api.strategy.IStrategyService;
import com.bytedance.android.live.feature.api.IFeatureService;
import com.bytedance.android.live.utility.ServiceManager;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS320S0000000_22;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes16.dex */
public final class ECStrategyService implements IStrategyService {
    public static final Lazy<ECStrategyService> LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS320S0000000_22.get$arr$(129));

    @Override // com.bytedance.android.ec.adapter.api.strategy.IStrategyService
    public final <T> LiveData<T> getDecision(String faName, T t2) {
        Intrinsics.checkNotNullParameter(faName, "faName");
        com.bytedance.android.live.strategy.api.IStrategyService iStrategyService = (com.bytedance.android.live.strategy.api.IStrategyService) ServiceManager.getService(com.bytedance.android.live.strategy.api.IStrategyService.class);
        if (iStrategyService != null) {
            return iStrategyService.getFactor(faName, (String) t2, true, true);
        }
        return null;
    }

    @Override // com.bytedance.android.ec.adapter.api.strategy.IStrategyService
    public final <T> T getFeature(String name, T t2) {
        InterfaceC912590ZkM featureManager;
        T t3;
        Intrinsics.checkNotNullParameter(name, "name");
        IFeatureService iFeatureService = (IFeatureService) ServiceManager.getService(IFeatureService.class);
        if (iFeatureService != null && (featureManager = iFeatureService.getFeatureManager()) != null && (t3 = (T) featureManager.getFeature(name, t2)) != null) {
            return t3;
        }
        return t2;
    }

    @Override // com.bytedance.android.ec.adapter.api.strategy.IStrategyService
    public final <T> boolean putFeature(String name, T t2, FeatureType type) {
        InterfaceC912590ZkM featureManager;
        com.bytedance.android.live.feature.api.FeatureType featureType;
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(type, "type");
        IFeatureService iFeatureService = (IFeatureService) ServiceManager.getService(IFeatureService.class);
        if (iFeatureService == null || (featureManager = iFeatureService.getFeatureManager()) == null) {
            return false;
        }
        int i = C912910Zks.LIZ[type.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i == 4) {
                        featureType = com.bytedance.android.live.feature.api.FeatureType.DYNAMIC;
                    } else {
                        throw new NoWhenBranchMatchedException();
                    }
                } else {
                    featureType = com.bytedance.android.live.feature.api.FeatureType.DYNAMIC_MONITOR;
                }
            } else {
                featureType = com.bytedance.android.live.feature.api.FeatureType.MONITOR;
            }
        } else {
            featureType = com.bytedance.android.live.feature.api.FeatureType.STATIC;
        }
        if (!featureManager.LJIILL(name, t2, featureType)) {
            return false;
        }
        return true;
    }

    @Override // com.bytedance.android.ec.adapter.api.strategy.IStrategyService
    public final <T> void getDecision(String faName, T t2, Function1<? super T, Unit> success, Function0<Unit> function0) {
        LiveData<T> factor;
        T value;
        Intrinsics.checkNotNullParameter(faName, "faName");
        Intrinsics.checkNotNullParameter(success, "success");
        com.bytedance.android.live.strategy.api.IStrategyService iStrategyService = (com.bytedance.android.live.strategy.api.IStrategyService) ServiceManager.getService(com.bytedance.android.live.strategy.api.IStrategyService.class);
        if (iStrategyService != null && (factor = iStrategyService.getFactor(faName, (String) t2, true, true)) != null && (value = factor.getValue()) != null) {
            success.invoke(value);
        } else {
            if (function0 == null) {
                return;
            }
            function0.invoke();
        }
    }

    @Override // com.bytedance.android.ec.adapter.api.strategy.IStrategyService
    public final <T> void getDecision(String faName, LifecycleOwner owner, T t2, final Function1<? super T, Unit> success, Function0<Unit> function0) {
        LiveData<T> factor;
        Intrinsics.checkNotNullParameter(faName, "faName");
        Intrinsics.checkNotNullParameter(owner, "owner");
        Intrinsics.checkNotNullParameter(success, "success");
        com.bytedance.android.live.strategy.api.IStrategyService iStrategyService = (com.bytedance.android.live.strategy.api.IStrategyService) ServiceManager.getService(com.bytedance.android.live.strategy.api.IStrategyService.class);
        if (iStrategyService != null && (factor = iStrategyService.getFactor(faName, (String) t2, true, true)) != null) {
            factor.observe(owner, new Observer() { // from class: X.0225
                @Override // androidx.lifecycle.Observer
                public final void onChanged(T t3) {
                    success.invoke(t3);
                }
            });
        } else {
            if (function0 == null) {
                return;
            }
            function0.invoke();
        }
    }
}
