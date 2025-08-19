package com.bytedance.android.livesdk.chatroom.roommanage.manage.bantalk;

import X.C04QB;
import X.C1486070ofK;
import X.C1637570sbg;
import X.C1713006gX;
import X.C1IDS;
import X.C291930BPo;
import X.C941030aUE;
import X.C945080aal;
import X.InterfaceC1485280oe3;
import X.InterfaceC21239017xJ;
import Y.AConsumerS139S0100000_52;
import android.content.Context;
import com.bytedance.android.live.base.model.user.IUser;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.live.network.LiveClient;
import com.bytedance.android.livesdk.TTLiveSDKContext;
import com.bytedance.android.livesdk.chatroom.api.BanTalkApi;
import com.bytedance.android.livesdk.kickout.api.BannedApiV2;
import com.bytedance.android.livesdk.user.UserCenter;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import io.reactivex.Observable;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS524S0200000_52;
import kotlin.jvm.internal.ALambdaS927S0100000_43;
import kotlin.jvm.internal.ALambdaS936S0100000_52;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes49.dex */
public final class LiveRoomBanTalkPresenter implements InterfaceC21239017xJ {
    public final C1IDS LIZ;
    public final Room LIZIZ;
    public final BanTalkApi LIZJ;
    public final BannedApiV2 LIZLLL;
    public Disposable LJ;
    public final CompositeDisposable LJFF;
    public boolean LJI;
    public int LJII;
    public final int LJIIIIZZ;
    public boolean LJIIIZ;
    public int LJIIJ;
    public int LJIIJJI;

    @Override // X.InterfaceC21239017xJ
    public final int LIZ() {
        return 1;
    }

    @Override // X.InterfaceC21239017xJ
    public final boolean isLoading() {
        return this.LJI;
    }

    public final boolean LJ() {
        String ownerUserIdString;
        C04QB hostService;
        InterfaceC1485280oe3 interfaceC1485280oe3LJIIIIZZ;
        IUser currentUser;
        String idString;
        Room room = this.LIZIZ;
        if (room == null || (ownerUserIdString = room.getOwnerUserIdString()) == null || (hostService = TTLiveSDKContext.getHostService()) == null || (interfaceC1485280oe3LJIIIIZZ = ((C1486070ofK) hostService).LJIIIIZZ()) == null || (currentUser = interfaceC1485280oe3LJIIIIZZ.getCurrentUser()) == null || (idString = currentUser.getIdString()) == null) {
            return false;
        }
        return Intrinsics.areEqual(ownerUserIdString, idString);
    }

    public final void LIZLLL() {
        Room room = this.LIZIZ;
        if (room != null) {
            long id = room.getId();
            Disposable disposable = this.LJ;
            if (disposable != null) {
                disposable.dispose();
            }
            this.LIZ.setLoadingViewShow(true);
            Observable<C291930BPo> bannedTalkList2 = this.LIZLLL.getBannedTalkList2(id, this.LJIIIIZZ, this.LJII, ((C1486070ofK) TTLiveSDKContext.getHostService()).LJIIIIZZ().getCurrentUser().getSecUid());
            C1637570sbg c1637570sbg = RxUtil.LIZ;
            this.LJ = bannedTalkList2.compose(new C945080aal()).subscribe(new AConsumerS139S0100000_52((Function1) new ALambdaS936S0100000_52(this, 53), 10), new AConsumerS139S0100000_52((Function1) new ALambdaS936S0100000_52(this, 54), 10));
        }
    }

    @Override // X.InterfaceC21239017xJ
    public final void onLoadMore() {
        Room room = this.LIZIZ;
        if (room != null) {
            long id = room.getId();
            Disposable disposable = this.LJ;
            if (disposable != null) {
                disposable.dispose();
            }
            Observable<C291930BPo> bannedTalkList2 = this.LIZLLL.getBannedTalkList2(id, this.LJIIIIZZ, this.LJII, ((UserCenter) ((C1486070ofK) TTLiveSDKContext.getHostService()).LJIIIIZZ()).LIZ.getSecUid());
            C1637570sbg c1637570sbg = RxUtil.LIZ;
            this.LJ = bannedTalkList2.compose(new C945080aal()).subscribe(new AConsumerS139S0100000_52((Function1) new ALambdaS936S0100000_52(this, 55), 10), new AConsumerS139S0100000_52((Function1) new ALambdaS936S0100000_52(this, 56), 10));
        }
        this.LJI = true;
        this.LIZ.setLoadingMore(true);
    }

    public final void LIZIZ(User user, Function0<Unit> success) {
        Room room;
        Intrinsics.checkNotNullParameter(user, "user");
        Intrinsics.checkNotNullParameter(success, "success");
        if (!this.LJIIIZ && (room = this.LIZIZ) != null) {
            long id = room.getId();
            this.LJIIIZ = true;
            Observable<C941030aUE<Object>> observableSilence = this.LIZJ.silence(id, user.getIdStr(), user.getSecUid());
            C1637570sbg c1637570sbg = RxUtil.LIZ;
            this.LJFF.add(observableSilence.compose(new C945080aal()).subscribe(new AConsumerS139S0100000_52((Function1) new ALambdaS524S0200000_52(this, (LiveRoomBanTalkPresenter) success, (Function0<Unit>) 2), 10), new AConsumerS139S0100000_52((Function1) new ALambdaS927S0100000_43(this, 281), 10)));
        }
    }

    public final void LIZJ(User user, Function0<Unit> success) {
        Room room;
        Intrinsics.checkNotNullParameter(user, "user");
        Intrinsics.checkNotNullParameter(success, "success");
        if (!this.LJIIIZ && (room = this.LIZIZ) != null) {
            long id = room.getId();
            this.LJIIIZ = true;
            Observable<C941030aUE<Object>> observableUnsilence = this.LIZJ.unsilence(id, user.getIdStr(), user.getSecUid());
            C1637570sbg c1637570sbg = RxUtil.LIZ;
            this.LJFF.add(observableUnsilence.compose(new C945080aal()).subscribe(new AConsumerS139S0100000_52((Function1) new ALambdaS524S0200000_52(this, (LiveRoomBanTalkPresenter) success, (Function0<Unit>) 1), 10), new AConsumerS139S0100000_52((Function1) new ALambdaS927S0100000_43(this, 280), 10)));
        }
    }

    public LiveRoomBanTalkPresenter(C1IDS view, Room room, Context context) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(context, "context");
        this.LIZ = view;
        this.LIZIZ = room;
        C1713006gX.LIZLLL().getClass();
        this.LIZJ = (BanTalkApi) LiveClient.get().getService(BanTalkApi.class);
        C1713006gX.LIZLLL().getClass();
        this.LIZLLL = (BannedApiV2) LiveClient.get().getService(BannedApiV2.class);
        this.LJFF = new CompositeDisposable();
        this.LJIIIIZZ = 20;
    }
}
