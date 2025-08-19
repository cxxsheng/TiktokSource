package com.bytedance.android.livesdk.gift.vs.panel.statemachine;

import X.AbstractC1648530stM;
import X.AbstractC1648580stR;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.live.core.utils.StateMachine;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v2.viewmodel.AbsGiftStateMachineViewModel;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v2.viewmodel.GiftStateMachineConfig;
import kotlin.jvm.internal.ALambdaS916S0100000_32;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public final class GiftTabViewModelNew extends AbsGiftStateMachineViewModel {
    public final StateMachine<AbstractC1648530stM, GiftStateMachineConfig.Event, AbstractC1648580stR> e;

    @Override // com.bytedance.android.livesdk.gift.platform.business.dialog.v2.viewmodel.AbsGiftStateMachineViewModel
    public final void LIZJ(GiftStateMachineConfig.Event event) {
        Intrinsics.checkNotNullParameter(event, "event");
        this.e.transition(event, null);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GiftTabViewModelNew(LifecycleOwner owner) {
        super(owner);
        Intrinsics.checkNotNullParameter(owner, "owner");
        this.e = GiftStateMachineConfig.LIZJ(new ALambdaS916S0100000_32(this, 448));
    }
}
