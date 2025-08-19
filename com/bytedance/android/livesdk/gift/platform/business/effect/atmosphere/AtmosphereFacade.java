package com.bytedance.android.livesdk.gift.platform.business.effect.atmosphere;

import X.AbstractC21113717d6;
import X.C07VH;
import X.InterfaceC289520BGh;
import com.bytedance.android.anya.BaseMVIViewModel;
import com.bytedance.android.anya.MVIState;
import com.bytedance.android.livesdk.gift.platform.core.scope.GiftScope;
import com.bytedance.android.scope.ScopeManager;
import java.util.Collection;
import kotlin.jvm.internal.AFLambdaS390S0000000_32;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public final class AtmosphereFacade extends AbstractC21113717d6 implements C07VH {
    public final GiftScope a;

    @Override // X.C07VH
    public final void onStart() {
    }

    @Override // X.C07VH
    public final void onStop() {
    }

    @Override // X.AbstractC21113717d6
    public final Collection<BaseMVIViewModel<?, ?>> LIZJ() {
        ScopeManager scopeManager = ScopeManager.LIZ;
        GiftScope giftScope = this.a;
        AFLambdaS390S0000000_32 aFLambdaS390S0000000_32 = AFLambdaS390S0000000_32.get$arr$(144);
        scopeManager.getClass();
        return (Collection) ScopeManager.LJI(giftScope, aFLambdaS390S0000000_32);
    }

    public AtmosphereFacade(GiftScope scope) {
        Intrinsics.checkNotNullParameter(scope, "scope");
        this.a = scope;
    }

    @Override // X.AbstractC21113717d6
    public final <STATE extends MVIState<?>, ACTION extends InterfaceC289520BGh> BaseMVIViewModel<STATE, ACTION> LIZLLL(Class<? extends BaseMVIViewModel<STATE, ACTION>> type) {
        Intrinsics.checkNotNullParameter(type, "type");
        ScopeManager scopeManager = ScopeManager.LIZ;
        GiftScope giftScope = this.a;
        scopeManager.getClass();
        return (BaseMVIViewModel) ScopeManager.LJFF(giftScope, type);
    }
}
