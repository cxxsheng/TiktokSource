package X;

import Y.AConsumerS117S0100000_30;
import com.bytedance.android.live.broadcast.api.AnchorStateReportApi;
import com.bytedance.android.live.core.utils.rxutils.RxCompatKt;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.live.network.LiveClient;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.ies.sdk.widgets.DataCenter;
import io.reactivex.Observable;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS0S2001200_30;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0nk9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1450620nk9 {
    public static final /* synthetic */ int LIZ = 0;

    @JvmStatic
    public static final void LIZ(DataCenter dataCenter) {
        Room room = null;
        if (dataCenter != null) {
            room = (Room) dataCenter.get("data_room", (String) null);
        }
        LIZJ(room, 2);
    }

    @JvmStatic
    public static final void LIZJ(Room room, int i) {
        if (room != null) {
            long roomId = room.getRoomId();
            String ownerUserIdString = room.getOwnerUserIdString();
            Intrinsics.checkNotNullExpressionValue(ownerUserIdString, "getOwnerUserIdString(...)");
            LIZIZ(i, roomId, ownerUserIdString, String.valueOf(room.getStreamId()));
        }
    }

    @JvmStatic
    public static final void LIZIZ(int i, long j, String userId, String stream) {
        Intrinsics.checkNotNullParameter(userId, "userId");
        Intrinsics.checkNotNullParameter(stream, "stream");
        long jCurrentTimeMillis = System.currentTimeMillis();
        Observable<C12M5<C2453909ck>> observableReportEvent = ((AnchorStateReportApi) LiveClient.get().getService(AnchorStateReportApi.class)).reportEvent(j, userId, stream, jCurrentTimeMillis, i);
        Intrinsics.checkNotNullExpressionValue(observableReportEvent, "reportEvent(...)");
        C21080117Um c21080117UmLIZLLL = RxUtil.LIZLLL(2);
        Intrinsics.checkNotNullExpressionValue(c21080117UmLIZLLL, "rxRetryHelper(...)");
        RxCompatKt.LIZJ(observableReportEvent, c21080117UmLIZLLL).subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS0S2001200_30(j, userId, stream, jCurrentTimeMillis, i, 0), 162), new AConsumerS117S0100000_30((Function1) new ALambdaS0S2001200_30(j, userId, stream, jCurrentTimeMillis, i, 1), 162));
    }
}
