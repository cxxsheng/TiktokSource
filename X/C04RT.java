package X;

import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.bytedance.android.live.media.api.IMediaReplayService;
import com.bytedance.android.live.platformplayer.LivePlatformPlayerManager;
import com.bytedance.android.live.platformplayer.api.ILivePlatformPlayer;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.room.RoomSession;
import com.bytedance.android.livesdk.message.linker.utils.ModelXCastToKt;
import com.bytedance.android.livesdk.room.api.IRoomLifecycleObserver;
import com.bytedance.android.livesdk.room.data.EndReason;
import com.bytedance.android.livesdk.room.data.EnterExtra;
import com.bytedance.android.livesdk.room.data.RoomError;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.room.core.IRoomLogService;
import com.bytedance.android.logsdk.collect.data.ITrackData;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.ss.android.ugc.aweme.R;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.04RT, reason: invalid class name */
/* loaded from: classes23.dex */
public final class C04RT implements IRoomLifecycleObserver, ITrackData {
    public final RoomSession a;

    @Override // com.bytedance.android.livesdk.room.api.IRoomLifecycleObserver
    public final String businessTypeV2() {
        return "RoomMediaObserver";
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
        return "a100.b9000.a2002";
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
    public final void onRoomPreloadV2(Room room) {
        Intrinsics.checkNotNullParameter(room, "room");
    }

    public C04RT(RoomSession roomSession) {
        Intrinsics.checkNotNullParameter(roomSession, "roomSession");
        this.a = roomSession;
    }

    @Override // com.bytedance.android.livesdk.room.api.IRoomLifecycleObserver
    public final void onRoomEnterV2(Room room, EnterExtra enterExtra) {
        IMediaReplayService iMediaReplayService;
        View view;
        ViewGroup viewGroup;
        Intrinsics.checkNotNullParameter(room, "room");
        Intrinsics.checkNotNullParameter(enterExtra, "enterExtra");
        RoomSession roomSession = this.a;
        Room room2 = (Room) ModelXCastToKt.toModel(room);
        if (room2 != null && (iMediaReplayService = (IMediaReplayService) ServiceManager.getService(IMediaReplayService.class)) != null && iMediaReplayService.shouldStartReplay(room2)) {
            IMediaReplayService iMediaReplayService2 = (IMediaReplayService) ServiceManager.getService(IMediaReplayService.class);
            if (roomSession.LJJLIIIJILLIZJL) {
                IRoomLogService iRoomLogService = this.a.LIZJ;
                if (iRoomLogService != null) {
                    iRoomLogService.logFull(this, "media replay ending", 1, null, MapsKt__MapsJVMKt.mapOf(TuplesKt.to("startMediaStatus", 3)));
                    return;
                }
                return;
            }
            roomSession.LJJLIIIJILLIZJL = true;
            ILivePlatformPlayer.DefaultImpls.resetPlayer$default(LivePlatformPlayerManager.curRoomPlayer(roomSession.LJIIL, roomSession.LJJLIIIIJ), true, false, null, 6, null);
            C04RV c04rv = new C04RV();
            c04rv.LIZ = room2.vid;
            Fragment fragmentInvoke = roomSession.LJJIJL.invoke();
            if (fragmentInvoke != null && (view = fragmentInvoke.getView()) != null && (viewGroup = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.qop)) != null) {
                DataCenter dataCenter = roomSession.LJI;
                if (dataCenter == null) {
                    IRoomLogService iRoomLogService2 = this.a.LIZJ;
                    if (iRoomLogService2 == null) {
                        return;
                    }
                    iRoomLogService2.logFull(this, "media replay ending", 1, null, MapsKt__MapsJVMKt.mapOf(TuplesKt.to("startMediaStatus", 5)));
                    return;
                }
                Intrinsics.checkNotNull(iMediaReplayService2);
                iMediaReplayService2.startReplay(viewGroup, 1.0f, dataCenter, c04rv, roomSession.LJLLL);
                return;
            }
            IRoomLogService iRoomLogService3 = this.a.LIZJ;
            if (iRoomLogService3 == null) {
                return;
            }
            iRoomLogService3.logFull(this, "media replay ending", 1, null, MapsKt__MapsJVMKt.mapOf(TuplesKt.to("startMediaStatus", 4)));
        }
    }

    @Override // com.bytedance.android.livesdk.room.api.IRoomLifecycleObserver
    public final void onRoomExitV2(long j, String userId, boolean z, Room room, RoomError error, EndReason reason) {
        Intrinsics.checkNotNullParameter(userId, "userId");
        Intrinsics.checkNotNullParameter(error, "error");
        Intrinsics.checkNotNullParameter(reason, "reason");
        Room room2 = this.a.LJLLLLLL;
        if (room2 != null && room2.isMediaRoom()) {
            IMediaReplayService iMediaReplayService = (IMediaReplayService) ServiceManager.getService(IMediaReplayService.class);
            if (iMediaReplayService != null) {
                iMediaReplayService.stopReplay();
            }
            this.a.LJJLIIIJILLIZJL = false;
        }
    }
}
