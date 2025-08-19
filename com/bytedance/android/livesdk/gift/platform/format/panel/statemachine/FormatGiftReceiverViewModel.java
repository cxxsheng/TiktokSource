package com.bytedance.android.livesdk.gift.platform.format.panel.statemachine;

import X.AbstractC1648540stN;
import X.AbstractC1648580stR;
import X.C07VH;
import android.content.Context;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.live.core.utils.StateMachine;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v2.viewmodel.AbsGiftStateMachineViewModel;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v2.viewmodel.GiftStateMachineConfig;
import com.bytedance.android.livesdk.gift.platform.format.panel.statemachine.helper.GiftReceiverStateHelperKt;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.ss.ugc.live.sdk.message.data.IMessage;
import com.ss.ugc.live.sdk.message.interfaces.IMessageManager;
import com.ss.ugc.live.sdk.message.interfaces.OnMessageListener;
import kotlin.jvm.internal.ALambdaS916S0100000_32;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public final class FormatGiftReceiverViewModel extends AbsGiftStateMachineViewModel implements OnMessageListener, C07VH {
    public final IMessageManager e;
    public final StateMachine<AbstractC1648540stN, GiftStateMachineConfig.Event, AbstractC1648580stR> f;

    @Override // com.ss.ugc.live.sdk.message.interfaces.OnMessageListener
    public final void onMessage(IMessage iMessage) {
    }

    @Override // X.C07VH
    public final void onStart() {
    }

    @Override // X.C07VH
    public final void onStop() {
        LIZ();
    }

    @Override // com.bytedance.android.livesdk.gift.platform.business.dialog.v2.viewmodel.AbsGiftStateMachineViewModel
    public final void LIZ() {
        super.LIZ();
        IMessageManager iMessageManager = this.e;
        if (iMessageManager != null) {
            Intrinsics.checkNotNull(this, "null cannot be cast to non-null type com.ss.ugc.live.sdk.message.interfaces.OnMessageListener");
            iMessageManager.removeMessageListener(this);
        }
    }

    @Override // com.bytedance.android.livesdk.gift.platform.business.dialog.v2.viewmodel.AbsGiftStateMachineViewModel
    public final void LIZJ(GiftStateMachineConfig.Event event) {
        Intrinsics.checkNotNullParameter(event, "event");
        this.f.transition(event, null);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public FormatGiftReceiverViewModel(Context context, DataCenter dataCenter) {
        super((LifecycleOwner) context);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        this.e = (IMessageManager) dataCenter.get("data_message_manager");
        this.f = GiftReceiverStateHelperKt.LIZ(new ALambdaS916S0100000_32(this, 434));
    }
}
