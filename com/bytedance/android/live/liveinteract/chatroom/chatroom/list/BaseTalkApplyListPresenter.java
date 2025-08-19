package com.bytedance.android.live.liveinteract.chatroom.chatroom.list;

import X.C0BV5;
import X.C0BYG;
import X.C0Q6W;
import X.InterfaceC1419010mvA;
import Y.AConsumerS94S0100000_6;
import com.bytedance.android.live.api.KtExtFunsKt;
import com.bytedance.android.live.liveinteract.linkpanel.api.LinkAnchorApi;
import com.bytedance.android.live.liveinteract.plantform.model.WaitingListSource;
import com.bytedance.android.live.network.LiveClient;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import kotlin.Pair;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS0S1120000_6;
import kotlin.jvm.internal.ALambdaS0S1120100_6;
import kotlin.jvm.internal.ALambdaS23S0200100_6;
import kotlin.jvm.internal.ALambdaS479S0200000_6;
import kotlin.jvm.internal.ALambdaS890S0100000_6;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes52.dex */
public abstract class BaseTalkApplyListPresenter extends C0BV5 {
    public final IRoom LIZJ;
    public long LIZLLL;
    public boolean LJ;
    public boolean LJFF;
    public final String LJI;
    public Pair<Integer, Integer> LJII;

    @Override // X.C0BV5
    public final Pair<Integer, Integer> LJI() {
        return this.LJII;
    }

    @Override // X.C0BV5
    public final void LJII() {
        IRoom iRoom = this.LIZJ;
        if (iRoom != null) {
            ((InterfaceC1419010mvA) ((LinkAnchorApi) LiveClient.get().getService(LinkAnchorApi.class)).sendLinkCall(iRoom.getId()).as(LIZJ())).LIZJ(new AConsumerS94S0100000_6((Function1) new ALambdaS890S0100000_6(this, 88), 41), new AConsumerS94S0100000_6((Function1) new ALambdaS890S0100000_6(this, 89), 41));
        }
    }

    @Override // X.C0BV5
    public final void LIZLLL(long j) {
        ((InterfaceC1419010mvA) ((LinkAnchorApi) LiveClient.get().getService(LinkAnchorApi.class)).closePaidLinkGuide(j).as(LIZJ())).LIZJ(new AConsumerS94S0100000_6((Function1) new ALambdaS890S0100000_6(this, 86), 41), new AConsumerS94S0100000_6((Function1) new ALambdaS890S0100000_6(this, 87), 41));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BaseTalkApplyListPresenter(IRoom iRoom, C0BYG view) {
        super(view);
        Intrinsics.checkNotNullParameter(view, "view");
        this.LIZJ = iRoom;
        this.LJ = true;
        this.LJI = "BaseTalkApplyListPresenter";
        this.LJII = new Pair<>(0, 0);
    }

    @Override // X.C0BV5
    public final void LJ(String reqSource, int i, boolean z, boolean z2, String cursor, long j) {
        Intrinsics.checkNotNullParameter(reqSource, "reqSource");
        Intrinsics.checkNotNullParameter(cursor, "cursor");
        if (z) {
            this.LJ = true;
        } else {
            ((C0BYG) this.LIZIZ).vV(this.LJ);
        }
        if (z2) {
            this.LJFF = false;
        }
        if (this.LJ && !this.LJFF) {
            this.LJFF = true;
            IRoom iRoom = this.LIZJ;
            if (iRoom != null) {
                if (!C0Q6W.LJIIL() && !C0Q6W.LJIIZILJ()) {
                    ((InterfaceC1419010mvA) ((LinkAnchorApi) LiveClient.get().getService(LinkAnchorApi.class)).getPageList(iRoom.getId(), KtExtFunsKt.parseLong(iRoom.getAnchorId()), iRoom.getAnchorId(), 1, 0, j, true, "", this.LIZLLL, cursor, reqSource).as(LIZJ())).LIZJ(new AConsumerS94S0100000_6((Function1) new ALambdaS0S1120000_6(this, z, reqSource, z2, 0), 41), new AConsumerS94S0100000_6((Function1) new ALambdaS479S0200000_6(this, iRoom, 20), 41));
                } else {
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    ((InterfaceC1419010mvA) ((LinkAnchorApi) LiveClient.get().getService(LinkAnchorApi.class)).getLinkWaitingList(iRoom.getId(), j, cursor, i, WaitingListSource.ANCHOR_PANEL.ordinal()).as(LIZJ())).LIZJ(new AConsumerS94S0100000_6((Function1) new ALambdaS0S1120100_6(jCurrentTimeMillis, this, z, reqSource, z2, 0), 41), new AConsumerS94S0100000_6((Function1) new ALambdaS23S0200100_6(this, jCurrentTimeMillis, iRoom, 0), 41));
                }
            }
        }
    }
}
