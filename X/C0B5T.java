package X;

import android.os.Bundle;
import com.bytedance.android.live.base.IService;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.room.IMiddlewareMicRoomService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.room.data.EndReason;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdk.utils.LiveRoomEventParamUtils;
import com.bytedance.android.livesdkapi.depend.model.live.OfficialChannelInfo;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.logsdk.collect.data.ITrackData;
import java.util.HashMap;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0B5T, reason: invalid class name */
/* loaded from: classes52.dex */
public final class C0B5T implements InterfaceC1139504Ra, ITrackData {
    public final AbstractC904960ZVj a;
    public String b;
    public String c;

    @Override // com.bytedance.android.logsdk.collect.data.IEnvData
    public final Map<String, Object> getEnvData() {
        return null;
    }

    @Override // com.bytedance.android.logsdk.collect.data.ITrackData
    public final Map<String, Object> getPropertyParams() {
        return null;
    }

    @Override // com.bytedance.android.logsdk.collect.data.ITrackData
    public final String getSpm() {
        return "a100.b9000.a2101";
    }

    @Override // com.bytedance.android.logsdk.collect.data.ITrackData
    public final boolean isIgnored() {
        return true;
    }

    public C0B5T(AbstractC904960ZVj session) {
        Intrinsics.checkNotNullParameter(session, "session");
        this.a = session;
        this.b = "";
        this.c = "";
    }

    @Override // X.InterfaceC1139504Ra
    public final void Yc(C1139604Rb chain) {
        Room roomLJI;
        Room roomLJI2;
        OfficialChannelInfo officialChannelInfo;
        C0C3F videoTalkService;
        User user;
        OfficialChannelInfo officialChannelInfo2;
        Intrinsics.checkNotNullParameter(chain, "chain");
        if ((chain.LIZJ instanceof EndReason.LIVE_END) && (roomLJI = this.a.LJI()) != null && roomLJI.hasMicRoomField()) {
            IMiddlewareMicRoomService iMiddlewareMicRoomService = (IMiddlewareMicRoomService) ServiceManager.getService(IMiddlewareMicRoomService.class);
            if (iMiddlewareMicRoomService != null && iMiddlewareMicRoomService.isLoyalAudience()) {
                this.a.LIZJ.logFull(this, "mic ending", 1, null, MapsKt__MapsJVMKt.mapOf(TuplesKt.to("endMic", 1)));
                chain.LIZ();
                return;
            }
            Room roomLJI3 = this.a.LJI();
            if (roomLJI3 == null || roomLJI3.officialChannelInfo == null || ((roomLJI2 = this.a.LJI()) != null && (officialChannelInfo2 = roomLJI2.officialChannelInfo) != null && officialChannelInfo2.backupRoomId == 0)) {
                chain.LIZ();
                return;
            }
            Room roomLJI4 = this.a.LJI();
            if (roomLJI4 == null || (officialChannelInfo = roomLJI4.officialChannelInfo) == null) {
                return;
            }
            long j = officialChannelInfo.backupRoomId;
            if (j == 0) {
                return;
            }
            this.b = LiveRoomEventParamUtils.getLiveRoomEnterFromMerge();
            this.c = LiveRoomEventParamUtils.getLiveRoomEnterMethod();
            Bundle bundle = new Bundle();
            bundle.putString("enter_from_merge", this.b);
            bundle.putString("enter_method", this.c);
            bundle.putBoolean("is_mic_room_refresh", true);
            C285720B1r c285720B1r = new C285720B1r(j, "live_detail", bundle);
            c285720B1r.LIZJ = "jump_source_mic_room";
            c285720B1r.LJIIIIZZ = "sourceJumpTpOtherEndMicRoomTask";
            IService service = ServiceManager.getService(IInteractService.class);
            IBaseUser currentUser = C1775806qf.LIZ().getCurrentUser();
            Intrinsics.checkNotNullExpressionValue(currentUser, "getCurrentUser(...)");
            IInteractService iInteractService = (IInteractService) service;
            if (iInteractService != null && (videoTalkService = iInteractService.getVideoTalkService()) != null && (currentUser instanceof User) && (user = (User) currentUser) != null && iInteractService.isMicRoomHost(user.getIdString()) && videoTalkService.LJJIII(user.getIdString(), false)) {
                HashMap<String, Integer> micRoomHostStateMap = IInteractService.micRoomHostStateMap;
                Intrinsics.checkNotNullExpressionValue(micRoomHostStateMap, "micRoomHostStateMap");
                micRoomHostStateMap.put("is_host_auto_apply", Integer.valueOf(C0C7H.LJIIJ().LJI));
            }
            c285720B1r.LJFF = true;
            RxBus.LIZJ().LIZ(c285720B1r);
            return;
        }
        chain.LIZ();
    }
}
