package com.bytedance.android.livesdk.interactivity.medialink.dialog.presenter;

import X.AbstractC293620BWb;
import X.C17K5;
import X.InterfaceC918970Zue;
import Y.AConsumerS94S0100000_6;
import com.bytedance.android.live.network.LiveClient;
import com.bytedance.android.livesdk.interactivity.medialink.network.LinkCrossRoomApi;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS890S0100000_6;

/* loaded from: classes52.dex */
public final class MediaAnchorLinkUserListPresenter extends AbstractC293620BWb {
    public MediaAnchorLinkUserListPresenter(C17K5 c17k5) {
        super(c17k5);
    }

    @Override // X.AbstractC293620BWb
    public final void LIZJ(int i, boolean z) {
        ((InterfaceC918970Zue) ((LinkCrossRoomApi) LiveClient.get().getService(LinkCrossRoomApi.class)).rivalsList(i, false).as(this.LIZJ.uV())).LIZJ(new AConsumerS94S0100000_6((Function1) new ALambdaS890S0100000_6(this, 576), 339), new AConsumerS94S0100000_6((Function1) new ALambdaS890S0100000_6(this, 577), 339));
    }
}
