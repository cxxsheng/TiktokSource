package com.bytedance.android.live.profit.fansclub.widget.entrance.facade;

import X.AbstractC21113717d6;
import X.C07VH;
import X.InterfaceC289520BGh;
import com.bytedance.android.anya.BaseMVIViewModel;
import com.bytedance.android.anya.MVIState;
import com.bytedance.android.live.profit.fansclub.widget.entrance.scope.EntranceScope;
import com.bytedance.android.scope.ScopeManager;
import java.util.Collection;
import kotlin.jvm.internal.AFLambdaS390S0000000_32;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public final class EntranceMVIFacade extends AbstractC21113717d6 implements C07VH {
    public final EntranceScope a;

    @Override // X.C07VH
    public final void onStart() {
    }

    @Override // X.C07VH
    public final void onStop() {
    }

    @Override // X.AbstractC21113717d6
    public final Collection<BaseMVIViewModel<?, ?>> LIZJ() {
        ScopeManager scopeManager = ScopeManager.LIZ;
        EntranceScope entranceScope = this.a;
        AFLambdaS390S0000000_32 aFLambdaS390S0000000_32 = AFLambdaS390S0000000_32.get$arr$(30);
        scopeManager.getClass();
        return (Collection) ScopeManager.LJI(entranceScope, aFLambdaS390S0000000_32);
    }

    public EntranceMVIFacade(EntranceScope scope) {
        Intrinsics.checkNotNullParameter(scope, "scope");
        this.a = scope;
    }

    @Override // X.AbstractC21113717d6
    public final <STATE extends MVIState<?>, ACTION extends InterfaceC289520BGh> BaseMVIViewModel<STATE, ACTION> LIZLLL(Class<? extends BaseMVIViewModel<STATE, ACTION>> type) {
        Intrinsics.checkNotNullParameter(type, "type");
        ScopeManager scopeManager = ScopeManager.LIZ;
        EntranceScope entranceScope = this.a;
        scopeManager.getClass();
        return (BaseMVIViewModel) ScopeManager.LJFF(entranceScope, type);
    }
}
