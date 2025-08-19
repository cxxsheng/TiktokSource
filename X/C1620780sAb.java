package X;

import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.monitor.trace.TraceMonitor;
import com.bytedance.android.live.core.setting.SettingKey;
import com.bytedance.android.live.core.utils.DataCenterMiddlewareExKt;
import com.bytedance.android.live.room.api.base.alog.SimpleAlogArgsBuilder;
import com.bytedance.android.live.room.api.experience.log.ExpOptLog;
import com.bytedance.android.live.room.api.experience.service.ILiveExpMiddlewareService;
import com.bytedance.android.live.room.api.experience.utils.PlatformExpUtils;
import com.bytedance.android.live.room.api.playopt.topspeed.TopSpeedModeManager;
import com.bytedance.android.live.room.api.playopt.topspeed.TopSpeedModeUtils;
import com.bytedance.android.live.room.api.playopt.topspeed.log.TopSpeedTrace;
import com.bytedance.android.live.user.IMiddlewareUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.room.api.IRoomLifecycleObserver;
import com.bytedance.android.livesdk.room.data.EndReason;
import com.bytedance.android.livesdk.room.data.EnterExtra;
import com.bytedance.android.livesdk.room.data.RoomError;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0sAb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1620780sAb implements IRoomLifecycleObserver {
    public final DataCenter a;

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

    public C1620780sAb(DataCenter dataCenter) {
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        this.a = dataCenter;
    }

    @Override // com.bytedance.android.livesdk.room.api.IRoomLifecycleObserver
    public final void onRoomEnterV2(Room room, EnterExtra enterExtra) {
        IRoomLifecycleObserver.DefaultImpls.LIZ(room, enterExtra);
    }

    @Override // com.bytedance.android.livesdk.room.api.IRoomLifecycleObserver
    public final void onRoomExitV2(long j, String userId, boolean z, Room room, RoomError error, EndReason reason) throws JSONException {
        IRoom empty_iroom;
        ILiveExpMiddlewareService iLiveExpMiddlewareService;
        Intrinsics.checkNotNullParameter(userId, "userId");
        Intrinsics.checkNotNullParameter(error, "error");
        Intrinsics.checkNotNullParameter(reason, "reason");
        if (PlatformExpUtils.LIZIZ()) {
            Boolean value = new SettingKey<Boolean>() { // from class: X.081L
                {
                    Boolean bool = Boolean.TRUE;
                }
            }.getValue();
            Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
            if (value.booleanValue() && (iLiveExpMiddlewareService = (ILiveExpMiddlewareService) ServiceManager.getService(ILiveExpMiddlewareService.class)) != null) {
                iLiveExpMiddlewareService.checkResetPerfWhenRoomExit();
            }
            ExpOptLog.LIZ.getClass();
            if (!ExpOptLog.LIZJ.isEmpty()) {
                ExpOptLog.LIZIZ(this.a);
            }
        }
        if (TopSpeedModeUtils.LIZ()) {
            TopSpeedModeManager topSpeedModeManager = TopSpeedModeManager.LJIIIZ;
            topSpeedModeManager.getClass();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onRoomExitV2::: degradeListener size ");
            sb.append(topSpeedModeManager.LJI.size());
            sb.append(" clear");
            ALogger.w("LiveTopSpeedLog", StringBuilderCache.release(sb));
            topSpeedModeManager.LJI.clear();
            TopSpeedTrace.LIZ.getClass();
            if (!topSpeedModeManager.LIZIZ.isEmpty()) {
                DataCenter dataCenter = this.a;
                if (TopSpeedModeUtils.LIZIZ()) {
                    if (dataCenter == null || (empty_iroom = DataCenterMiddlewareExKt.middlewareRoom(dataCenter)) == null) {
                        empty_iroom = DataCenterMiddlewareExKt.getEMPTY_IROOM();
                    }
                    Set<String> set = topSpeedModeManager.LIZIZ;
                    if (!set.isEmpty()) {
                        TopSpeedTrace.LIZIZ().append("------当前性能状态------\n");
                        StringBuffer stringBufferLIZIZ = TopSpeedTrace.LIZIZ();
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("性能等级: ");
                        sb2.append(topSpeedModeManager.LIZLLL.c.intValue());
                        sb2.append("   风险等级: ");
                        sb2.append(topSpeedModeManager.LJ.c.intValue());
                        sb2.append(" \n");
                        stringBufferLIZIZ.append(StringBuilderCache.release(sb2));
                        StringBuffer stringBufferLIZIZ2 = TopSpeedTrace.LIZIZ();
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("------以下");
                        sb3.append(set.size());
                        sb3.append("个业务场景降级了------\n");
                        stringBufferLIZIZ2.append(StringBuilderCache.release(sb3));
                        for (String str : set) {
                            TopSpeedTrace.LIZ.getClass();
                            StringBuffer stringBufferLIZIZ3 = TopSpeedTrace.LIZIZ();
                            StringBuilder sb4 = StringBuilderCache.get();
                            sb4.append(str);
                            sb4.append('\n');
                            stringBufferLIZIZ3.append(StringBuilderCache.release(sb4));
                        }
                        TopSpeedTrace.LIZ.getClass();
                        TopSpeedTrace.LIZIZ().append("------ end ------");
                        String string = TopSpeedTrace.LIZIZ().toString();
                        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                        if (TopSpeedModeUtils.LIZIZ()) {
                            C929660aBt c929660aBtLIZ = C929670aBu.LIZ("top_speed_mode", "live_exp_opt");
                            c929660aBtLIZ.LJ = "webcast_client_community";
                            c929660aBtLIZ.LJIIIZ = 0;
                            c929660aBtLIZ.LJIIJ = "";
                            c929660aBtLIZ.LJI = empty_iroom.getIdStr();
                            c929660aBtLIZ.LJIIIIZZ = ((IMiddlewareUserService) ServiceManager.LJIIJ(IMiddlewareUserService.class)).user().getCurrentUserIdStr();
                            c929660aBtLIZ.LJII = empty_iroom.getAnchorId();
                            C2237351Cao c2237351CaoLIZ = c929660aBtLIZ.LIZ();
                            JSONObject jSONObject = new JSONObject();
                            jSONObject.put("top_speed_perf_log", string);
                            TraceMonitor.monitorEvent(c2237351CaoLIZ, jSONObject);
                            SimpleAlogArgsBuilder simpleAlogArgsBuilder = new SimpleAlogArgsBuilder();
                            simpleAlogArgsBuilder.LIZJ(string);
                            TopSpeedTrace.LIZJ(simpleAlogArgsBuilder.LIZIZ());
                        }
                        TopSpeedTrace.LIZIZ().setLength(0);
                    }
                }
            }
        }
        IRoomLifecycleObserver.DefaultImpls.onRoomExitV2(this, j, userId, z, room, error, reason);
    }
}
