package com.bytedance.android.horizon.presenter.playcontrol;

import X.InterfaceC1660580tCn;
import com.bytedance.android.horizon.base.model.HorizonModel;
import com.bytedance.android.horizon.base.model.HorizonParams;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class DefaultPlayControllerRegistry implements IBizPlayControllerRegistry {
    public static volatile DefaultPlayControllerRegistry LIZIZ;

    public static DefaultPlayControllerRegistry LIZJ() {
        if (LIZIZ == null) {
            synchronized (DefaultPlayControllerRegistry.class) {
                if (LIZIZ == null) {
                    LIZIZ = new DefaultPlayControllerRegistry();
                }
            }
        }
        return LIZIZ;
    }

    @Override // com.bytedance.android.horizon.presenter.playcontrol.IBizPlayControllerRegistry
    public final boolean LIZ(HorizonParams params, HorizonModel horizonModel) {
        Intrinsics.checkNotNullParameter(params, "params");
        return true;
    }

    @Override // com.bytedance.android.horizon.presenter.playcontrol.IBizPlayControllerRegistry
    public final String getId() {
        return "DefaultPlayControllerRegistry";
    }

    @Override // com.bytedance.android.horizon.presenter.playcontrol.IBizPlayControllerRegistry
    public final int getPriority() {
        return 0;
    }

    @Override // com.bytedance.android.horizon.presenter.playcontrol.IBizPlayControllerRegistry
    public final InterfaceC1660580tCn LIZIZ(HorizonParams params) {
        Intrinsics.checkNotNullParameter(params, "params");
        return new DefaultPlayController(params);
    }
}
