package com.bytedance.android.live.broadcast.bgbroadcast.game.floatwindow.observer;

import X.AbstractC1452790nne;
import X.C04YG;
import X.C12M5;
import X.C1457080nuZ;
import X.InterfaceC1162204Zt;
import X.InterfaceC1591810rPs;
import Y.AConsumerS117S0100000_30;
import android.content.Context;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.android.live.broadcast.bgbroadcast.game.window.model.AnchorGamePromoteApi;
import com.bytedance.android.live.broadcast.bgbroadcast.game.window.model.AnchorPromotionGamesData;
import com.bytedance.android.live.broadcast.utils.LiveBroadcastBaseClient;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.IRoomContextService;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.memoryx.StringBuilderCache;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Predicate;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS354S0000000_2;
import kotlin.jvm.internal.AFLambdaS357S0000000_5;
import kotlin.jvm.internal.AFLambdaS383S0000000_25;
import kotlin.jvm.internal.ALambdaS914S0100000_30;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes25.dex */
public final class TeamApplyObserver extends AbstractC1452790nne {
    public final Context b;
    public final C1457080nuZ c;
    public int d;
    public int e;

    @Override // X.AbstractC1452790nne
    public final void LIZ() {
        this.a.clear();
    }

    @Override // X.AbstractC1452790nne
    public final void LIZJ() {
        Observable<C12M5<AnchorPromotionGamesData>> observableObserveOn;
        Disposable disposableSubscribe;
        InterfaceC1591810rPs roomDataContext;
        Room currentRoom;
        InterfaceC1162204Zt interfaceC1162204Zt;
        Observable observableOnValueChanged;
        Observable observableObserveOn2;
        Disposable disposableSubscribe2;
        InterfaceC1162204Zt<String> interfaceC1162204ZtAo1;
        Observable<String> observableOnValueChanged2;
        Observable<String> observableObserveOn3;
        Disposable disposableSubscribe3;
        this.d = 0;
        this.e = 0;
        C04YG c04yg = RoomContext.R9;
        Long lValueOf = null;
        RoomContext roomContextLIZLLL = C04YG.LIZLLL(c04yg, null, 0L, 3);
        if (roomContextLIZLLL != null && (interfaceC1162204ZtAo1 = roomContextLIZLLL.Ao1()) != null && (observableOnValueChanged2 = interfaceC1162204ZtAo1.onValueChanged()) != null && (observableObserveOn3 = observableOnValueChanged2.observeOn(AndroidSchedulers.mainThread())) != null) {
            final AFLambdaS354S0000000_2 aFLambdaS354S0000000_2 = AFLambdaS354S0000000_2.get$arr$(2);
            Observable<String> observableFilter = observableObserveOn3.filter(new Predicate(aFLambdaS354S0000000_2) { // from class: X.0nuB
                public final /* synthetic */ Function1 a;

                {
                    Intrinsics.checkNotNullParameter(aFLambdaS354S0000000_2, "function");
                    this.a = aFLambdaS354S0000000_2;
                }

                @Override // io.reactivex.functions.Predicate
                public final /* synthetic */ boolean test(Object obj) {
                    return ((Boolean) this.a.invoke(obj)).booleanValue();
                }
            });
            if (observableFilter != null && (disposableSubscribe3 = observableFilter.subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS914S0100000_30(this, 43), 38))) != null) {
                RxUtilKt.LIZIZ(disposableSubscribe3, this.a);
            }
        }
        RoomContext roomContextLIZLLL2 = C04YG.LIZLLL(c04yg, null, 0L, 3);
        if (roomContextLIZLLL2 != null && (interfaceC1162204Zt = (InterfaceC1162204Zt) roomContextLIZLLL2.q9.LIZ(roomContextLIZLLL2, RoomContext.S9[39])) != null && (observableOnValueChanged = interfaceC1162204Zt.onValueChanged()) != null && (observableObserveOn2 = observableOnValueChanged.observeOn(AndroidSchedulers.mainThread())) != null) {
            final ALambdaS914S0100000_30 aLambdaS914S0100000_30 = new ALambdaS914S0100000_30(this, 44);
            Observable observableFilter2 = observableObserveOn2.filter(new Predicate(aLambdaS914S0100000_30) { // from class: X.0nuB
                public final /* synthetic */ Function1 a;

                {
                    Intrinsics.checkNotNullParameter(aLambdaS914S0100000_30, "function");
                    this.a = aLambdaS914S0100000_30;
                }

                @Override // io.reactivex.functions.Predicate
                public final /* synthetic */ boolean test(Object obj) {
                    return ((Boolean) this.a.invoke(obj)).booleanValue();
                }
            });
            if (observableFilter2 != null && (disposableSubscribe2 = observableFilter2.subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS914S0100000_30(this, 45), 38))) != null) {
                this.a.add(disposableSubscribe2);
            }
        }
        IRoomContextService iRoomContextService = (IRoomContextService) ServiceManager.getService(IRoomContextService.class);
        if (iRoomContextService != null && (roomDataContext = iRoomContextService.getRoomDataContext(null, 0L)) != null && (currentRoom = roomDataContext.getCurrentRoom()) != null) {
            lValueOf = Long.valueOf(currentRoom.getId());
        }
        String strValueOf = String.valueOf(lValueOf);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("roomId:");
        sb.append(strValueOf);
        ALogger.d("team_apply_tag", StringBuilderCache.release(sb));
        Observable<C12M5<AnchorPromotionGamesData>> promoteGameList = ((AnchorGamePromoteApi) LiveBroadcastBaseClient.LIZ(AnchorGamePromoteApi.class)).getPromoteGameList(strValueOf, 0);
        if (promoteGameList != null && (observableObserveOn = promoteGameList.observeOn(AndroidSchedulers.mainThread())) != null && (disposableSubscribe = observableObserveOn.subscribe(new AConsumerS117S0100000_30((Function1) AFLambdaS357S0000000_5.get$arr$(3), 38), new AConsumerS117S0100000_30((Function1) AFLambdaS383S0000000_25.get$arr$(29), 38))) != null) {
            RxUtilKt.LIZIZ(disposableSubscribe, this.a);
        }
    }

    public TeamApplyObserver(FragmentActivity context, C1457080nuZ dataContext) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(dataContext, "dataContext");
        this.b = context;
        this.c = dataContext;
    }
}
