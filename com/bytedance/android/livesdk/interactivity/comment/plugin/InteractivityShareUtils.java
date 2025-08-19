package com.bytedance.android.livesdk.interactivity.comment.plugin;

import X.C1428380nAH;
import X.C1577050r24;
import X.C1577060r25;
import X.C1637570sbg;
import X.C2582009xP;
import X.C941030aUE;
import X.C945080aal;
import X.InterfaceC1162204Zt;
import X.InterfaceC1591810rPs;
import Y.AConsumerS119S0100000_32;
import androidx.core.util.Consumer;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.IRoomContextService;
import com.bytedance.android.livesdk.interactivity.comment.share.api.InteractivityShareApi;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import io.reactivex.Observable;
import java.util.Map;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS40S0200100_32;
import kotlin.jvm.internal.ALambdaS886S0100000_2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public final class InteractivityShareUtils {
    @JvmStatic
    public static final void LIZ(C1428380nAH shareContent, Consumer<Boolean> consumer) {
        InterfaceC1591810rPs roomDataContext;
        InterfaceC1162204Zt<IRoom> room;
        IRoom value;
        Intrinsics.checkNotNullParameter(shareContent, "shareContent");
        IRoomContextService iRoomContextService = (IRoomContextService) ServiceManager.getService(IRoomContextService.class);
        if (iRoomContextService != null && (roomDataContext = iRoomContextService.getRoomDataContext(null, 0L)) != null && (room = roomDataContext.getRoom()) != null && (value = room.getValue()) != null) {
            long roomId = value.getRoomId();
            C1577050r24 c1577050r24 = new C1577050r24();
            c1577050r24.LIZ = roomId;
            c1577050r24.LIZIZ = shareContent.LIZIZ;
            c1577050r24.LIZJ = shareContent.LIZ;
            c1577050r24.LIZLLL = shareContent.LIZJ;
            c1577050r24.LJ = shareContent.LIZLLL;
            InteractivityShareApi.LIZ.getClass();
            InteractivityShareApi interactivityShareApiLIZ = C1577060r25.LIZ();
            Map<String, String> mapLIZ = c1577050r24.LIZ();
            Intrinsics.checkNotNullExpressionValue(mapLIZ, "toFieldMap(...)");
            Observable<C941030aUE<C2582009xP>> observableShareItem = interactivityShareApiLIZ.shareItem(mapLIZ);
            C1637570sbg c1637570sbg = RxUtil.LIZ;
            observableShareItem.compose(new C945080aal()).subscribe(new AConsumerS119S0100000_32((Function1) new ALambdaS40S0200100_32(shareContent, (C1428380nAH) consumer, (Consumer<Boolean>) roomId, 9L), 314), new AConsumerS119S0100000_32((Function1) new ALambdaS886S0100000_2(consumer, (Consumer<Boolean>) 132), 314));
        }
    }
}
