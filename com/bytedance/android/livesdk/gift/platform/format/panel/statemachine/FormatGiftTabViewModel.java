package com.bytedance.android.livesdk.gift.platform.format.panel.statemachine;

import X.AbstractC1648530stM;
import X.AbstractC1648580stR;
import X.C07VH;
import android.content.Context;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.live.core.utils.StateMachine;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v2.viewmodel.AbsGiftStateMachineViewModel;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v2.viewmodel.GiftStateMachineConfig;
import kotlin.jvm.internal.ALambdaS916S0100000_32;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public final class FormatGiftTabViewModel extends AbsGiftStateMachineViewModel implements C07VH {
    public final StateMachine<AbstractC1648530stM, GiftStateMachineConfig.Event, AbstractC1648580stR> e;

    @Override // X.C07VH
    public final void onStart() {
    }

    @Override // X.C07VH
    public final void onStop() {
        LIZ();
    }

    @Override // com.bytedance.android.livesdk.gift.platform.business.dialog.v2.viewmodel.AbsGiftStateMachineViewModel
    public final void LIZJ(GiftStateMachineConfig.Event event) {
        Intrinsics.checkNotNullParameter(event, "event");
        this.e.transition(event, null);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public FormatGiftTabViewModel(Context context) {
        super((LifecycleOwner) context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.e = GiftStateMachineConfig.LIZJ(new ALambdaS916S0100000_32(this, 435));
    }
}
