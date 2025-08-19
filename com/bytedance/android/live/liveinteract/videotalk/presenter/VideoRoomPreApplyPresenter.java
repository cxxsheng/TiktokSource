package com.bytedance.android.live.liveinteract.videotalk.presenter;

import X.C0BYW;
import X.C0BYX;
import X.InterfaceC1419010mvA;
import X.InterfaceC918970Zue;
import Y.AConsumerS94S0100000_6;
import com.bytedance.android.live.api.KtExtFunsKt;
import com.bytedance.android.live.liveinteract.linkpanel.api.LinkAnchorApi;
import com.bytedance.android.live.liveinteract.plantform.api.LinkApi;
import com.bytedance.android.live.network.LiveClient;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS10S1100100_6;
import kotlin.jvm.internal.ALambdaS890S0100000_6;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes52.dex */
public final class VideoRoomPreApplyPresenter extends C0BYW {
    public final IRoom LIZJ;
    public boolean LIZLLL;

    @Override // X.C0BYW
    public final void LIZLLL(String uidString) {
        Intrinsics.checkNotNullParameter(uidString, "uidString");
        IRoom iRoom = this.LIZJ;
        if (iRoom != null) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            ((InterfaceC918970Zue) ((LinkAnchorApi) LiveClient.get().getService(LinkAnchorApi.class)).permitPreApply(iRoom.getId(), KtExtFunsKt.parseLong(uidString), uidString).as(LIZJ())).LIZJ(new AConsumerS94S0100000_6((Function1) new ALambdaS10S1100100_6(this, uidString, jCurrentTimeMillis, 22), 191), new AConsumerS94S0100000_6((Function1) new ALambdaS10S1100100_6(this, uidString, jCurrentTimeMillis, 23), 191));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VideoRoomPreApplyPresenter(IRoom iRoom, C0BYX itemView) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        this.LIZJ = iRoom;
        this.LIZLLL = true;
    }

    @Override // X.C0BYW
    public final void LJ(int i, String cursor, boolean z) {
        IRoom iRoom;
        Intrinsics.checkNotNullParameter(cursor, "cursor");
        if ((this.LIZLLL || z) && (iRoom = this.LIZJ) != null) {
            ((InterfaceC1419010mvA) ((LinkApi) LiveClient.get().getService(LinkApi.class)).getPrepareApplyList(iRoom.getId(), cursor, i).as(LIZJ())).LIZJ(new AConsumerS94S0100000_6((Function1) new ALambdaS890S0100000_6(this, 395), 191), new AConsumerS94S0100000_6((Function1) new ALambdaS890S0100000_6(this, 396), 191));
        }
    }
}
