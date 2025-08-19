package X;

import Y.AConsumerS117S0100000_30;
import Y.AFunctionS463S0100000_30;
import com.bytedance.android.live.base.model.Extra;
import com.bytedance.android.live.core.monitor.LiveTracingMonitor;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.live.network.LiveClient;
import com.bytedance.android.livesdk.chatroom.record.anchor.IRoomAnchorApi;
import com.bytedance.android.livesdkapi.depend.model.broadcast.RoomClipStickerData;
import io.reactivex.Observable;
import io.reactivex.disposables.Disposable;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS131S1100000_5;
import kotlin.jvm.internal.ALambdaS87S1200000_5;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0nRV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1439060nRV {
    public static void LIZ(String str) {
        C944720aaB c944720aaB = new C944720aaB("ttlive_anchor_high_light_metadata_monitor", LiveTracingMonitor.EventModule.OPEN_LIVE);
        c944720aaB.LJIILIIL(0);
        c944720aaB.LJ("type", str);
        c944720aaB.LJFF = true;
        c944720aaB.LIZ().LIZ();
    }

    public final Disposable LIZIZ(String originFilePath, long j, long j2, long j3, Function2 callback) {
        Observable<R> map;
        Intrinsics.checkNotNullParameter(originFilePath, "originFilePath");
        Intrinsics.checkNotNullParameter(callback, "callback");
        IRoomAnchorApi iRoomAnchorApi = (IRoomAnchorApi) LiveClient.get().getService(IRoomAnchorApi.class);
        if (iRoomAnchorApi != null) {
            long j4 = 1000;
            Observable<C1430760nE7<RoomClipStickerData, Extra>> webcastRoomClipSticker = iRoomAnchorApi.getWebcastRoomClipSticker(j, j2 / j4, j3 / j4, "anchor_record");
            if (webcastRoomClipSticker != null && (map = webcastRoomClipSticker.map(new AFunctionS463S0100000_30((Function1) new ALambdaS131S1100000_5(this, originFilePath, 0), 42))) != 0) {
                C1637570sbg c1637570sbg = RxUtil.LIZ;
                Observable observableCompose = map.compose(new C945080aal());
                if (observableCompose != null) {
                    return observableCompose.subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS87S1200000_5(this, (C1439060nRV) callback, (Function2<? super String, ? super Boolean, Unit>) originFilePath, (String) 0), 470), new AConsumerS117S0100000_30((Function1) new ALambdaS87S1200000_5(this, (C1439060nRV) originFilePath, (String) callback, (Function2<? super String, ? super Boolean, Unit>) 1), 470));
                }
                return null;
            }
            return null;
        }
        return null;
    }
}
