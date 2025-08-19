package com.bytedance.android.live.liveinteract.interact.audience.presenter;

import X.C0BZD;
import X.C0BZE;
import X.C0Q6W;
import X.InterfaceC1419010mvA;
import Y.AConsumerS94S0100000_6;
import com.bytedance.android.live.api.KtExtFunsKt;
import com.bytedance.android.live.liveinteract.linkpanel.api.LinkAnchorApi;
import com.bytedance.android.live.network.LiveClient;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS35S0100100_6;
import kotlin.jvm.internal.ALambdaS890S0100000_6;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes52.dex */
public final class InteractAudienceApplyPresenter extends C0BZD {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InteractAudienceApplyPresenter(C0BZE view) {
        super(view);
        Intrinsics.checkNotNullParameter(view, "view");
    }

    @Override // X.C0BZD
    public final void LIZLLL(long j, String anchorId) {
        Intrinsics.checkNotNullParameter(anchorId, "anchorId");
        if (C0Q6W.LJIIL()) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            ((InterfaceC1419010mvA) ((LinkAnchorApi) LiveClient.get().getService(LinkAnchorApi.class)).getLinkWaitingList(j, 50L, "").as(LIZJ())).LIZJ(new AConsumerS94S0100000_6((Function1) new ALambdaS35S0100100_6(jCurrentTimeMillis, this, 16), 83), new AConsumerS94S0100000_6((Function1) new ALambdaS35S0100100_6(jCurrentTimeMillis, this, 17), 83));
        } else {
            ((InterfaceC1419010mvA) ((LinkAnchorApi) LiveClient.get().getService(LinkAnchorApi.class)).getAllList(j, anchorId, KtExtFunsKt.parseLong(anchorId), 1, 0, false).as(LIZJ())).LIZJ(new AConsumerS94S0100000_6((Function1) new ALambdaS890S0100000_6(this, 143), 83), new AConsumerS94S0100000_6((Function1) new ALambdaS890S0100000_6(this, 144), 83));
        }
    }
}
