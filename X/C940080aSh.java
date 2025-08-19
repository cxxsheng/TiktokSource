package X;

import Y.AConsumerS109S0100000_22;
import Y.AConsumerS94S0100000_6;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.live.network.LiveClient;
import com.bytedance.android.livesdk.chatroom.api.RoomRetrofitApi;
import com.bytedance.android.livesdk.chatroom.model.ShareReportResult;
import com.bytedance.android.livesdk.utils.GenerateApiMap;
import com.bytedance.common.utility.collection.WeakHandler;
import io.reactivex.Observable;
import io.reactivex.disposables.Disposable;

/* renamed from: X.0aSh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C940080aSh implements InterfaceC940100aSj {
    public static final C940080aSh LIZ = new C940080aSh();

    public final void LIZIZ(long j, WeakHandler weakHandler) {
        Observable<C12M5<Object>> observableUnblockRoom = ((RoomRetrofitApi) LiveClient.get().getService(RoomRetrofitApi.class)).unblockRoom(j);
        C1637570sbg c1637570sbg = RxUtil.LIZ;
        observableUnblockRoom.compose(new C945080aal()).subscribe(RxUtil.LIZJ, new AConsumerS94S0100000_6(weakHandler, 405));
    }

    public final Disposable LIZ(InterfaceC940090aSi<C941030aUE<ShareReportResult>> interfaceC940090aSi, long j, int i, int i2, String str) {
        GenerateApiMap generateApiMap = new GenerateApiMap();
        generateApiMap.putIfNotNull("target_id", String.valueOf(i));
        generateApiMap.putIfNotNull("share_type", String.valueOf(i2));
        generateApiMap.putIfNotNull("common_label_list", String.valueOf(str));
        Observable<C941030aUE<ShareReportResult>> observableSendShare = ((RoomRetrofitApi) LiveClient.get().getService(RoomRetrofitApi.class)).sendShare(j, generateApiMap.getMap());
        C1637570sbg c1637570sbg = RxUtil.LIZ;
        return observableSendShare.compose(new C945080aal()).subscribe(new AConsumerS109S0100000_22(interfaceC940090aSi, 109), RxUtil.LIZIZ);
    }
}
