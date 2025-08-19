package com.bytedance.android.livesdk.chatroom.roommanage.manage.banuser;

import X.C04QB;
import X.C1486070ofK;
import X.C1637570sbg;
import X.C1713006gX;
import X.C1EOK;
import X.C1IDT;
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
public final class LiveRoomBanUserPresenter implements InterfaceC21239017xJ {
    public final C1IDT LIZ;
    public final Room LIZIZ;
    public boolean LIZJ;
    public int LIZLLL;
    public final int LJ;
    public boolean LJFF;
    public int LJI;
    public int LJII;
    public final BannedApiV2 LJIIIIZZ;
    public Disposable LJIIIZ;
    public final CompositeDisposable LJIIJ;

    @Override // X.InterfaceC21239017xJ
    public final int LIZ() {
        return 3;
    }

    @Override // X.InterfaceC21239017xJ
    public final boolean isLoading() {
        return this.LIZJ;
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
            Disposable disposable = this.LJIIIZ;
            if (disposable != null) {
                disposable.dispose();
            }
            this.LIZ.setLoadingViewShow(true);
            Observable<C1EOK> kickedOutList = this.LJIIIIZZ.getKickedOutList(id, this.LJ, this.LIZLLL, ((C1486070ofK) TTLiveSDKContext.getHostService()).LJIIIIZZ().getCurrentUser().getSecUid());
            C1637570sbg c1637570sbg = RxUtil.LIZ;
            this.LJIIIZ = kickedOutList.compose(new C945080aal()).subscribe(new AConsumerS139S0100000_52((Function1) new ALambdaS936S0100000_52(this, 57), 11), new AConsumerS139S0100000_52((Function1) new ALambdaS936S0100000_52(this, 58), 11));
        }
    }

    @Override // X.InterfaceC21239017xJ
    public final void onLoadMore() {
        Room room = this.LIZIZ;
        if (room != null) {
            long id = room.getId();
            Disposable disposable = this.LJIIIZ;
            if (disposable != null) {
                disposable.dispose();
            }
            Observable<C1EOK> kickedOutList = this.LJIIIIZZ.getKickedOutList(id, this.LJ, this.LIZLLL, ((UserCenter) ((C1486070ofK) TTLiveSDKContext.getHostService()).LJIIIIZZ()).LIZ.getSecUid());
            C1637570sbg c1637570sbg = RxUtil.LIZ;
            this.LJIIIZ = kickedOutList.compose(new C945080aal()).subscribe(new AConsumerS139S0100000_52((Function1) new ALambdaS936S0100000_52(this, 59), 11), new AConsumerS139S0100000_52((Function1) new ALambdaS936S0100000_52(this, 60), 11));
        }
        this.LIZJ = true;
        this.LIZ.setLoadingMore(true);
    }

    public final void LIZIZ(User user, Function0<Unit> success) {
        Room room;
        Intrinsics.checkNotNullParameter(user, "user");
        Intrinsics.checkNotNullParameter(success, "success");
        if (!this.LJFF && (room = this.LIZIZ) != null) {
            long id = room.getId();
            this.LJFF = true;
            BannedApiV2 bannedApiV2 = this.LJIIIIZZ;
            String idStr = user.getIdStr();
            Intrinsics.checkNotNullExpressionValue(idStr, "getIdStr(...)");
            Observable<C941030aUE<Void>> observableKickOut = bannedApiV2.kickOut(id, idStr, user.getSecUid());
            C1637570sbg c1637570sbg = RxUtil.LIZ;
            this.LJIIJ.add(observableKickOut.compose(new C945080aal()).subscribe(new AConsumerS139S0100000_52((Function1) new ALambdaS524S0200000_52(this, (LiveRoomBanUserPresenter) success, (Function0<Unit>) 4), 11), new AConsumerS139S0100000_52((Function1) new ALambdaS927S0100000_43(this, 284), 11)));
        }
    }

    public final void LIZJ(User user, Function0<Unit> success) {
        Room room;
        Intrinsics.checkNotNullParameter(user, "user");
        Intrinsics.checkNotNullParameter(success, "success");
        if (!this.LJFF && (room = this.LIZIZ) != null) {
            long id = room.getId();
            this.LJFF = true;
            BannedApiV2 bannedApiV2 = this.LJIIIIZZ;
            String idStr = user.getIdStr();
            Intrinsics.checkNotNullExpressionValue(idStr, "getIdStr(...)");
            Observable<C941030aUE<Void>> observableUnKickOut = bannedApiV2.unKickOut(id, idStr, user.getSecUid());
            C1637570sbg c1637570sbg = RxUtil.LIZ;
            this.LJIIJ.add(observableUnKickOut.compose(new C945080aal()).subscribe(new AConsumerS139S0100000_52((Function1) new ALambdaS524S0200000_52(this, (LiveRoomBanUserPresenter) success, (Function0<Unit>) 3), 11), new AConsumerS139S0100000_52((Function1) new ALambdaS927S0100000_43(this, 283), 11)));
        }
    }

    public LiveRoomBanUserPresenter(C1IDT view, Room room, Context context) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(context, "context");
        this.LIZ = view;
        this.LIZIZ = room;
        this.LJ = 20;
        C1713006gX.LIZLLL().getClass();
        this.LJIIIIZZ = (BannedApiV2) LiveClient.get().getService(BannedApiV2.class);
        this.LJIIJ = new CompositeDisposable();
    }
}
