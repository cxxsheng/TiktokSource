package X;

import android.content.Context;
import android.net.Uri;
import com.bytedance.android.live.core.utils.DataCenterExtensionsKt;
import com.bytedance.android.live.room.IRoomService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.room.RoomSession;
import com.bytedance.android.livesdk.log.filter.ILiveLogFilter;
import com.bytedance.android.livesdk.message.linker.utils.ModelXCastToKt;
import com.bytedance.android.livesdk.room.api.IRoomLifecycleObserver;
import com.bytedance.android.livesdk.room.data.EnterExtra;
import com.bytedance.android.livesdk.schema.interfaces.ILiveActionHandler;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.roomplayer.EndReason;
import com.bytedance.android.livesdkapi.roomplayer.IRoomLifecycleObserver;
import com.bytedance.android.livesdkapi.roomplayer.RoomError;
import com.bytedance.ies.sdk.widgets.DataCenter;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.04RQ, reason: invalid class name */
/* loaded from: classes23.dex */
public final class C04RQ implements IRoomLifecycleObserver {
    public final RoomSession a;
    public DataCenter b;

    @Override // com.bytedance.android.livesdkapi.roomplayer.IRoomLifecycleObserver
    public final String businessType() {
        return "RoomLiveHeadObserver";
    }

    @Override // com.bytedance.android.livesdk.room.api.IRoomLifecycleObserver
    public final String businessTypeV2() {
        return "RoomLiveHeadObserver";
    }

    @Override // com.bytedance.android.livesdkapi.roomplayer.IRoomLifecycleObserver
    public final void onRoomExit(long j, String userId, boolean z, Room room, RoomError error, EndReason reason) {
        Intrinsics.checkNotNullParameter(userId, "userId");
        Intrinsics.checkNotNullParameter(error, "error");
        Intrinsics.checkNotNullParameter(reason, "reason");
    }

    @Override // com.bytedance.android.livesdkapi.roomplayer.IRoomLifecycleObserver
    public final void onRoomBackground() {
        IRoomLifecycleObserver.DefaultImpls.onRoomBackground(this);
    }

    @Override // com.bytedance.android.livesdk.room.api.IRoomLifecycleObserver
    public final void onRoomBackgroundV2() {
        IRoomLifecycleObserver.DefaultImpls.onRoomBackgroundV2(this);
    }

    @Override // com.bytedance.android.livesdkapi.roomplayer.IRoomLifecycleObserver
    public final void onRoomPrepare() {
        IRoomLifecycleObserver.DefaultImpls.onRoomPrepare(this);
    }

    @Override // com.bytedance.android.livesdk.room.api.IRoomLifecycleObserver
    public final void onRoomPrepareV2() {
        IRoomLifecycleObserver.DefaultImpls.onRoomPrepareV2(this);
    }

    @Override // com.bytedance.android.livesdkapi.roomplayer.IRoomLifecycleObserver, com.bytedance.android.logsdk.collect.data.IEnvData
    public final Map<String, Object> getEnvData() {
        return IRoomLifecycleObserver.DefaultImpls.getEnvData(this);
    }

    @Override // com.bytedance.android.livesdkapi.roomplayer.IRoomLifecycleObserver, com.bytedance.android.logsdk.collect.data.ITrackData
    public final Map<String, Object> getPropertyParams() {
        return IRoomLifecycleObserver.DefaultImpls.getPropertyParams(this);
    }

    @Override // com.bytedance.android.livesdkapi.roomplayer.IRoomLifecycleObserver, com.bytedance.android.logsdk.collect.data.ITrackData
    public final String getSpm() {
        return IRoomLifecycleObserver.DefaultImpls.getSpm(this);
    }

    @Override // com.bytedance.android.livesdkapi.roomplayer.IRoomLifecycleObserver, com.bytedance.android.logsdk.collect.data.ITrackData
    public final boolean isIgnored() {
        return IRoomLifecycleObserver.DefaultImpls.isIgnored(this);
    }

    @Override // com.bytedance.android.livesdkapi.roomplayer.IRoomLifecycleObserver
    public final void onOrientationChange(int i) {
        IRoomLifecycleObserver.DefaultImpls.onOrientationChange(this, i);
    }

    @Override // com.bytedance.android.livesdk.room.api.IRoomLifecycleObserver
    public final void onOrientationChangeV2(int i) {
        IRoomLifecycleObserver.DefaultImpls.onOrientationChangeV2(this, i);
    }

    @Override // com.bytedance.android.livesdkapi.roomplayer.IRoomLifecycleObserver
    public final void onRoomPreload(Room room) {
        IRoomLifecycleObserver.DefaultImpls.onRoomPreload(this, room);
    }

    @Override // com.bytedance.android.livesdk.room.api.IRoomLifecycleObserver
    public final void onRoomPreloadV2(Room room) {
        IRoomLifecycleObserver.DefaultImpls.onRoomPreloadV2(this, room);
    }

    public C04RQ(RoomSession roomSession) {
        Intrinsics.checkNotNullParameter(roomSession, "roomSession");
        this.a = roomSession;
    }

    @Override // com.bytedance.android.livesdk.room.api.IRoomLifecycleObserver
    public final void onRoomEnterV2(Room room, EnterExtra enterExtra) {
        Intrinsics.checkNotNullParameter(room, "room");
        Intrinsics.checkNotNullParameter(enterExtra, "enterExtra");
        Object model = ModelXCastToKt.toModel(room);
        Intrinsics.checkNotNull(model);
        onRoomEnter((Room) model, new com.bytedance.android.livesdkapi.depend.model.live.EnterExtra(enterExtra.LIZ));
    }

    @Override // com.bytedance.android.livesdkapi.roomplayer.IRoomLifecycleObserver
    public final void onRoomEnter(Room room, com.bytedance.android.livesdkapi.depend.model.live.EnterExtra enterExtra) {
        String str;
        String string;
        String ownerUserIdString;
        String str2;
        String str3;
        String str4;
        String requestId;
        Room room2;
        Map<String, String> map;
        Map<String, String> map2;
        Map<String, String> map3;
        Room room3;
        Room room4;
        Intrinsics.checkNotNullParameter(room, "room");
        Intrinsics.checkNotNullParameter(enterExtra, "enterExtra");
        RoomSession roomSession = this.a;
        DataCenter dataCenter = roomSession.LJI;
        this.b = dataCenter;
        Context context = roomSession.LIZ;
        if (dataCenter == null || (str = (String) dataCenter.get("live_head_coupon_schema", "")) == null) {
            str = "";
        }
        if (str.length() > 0) {
            ILiveActionHandler iLiveActionHandlerActionHandler = ((IRoomService) ServiceManager.LJIIJ(IRoomService.class)).actionHandler();
            ILiveLogFilter filter = C2359291HGy.LIZLLL().getFilter(C274780Aj3.class);
            Uri.Builder builderBuildUpon = Uri.parse(str).buildUpon();
            DataCenter dataCenter2 = this.b;
            if (dataCenter2 == null || (room4 = DataCenterExtensionsKt.room(dataCenter2)) == null || (string = Long.valueOf(room4.getRoomId()).toString()) == null) {
                string = "";
            }
            Uri.Builder builderAppendQueryParameter = builderBuildUpon.appendQueryParameter("room_id", string);
            DataCenter dataCenter3 = this.b;
            if (dataCenter3 == null || (room3 = DataCenterExtensionsKt.room(dataCenter3)) == null || (ownerUserIdString = room3.getOwnerUserIdString()) == null) {
                ownerUserIdString = "";
            }
            Uri.Builder builderAppendQueryParameter2 = builderAppendQueryParameter.appendQueryParameter("anchor_id", ownerUserIdString);
            if (filter == null || (map3 = filter.getMap()) == null || (str2 = map3.get("enter_from_merge")) == null) {
                str2 = "";
            }
            Uri.Builder builderAppendQueryParameter3 = builderAppendQueryParameter2.appendQueryParameter("enter_from_merge", str2);
            if (filter == null || (map2 = filter.getMap()) == null || (str3 = map2.get("enter_method")) == null) {
                str3 = "";
            }
            Uri.Builder builderAppendQueryParameter4 = builderAppendQueryParameter3.appendQueryParameter("enter_method", str3);
            if (filter == null || (map = filter.getMap()) == null || (str4 = map.get("action_type")) == null) {
                str4 = "";
            }
            Uri.Builder builderAppendQueryParameter5 = builderAppendQueryParameter4.appendQueryParameter("action_type", str4).appendQueryParameter("ecom_group_type", "live");
            DataCenter dataCenter4 = this.b;
            if (dataCenter4 == null || (room2 = DataCenterExtensionsKt.room(dataCenter4)) == null || (requestId = room2.getRequestId()) == null) {
                requestId = "";
            }
            String string2 = builderAppendQueryParameter5.appendQueryParameter("request_id", requestId).build().toString();
            Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
            iLiveActionHandlerActionHandler.handle(context, string2);
            DataCenter dataCenter5 = this.b;
            if (dataCenter5 != null) {
                dataCenter5.lambda$put$1("live_head_coupon_schema", "");
            }
            DataCenter dataCenter6 = this.b;
            if (dataCenter6 != null) {
                dataCenter6.lambda$put$1("coupon_pannel_already_show", Boolean.TRUE);
            }
        }
    }

    @Override // com.bytedance.android.livesdk.room.api.IRoomLifecycleObserver
    public final void onRoomExitV2(long j, String userId, boolean z, Room room, com.bytedance.android.livesdk.room.data.RoomError error, com.bytedance.android.livesdk.room.data.EndReason reason) {
        Intrinsics.checkNotNullParameter(userId, "userId");
        Intrinsics.checkNotNullParameter(error, "error");
        Intrinsics.checkNotNullParameter(reason, "reason");
        IRoomLifecycleObserver.DefaultImpls.onRoomExitV2(this, j, userId, z, room, error, reason);
    }
}
