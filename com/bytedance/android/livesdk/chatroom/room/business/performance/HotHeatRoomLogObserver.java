package com.bytedance.android.livesdk.chatroom.room.business.performance;

import Y.AConsumerS90S0100000_2;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.event.SendCommentResult;
import com.bytedance.android.livesdk.room.api.IRoomLifecycleObserver;
import com.bytedance.android.livesdk.room.data.EndReason;
import com.bytedance.android.livesdk.room.data.EnterExtra;
import com.bytedance.android.livesdk.room.data.RoomError;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.performance.IHotRoomLogCollectService;
import io.reactivex.disposables.Disposable;
import java.util.Map;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS354S0000000_2;
import kotlin.jvm.internal.ALambdaS906S0100000_22;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes23.dex */
public final class HotHeatRoomLogObserver implements IRoomLifecycleObserver {
    public Disposable a;

    @Override // com.bytedance.android.livesdk.room.api.IRoomLifecycleObserver, com.bytedance.android.logsdk.collect.data.IEnvData
    public final Map<String, Object> getEnvData() {
        return null;
    }

    @Override // com.bytedance.android.livesdk.room.api.IRoomLifecycleObserver, com.bytedance.android.logsdk.collect.data.ITrackData
    public final Map<String, Object> getPropertyParams() {
        return null;
    }

    @Override // com.bytedance.android.livesdk.room.api.IRoomLifecycleObserver, com.bytedance.android.logsdk.collect.data.ITrackData
    public final String getSpm() {
        return null;
    }

    @Override // com.bytedance.android.livesdk.room.api.IRoomLifecycleObserver, com.bytedance.android.logsdk.collect.data.ITrackData
    public final boolean isIgnored() {
        return false;
    }

    @Override // com.bytedance.android.livesdk.room.api.IRoomLifecycleObserver
    public final void onOrientationChangeV2(int i) {
    }

    @Override // com.bytedance.android.livesdk.room.api.IRoomLifecycleObserver
    public final void onRoomBackgroundV2() {
    }

    @Override // com.bytedance.android.livesdk.room.api.IRoomLifecycleObserver
    public final void onRoomPrepareV2() {
    }

    @Override // com.bytedance.android.livesdk.room.api.IRoomLifecycleObserver
    public final String businessTypeV2() {
        return IRoomLifecycleObserver.DefaultImpls.businessTypeV2(this);
    }

    @Override // com.bytedance.android.livesdk.room.api.IRoomLifecycleObserver
    public final void onRoomPreloadV2(Room room) {
        Intrinsics.checkNotNullParameter(room, "room");
    }

    @Override // com.bytedance.android.livesdk.room.api.IRoomLifecycleObserver
    public final void onRoomEnterV2(Room room, EnterExtra enterExtra) {
        String nickName;
        Intrinsics.checkNotNullParameter(room, "room");
        Intrinsics.checkNotNullParameter(enterExtra, "enterExtra");
        IHotRoomLogCollectService iHotRoomLogCollectService = (IHotRoomLogCollectService) ServiceManager.getService(IHotRoomLogCollectService.class);
        if (iHotRoomLogCollectService != null) {
            String strValueOf = String.valueOf(room.getRoomId());
            String title = room.getTitle();
            String str = "";
            if (title == null) {
                title = "";
            }
            String anchorId = room.getAnchorId();
            anchorId.toString();
            User owner = room.getOwner();
            if (owner != null && (nickName = owner.getNickName()) != null) {
                str = nickName;
            }
            iHotRoomLogCollectService.enterRoom(strValueOf, title, anchorId, str);
        }
        this.a = RxBus.LIZJ().LIZIZ(SendCommentResult.class).subscribe(new AConsumerS90S0100000_2((Function1) new ALambdaS906S0100000_22(room, 175), 50), new AConsumerS90S0100000_2((Function1) AFLambdaS354S0000000_2.get$arr$(48), 50));
    }

    @Override // com.bytedance.android.livesdk.room.api.IRoomLifecycleObserver
    public final void onRoomExitV2(long j, String userId, boolean z, Room room, RoomError error, EndReason reason) {
        Intrinsics.checkNotNullParameter(userId, "userId");
        Intrinsics.checkNotNullParameter(error, "error");
        Intrinsics.checkNotNullParameter(reason, "reason");
        IHotRoomLogCollectService iHotRoomLogCollectService = (IHotRoomLogCollectService) ServiceManager.getService(IHotRoomLogCollectService.class);
        if (iHotRoomLogCollectService != null) {
            iHotRoomLogCollectService.exitRoom(String.valueOf(j), reason.toString());
        }
        Disposable disposable = this.a;
        if (disposable != null) {
            disposable.dispose();
        }
    }
}
