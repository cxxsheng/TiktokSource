package X;

import com.bytedance.android.livesdk.chatroom.MatchWidgetDurationMetric;
import com.bytedance.android.livesdk.chatroom.room.LiveRoomCacheManager;
import com.bytedance.android.livesdk.chatroom.room.RoomSession;
import com.bytedance.android.livesdk.message.linker.utils.ModelXCastToKt;
import com.bytedance.android.livesdk.room.api.IRoomLifecycleObserver;
import com.bytedance.android.livesdk.room.data.EndReason;
import com.bytedance.android.livesdk.room.data.EnterExtra;
import com.bytedance.android.livesdk.room.data.RoomError;
import com.bytedance.android.livesdk.vscore_impl.component.tabs.MultiTabManagerImpl;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.depend.model.live.episode.EpisodeExtraInfo;
import com.bytedance.android.livesdkapi.depend.model.live.vs.MultiTab;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.074n, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C18454074n implements IRoomLifecycleObserver {
    public final RoomSession a;

    @Override // com.bytedance.android.livesdk.room.api.IRoomLifecycleObserver
    public final String businessTypeV2() {
        return "MatchRoomLifeCycleObserver";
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
    public final void onRoomEnterV2(Room room, EnterExtra enterExtra) {
        Intrinsics.checkNotNullParameter(room, "room");
        Intrinsics.checkNotNullParameter(enterExtra, "enterExtra");
    }

    @Override // com.bytedance.android.livesdk.room.api.IRoomLifecycleObserver
    public final void onRoomPrepareV2() {
    }

    @Override // com.bytedance.android.livesdk.room.api.IRoomLifecycleObserver
    public final void onRoomPreloadV2(Room room) {
        Intrinsics.checkNotNullParameter(room, "room");
    }

    public C18454074n(RoomSession roomSession) {
        Intrinsics.checkNotNullParameter(roomSession, "roomSession");
        this.a = roomSession;
    }

    @Override // com.bytedance.android.livesdk.room.api.IRoomLifecycleObserver
    public final void onRoomExitV2(long j, String userId, boolean z, Room room, RoomError error, EndReason reason) {
        EpisodeExtraInfo episodeExtraInfo;
        MultiTab multiTab;
        List<MultiTab.TabItem> validTabs;
        Intrinsics.checkNotNullParameter(userId, "userId");
        Intrinsics.checkNotNullParameter(error, "error");
        Intrinsics.checkNotNullParameter(reason, "reason");
        Room room2 = (Room) ModelXCastToKt.toModel(room);
        DataCenter dataCenter = this.a.LJI;
        if (dataCenter != null) {
            dataCenter.lambda$put$1("match_live_room_exit", null);
        }
        DataCenter dataCenter2 = this.a.LJI;
        if (dataCenter2 != null) {
            dataCenter2.lambda$put$1("multitab_select_tabid", 0L);
        }
        if (room2 != null && (episodeExtraInfo = room2.episodeExtra) != null && (multiTab = episodeExtraInfo.multiTab) != null && (validTabs = multiTab.getValidTabs()) != null) {
            for (MultiTab.TabItem tabItem : validTabs) {
                String schema = tabItem.getSchema();
                if (schema != null) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(schema);
                    sb.append("&room_id=");
                    sb.append(j);
                    String strRelease = StringBuilderCache.release(sb);
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append(C1508540pFZ.LIZ(strRelease));
                    sb2.append("&tab_id=");
                    sb2.append(tabItem.getTabId());
                    C1508540pFZ.LIZLLL(StringBuilderCache.release(sb2));
                }
            }
        }
        MatchWidgetDurationMetric.INSTANCE.setCold(false);
        InterfaceC1754706nG interfaceC1754706nGLJIILJJIL = C1756906nc.LJIILJJIL();
        if (interfaceC1754706nGLJIILJJIL != null) {
            interfaceC1754706nGLJIILJJIL.LIZ();
            if (MultiTabManagerImpl.LIZ.LJII(this.a.LJI) && room2 != null) {
                long id = room2.getId();
                Lazy<LiveRoomCacheManager> lazy = LiveRoomCacheManager.LIZLLL;
                C04KM.LIZ().LIZLLL(id);
            }
        }
        InterfaceC1754706nG interfaceC1754706nGLJIILJJIL2 = C1756906nc.LJIILJJIL();
        if (interfaceC1754706nGLJIILJJIL2 != null) {
            interfaceC1754706nGLJIILJJIL2.LIZ();
            MultiTabManagerImpl.LIZ.LIZLLL();
        }
    }
}
