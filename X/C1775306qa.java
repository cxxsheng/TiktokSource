package X;

import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.uikit.base.LiveFlavorUtils;
import com.bytedance.android.livesdk.TTLiveSDKContext;
import com.bytedance.android.livesdk.chatroom.commerce.ECLiteLivePromotionManager;
import com.bytedance.android.livesdk.chatroom.room.RoomSession;
import com.bytedance.android.livesdk.room.api.IRoomLifecycleObserver;
import com.bytedance.android.livesdk.room.data.EndReason;
import com.bytedance.android.livesdk.room.data.EnterExtra;
import com.bytedance.android.livesdk.room.data.RoomError;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.service.IHostCommerceServiceLive;
import com.bytedance.ies.sdk.widgets.DataCenter;
import io.reactivex.disposables.Disposable;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.06qa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1775306qa implements IRoomLifecycleObserver {
    public final RoomSession a;

    @Override // com.bytedance.android.livesdk.room.api.IRoomLifecycleObserver
    public final String businessTypeV2() {
        return "RoomCommerceObserver";
    }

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
    public final void onRoomExitV2(long j, String userId, boolean z, Room room, RoomError error, EndReason reason) {
        Intrinsics.checkNotNullParameter(userId, "userId");
        Intrinsics.checkNotNullParameter(error, "error");
        Intrinsics.checkNotNullParameter(reason, "reason");
    }

    @Override // com.bytedance.android.livesdk.room.api.IRoomLifecycleObserver
    public final void onRoomPrepareV2() {
    }

    @Override // com.bytedance.android.livesdk.room.api.IRoomLifecycleObserver
    public final void onRoomPreloadV2(Room room) {
        Intrinsics.checkNotNullParameter(room, "room");
    }

    public C1775306qa(RoomSession roomSession) {
        Intrinsics.checkNotNullParameter(roomSession, "roomSession");
        this.a = roomSession;
    }

    @Override // com.bytedance.android.livesdk.room.api.IRoomLifecycleObserver
    public final void onRoomEnterV2(Room room, EnterExtra enterExtra) {
        boolean zBooleanValue;
        Boolean bool;
        Intrinsics.checkNotNullParameter(room, "room");
        Intrinsics.checkNotNullParameter(enterExtra, "enterExtra");
        RoomSession roomSession = this.a;
        if (LiveFlavorUtils.isDylite) {
            IHostCommerceServiceLive iHostCommerceServiceLiveLIZJ = ((C1486070ofK) TTLiveSDKContext.getHostService()).LIZJ();
            boolean z = false;
            if (iHostCommerceServiceLiveLIZJ == null || !iHostCommerceServiceLiveLIZJ.enableFullLiveCommerce()) {
                DataCenter dataCenter = roomSession.LJI;
                if (dataCenter != null && (bool = (Boolean) dataCenter.get("data_is_anchor", (String) Boolean.FALSE)) != null) {
                    zBooleanValue = bool.booleanValue();
                } else {
                    zBooleanValue = false;
                }
                ECLiteLivePromotionManager.LJI = zBooleanValue;
                ECLiteLivePromotionManager.LIZLLL = room.getRoomCart();
                ECLiteLivePromotionManager.LIZJ = String.valueOf(room.getId());
                ECLiteLivePromotionManager.LJ = room.getHasCommerceGoods();
                IBaseUser owner = room.getOwner();
                if (owner != null) {
                    ECLiteLivePromotionManager.LIZ = owner.getIdString();
                    ECLiteLivePromotionManager.LIZIZ = owner.getSecUid();
                    ECLiteLivePromotionManager.LJFF = owner.isWithCommercePermission();
                    if (owner.isWithCommercePermission() || room.getHasCommerceGoods()) {
                        z = true;
                    }
                    ECLiteLivePromotionManager.LJIIIZ = z;
                }
                Disposable disposable = ECLiteLivePromotionManager.LJIIIIZZ;
                if (disposable != null) {
                    disposable.dispose();
                }
                ECLiteLivePromotionManager.LJIIIIZZ = null;
            }
        }
    }
}
