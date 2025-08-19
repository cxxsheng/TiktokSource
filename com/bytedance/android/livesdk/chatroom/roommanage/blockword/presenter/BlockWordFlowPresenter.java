package com.bytedance.android.livesdk.chatroom.roommanage.blockword.presenter;

import X.C1430760nE7;
import X.C1486070ofK;
import X.C1637570sbg;
import X.C1713006gX;
import X.C1IDP;
import X.C1IDQ;
import X.C359601Lb;
import X.C547801y5;
import X.C941030aUE;
import X.C945080aal;
import X.C958790aws;
import Y.AConsumerS139S0100000_52;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.live.network.LiveClient;
import com.bytedance.android.livesdk.TTLiveSDKContext;
import com.bytedance.android.livesdk.blockword.BlockWordApi;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import io.reactivex.Observable;
import io.reactivex.disposables.CompositeDisposable;
import java.util.HashMap;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS176S1100000_52;
import kotlin.jvm.internal.ALambdaS524S0200000_52;
import kotlin.jvm.internal.ALambdaS936S0100000_52;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes49.dex */
public final class BlockWordFlowPresenter {
    public final C1IDP LIZ;
    public final Room LIZIZ;
    public final BlockWordApi LIZJ;
    public final CompositeDisposable LIZLLL;
    public int LJ;
    public final HashMap<Integer, C958790aws> LJFF;

    public final void LIZJ() {
        String ownerUserIdString;
        Room room = this.LIZIZ;
        if (room != null && (ownerUserIdString = room.getOwnerUserIdString()) != null) {
            Observable<C1430760nE7<C547801y5, C1IDQ>> blockWord = this.LIZJ.getBlockWord(((C1486070ofK) TTLiveSDKContext.getHostService()).LJIIIIZZ().getSecUserId(ownerUserIdString), this.LIZIZ.getId());
            C1637570sbg c1637570sbg = RxUtil.LIZ;
            this.LIZLLL.add(blockWord.compose(new C945080aal()).subscribe(new AConsumerS139S0100000_52((Function1) new ALambdaS936S0100000_52(this, 51), 9), new AConsumerS139S0100000_52((Function1) new ALambdaS936S0100000_52(this, 52), 9)));
        }
    }

    public final void LIZ(String word) {
        String ownerUserIdString;
        Intrinsics.checkNotNullParameter(word, "word");
        Room room = this.LIZIZ;
        if (room != null && (ownerUserIdString = room.getOwnerUserIdString()) != null) {
            Observable<C941030aUE<C359601Lb>> observableAddBlockWord = this.LIZJ.addBlockWord(word, ((C1486070ofK) TTLiveSDKContext.getHostService()).LJIIIIZZ().getSecUserId(ownerUserIdString), this.LIZIZ.getId());
            C1637570sbg c1637570sbg = RxUtil.LIZ;
            this.LIZLLL.add(observableAddBlockWord.compose(new C945080aal()).subscribe(new AConsumerS139S0100000_52((Function1) new ALambdaS176S1100000_52(word, this, 5), 9), new AConsumerS139S0100000_52((Function1) new ALambdaS936S0100000_52(this, 49), 9)));
        }
    }

    public final void LIZIZ(C958790aws blockWord) {
        String ownerUserIdString;
        Intrinsics.checkNotNullParameter(blockWord, "blockWord");
        Room room = this.LIZIZ;
        if (room != null && (ownerUserIdString = room.getOwnerUserIdString()) != null) {
            Observable<C941030aUE<Object>> observableDeleteBlockWord = this.LIZJ.deleteBlockWord(blockWord.LIZIZ(), ((C1486070ofK) TTLiveSDKContext.getHostService()).LJIIIIZZ().getSecUserId(ownerUserIdString), this.LIZIZ.getId());
            C1637570sbg c1637570sbg = RxUtil.LIZ;
            this.LIZLLL.add(observableDeleteBlockWord.compose(new C945080aal()).subscribe(new AConsumerS139S0100000_52((Function1) new ALambdaS524S0200000_52(this, blockWord, 0), 9), new AConsumerS139S0100000_52((Function1) new ALambdaS936S0100000_52(this, 50), 9)));
        }
    }

    public BlockWordFlowPresenter(C1IDP view, Room room) {
        Intrinsics.checkNotNullParameter(view, "view");
        this.LIZ = view;
        this.LIZIZ = room;
        C1713006gX.LIZLLL().getClass();
        Object service = LiveClient.get().getService(BlockWordApi.class);
        Intrinsics.checkNotNullExpressionValue(service, "getService(...)");
        this.LIZJ = (BlockWordApi) service;
        this.LIZLLL = new CompositeDisposable();
        this.LJ = 10;
        this.LJFF = new HashMap<>();
    }
}
