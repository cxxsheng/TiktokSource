package com.bytedance.android.livesdk.interactivity.comment.share;

import X.C06GX;
import X.C1577050r24;
import X.C1577060r25;
import X.C1637570sbg;
import X.C2581609xL;
import X.C2582009xP;
import X.C2582309xS;
import X.C941030aUE;
import X.C945080aal;
import X.InterfaceC1162204Zt;
import X.InterfaceC1591810rPs;
import X.InterfaceC269330AaG;
import Y.AConsumerS119S0100000_32;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.IRoomContextService;
import com.bytedance.android.livesdk.interactivity.comment.share.api.InteractivityShareApi;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import io.reactivex.Observable;
import io.reactivex.disposables.CompositeDisposable;
import java.util.Map;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS354S0000000_2;
import kotlin.jvm.internal.ALambdaS58S0100100_32;
import kotlin.jvm.internal.ALambdaS889S0100000_5;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public final class InteractivitySharePresenter extends C06GX<InterfaceC269330AaG> {
    public final CompositeDisposable b = new CompositeDisposable();

    @Override // X.C06GX
    public final void detachView() {
        super.detachView();
        this.b.clear();
    }

    public final void LJJJJL() {
        InterfaceC1591810rPs roomDataContext;
        InterfaceC1162204Zt<IRoom> room;
        IRoom value;
        IRoomContextService iRoomContextService = (IRoomContextService) ServiceManager.getService(IRoomContextService.class);
        if (iRoomContextService != null && (roomDataContext = iRoomContextService.getRoomDataContext(null, 0L)) != null && (room = roomDataContext.getRoom()) != null && (value = room.getValue()) != null) {
            long roomId = value.getRoomId();
            InteractivityShareApi.LIZ.getClass();
            Observable<C941030aUE<C2581609xL>> itemShareList = C1577060r25.LIZ().getItemShareList(roomId);
            C1637570sbg c1637570sbg = RxUtil.LIZ;
            this.b.add(itemShareList.compose(new C945080aal()).subscribe(new AConsumerS119S0100000_32((Function1) new ALambdaS889S0100000_5(this, 115), 318), new AConsumerS119S0100000_32((Function1) new ALambdaS889S0100000_5(this, 116), 318)));
        }
    }

    public static void LJJJJLI(C2582309xS item) {
        InterfaceC1591810rPs roomDataContext;
        InterfaceC1162204Zt<IRoom> room;
        IRoom value;
        Intrinsics.checkNotNullParameter(item, "item");
        IRoomContextService iRoomContextService = (IRoomContextService) ServiceManager.getService(IRoomContextService.class);
        if (iRoomContextService != null && (roomDataContext = iRoomContextService.getRoomDataContext(null, 0L)) != null && (room = roomDataContext.getRoom()) != null && (value = room.getValue()) != null) {
            long roomId = value.getRoomId();
            C1577050r24 c1577050r24 = new C1577050r24();
            c1577050r24.LIZ = roomId;
            c1577050r24.LIZIZ = item.LJIIJJI;
            c1577050r24.LIZJ = item.LIZ;
            c1577050r24.LIZLLL = item.LJIIIZ;
            InteractivityShareApi.LIZ.getClass();
            InteractivityShareApi interactivityShareApiLIZ = C1577060r25.LIZ();
            Map<String, String> mapLIZ = c1577050r24.LIZ();
            Intrinsics.checkNotNullExpressionValue(mapLIZ, "toFieldMap(...)");
            Observable<C941030aUE<C2582009xP>> observableShareItem = interactivityShareApiLIZ.shareItem(mapLIZ);
            C1637570sbg c1637570sbg = RxUtil.LIZ;
            observableShareItem.compose(new C945080aal()).subscribe(new AConsumerS119S0100000_32((Function1) new ALambdaS58S0100100_32(item, roomId, 30), 318), new AConsumerS119S0100000_32((Function1) AFLambdaS354S0000000_2.get$arr$(67), 318));
        }
    }
}
