package com.bytedance.android.live.broadcastgame;

import X.C04YG;
import X.C0C7G;
import X.C1449600niV;
import X.C1449610niW;
import X.C1463530o4y;
import X.C1464280o6B;
import X.InterfaceC1162204Zt;
import X.InterfaceC1702306eo;
import com.bytedance.android.live.broadcastgame.api.interactgame.IInteractGameMonitorService;
import com.bytedance.android.live.core.monitor.BaseMonitor;
import com.bytedance.android.live.core.monitor.LiveTracingMonitor;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Deprecated;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes25.dex */
public class InteractGameMonitorService implements IInteractGameMonitorService {
    public String mCurrentGameIdentifier = "";
    public long mStartGameTime;

    private final void monitor(String str, int i, JSONObject jSONObject, JSONObject jSONObject2, JSONObject jSONObject3) {
    }

    @Override // com.bytedance.android.live.broadcastgame.api.interactgame.IInteractGameMonitorService
    public String getCurrentGameIdentifier() {
        return this.mCurrentGameIdentifier;
    }

    public InteractGameMonitorService() {
        ServiceManager.registerService(IInteractGameMonitorService.class, this);
    }

    private final String generateCurrentGameIdentifier() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("game_");
        sb.append(System.currentTimeMillis());
        return StringBuilderCache.release(sb);
    }

    @Override // com.bytedance.android.live.broadcastgame.api.interactgame.IInteractGameMonitorService
    public void recordGameIdentifier(String gameIdentifier) {
        Intrinsics.checkNotNullParameter(gameIdentifier, "gameIdentifier");
        if (gameIdentifier.length() == 0) {
            this.mCurrentGameIdentifier = generateCurrentGameIdentifier();
        } else {
            this.mCurrentGameIdentifier = gameIdentifier;
        }
    }

    @Override // com.bytedance.android.live.broadcastgame.api.interactgame.IInteractGameMonitorService
    public void logEffectBatchLoadStart(List<C1463530o4y> games) throws JSONException {
        long jLJIILL;
        Intrinsics.checkNotNullParameter(games, "games");
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(games, 10));
        Iterator<T> it = games.iterator();
        while (it.hasNext()) {
            C1464280o6B c1464280o6BLIZ = ((C1463530o4y) it.next()).LIZ();
            if (c1464280o6BLIZ != null) {
                jLJIILL = c1464280o6BLIZ.LJIILL();
            } else {
                jLJIILL = 0;
            }
            arrayList.add(Long.valueOf(jLJIILL));
        }
        JSONObject jSONObject = new JSONObject();
        BaseMonitor.LJIILJJIL(jSONObject, "game_id_arr", arrayList.toString());
        BaseMonitor.LJIILIIL(jSONObject, "download_count", arrayList.size());
        monitorStatus("ttlive_effect_game_resource_preload_start_all", 0, jSONObject);
    }

    @Override // com.bytedance.android.live.broadcastgame.api.interactgame.IInteractGameMonitorService
    public void logGameIntroShow(int i, C1463530o4y c1463530o4y) throws JSONException {
        logService$default(this, "ttlive_interactive_game_intro_show_all", i, c1463530o4y, null, 0L, null, 56, null);
    }

    @Override // com.bytedance.android.live.broadcastgame.api.interactgame.IInteractGameMonitorService
    public void logGameIntroClick(int i, C1463530o4y c1463530o4y) throws JSONException {
        logService$default(this, "ttlive_interactive_game_intro_click_all", i, c1463530o4y, null, 0L, null, 56, null);
        if (i == 1) {
            this.mCurrentGameIdentifier = "";
        }
    }

    @Deprecated(message = "这只是一种成本比较低的迁移方案")
    private final void adapterDataFormat(JSONObject jSONObject, JSONObject jSONObject2) throws JSONException {
        Iterator<String> itKeys = jSONObject.keys();
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            next.toString();
            String string = jSONObject.get(next).toString();
            Set<String> set = C1449610niW.LIZ;
            if (C1449610niW.LIZ.contains(next)) {
                BaseMonitor.LJIILJJIL(jSONObject2, next, string);
            }
        }
    }

    @Deprecated(message = "后续不要使用这个上报了")
    private final void monitorStatus(String str, int i, JSONObject jSONObject) throws JSONException {
        monitor$default(this, str, i, jSONObject, 0L, 8, null);
    }

    @Override // com.bytedance.android.live.broadcastgame.api.interactgame.IInteractGameMonitorService
    public void logFetchInteractItemList(int i, long j, Throwable th) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        monitorStatusAndDuration("ttlive_fetch_interactive_game_list_all", i, j, jSONObject);
        if (i == 1) {
            C1449600niV.LIZ(th, jSONObject);
            monitorStatusAndDuration("ttlive_fetch_interactive_game_list_error", i, j, jSONObject);
        }
    }

    @Override // com.bytedance.android.live.broadcastgame.api.interactgame.IInteractGameMonitorService
    public void logGameStartupResult(int i, C1463530o4y c1463530o4y, JSONObject jSONObject) throws JSONException {
        this.mStartGameTime = System.currentTimeMillis();
        logService$default(this, "ttlive_interactive_game_start_all", i, c1463530o4y, jSONObject, 0L, null, 48, null);
    }

    @Override // com.bytedance.android.live.broadcastgame.api.interactgame.IInteractGameMonitorService
    public void logInteractGameItemClick(int i, C1463530o4y c1463530o4y, JSONObject jSONObject) throws JSONException {
        this.mCurrentGameIdentifier = generateCurrentGameIdentifier();
        logService$default(this, "ttlive_interactive_game_icon_click_all", i, c1463530o4y, jSONObject, 0L, null, 48, null);
    }

    @Override // com.bytedance.android.live.broadcastgame.api.interactgame.IInteractGameMonitorService
    public void logGameStop(int i, C1463530o4y c1463530o4y, boolean z) throws JSONException {
        long jCurrentTimeMillis;
        JSONObject jSONObject = new JSONObject();
        BaseMonitor.LJIILJJIL(jSONObject, "current_game_identifer", this.mCurrentGameIdentifier);
        if (z) {
            BaseMonitor.LJIIL(jSONObject, "is_cut_short", 1);
        } else {
            BaseMonitor.LJIIL(jSONObject, "is_cut_short", 0);
        }
        if (this.mStartGameTime == 0) {
            jCurrentTimeMillis = 0;
        } else {
            jCurrentTimeMillis = System.currentTimeMillis() - this.mStartGameTime;
        }
        logService$default(this, "ttlive_interactive_game_exit_all", i, c1463530o4y, jSONObject, jCurrentTimeMillis, null, 32, null);
        this.mCurrentGameIdentifier = "";
        this.mStartGameTime = 0L;
    }

    @Deprecated(message = "后续不要使用这个上报了")
    private final void monitorStatusAndDuration(String str, int i, long j, JSONObject jSONObject) throws JSONException {
        monitor(str, i, jSONObject, j);
    }

    @Deprecated(message = "后续不要使用这个上报了")
    private final void monitor(String str, int i, JSONObject extra, long j) throws JSONException {
        Room value;
        String idStr;
        LiveMode streamType;
        String str2;
        InterfaceC1702306eo<Boolean> interfaceC1702306eoIsAnchor;
        String ownerUserIdString;
        InterfaceC1162204Zt<Room> room;
        JSONObject jSONObject = new JSONObject();
        adapterDataFormat(extra, jSONObject);
        JSONObject jSONObject2 = new JSONObject();
        if (j != -1) {
            BaseMonitor.LJIILIIL(jSONObject2, "duration", j);
        }
        Intrinsics.checkNotNullParameter(extra, "extra");
        C04YG c04yg = RoomContext.R9;
        RoomContext roomContextLIZLLL = C04YG.LIZLLL(c04yg, null, 0L, 3);
        if (roomContextLIZLLL != null && (room = roomContextLIZLLL.getRoom()) != null) {
            value = room.getValue();
        } else {
            value = null;
        }
        String str3 = GeckoXAdapter.INVALID_BUCKET_ID;
        if (value == null || (idStr = value.getIdStr()) == null) {
            idStr = GeckoXAdapter.INVALID_BUCKET_ID;
        }
        BaseMonitor.LJIILJJIL(extra, "room_id", idStr);
        if (value != null && (ownerUserIdString = value.getOwnerUserIdString()) != null) {
            str3 = ownerUserIdString;
        }
        BaseMonitor.LJIILJJIL(extra, "anchor_id", str3);
        if (value != null) {
            streamType = value.getStreamType();
        } else {
            streamType = null;
        }
        BaseMonitor.LJIILJJIL(jSONObject, "live_type", C0C7G.LIZ(streamType));
        RoomContext roomContextLIZLLL2 = C04YG.LIZLLL(c04yg, null, 0L, 3);
        if (roomContextLIZLLL2 != null && (interfaceC1702306eoIsAnchor = roomContextLIZLLL2.isAnchor()) != null && interfaceC1702306eoIsAnchor.getValue().booleanValue()) {
            str2 = "0";
        } else {
            str2 = ProfileManager.VERSION;
        }
        BaseMonitor.LJIILJJIL(jSONObject, "is_anchor", str2);
        BaseMonitor.LJIIL(jSONObject, "status", i);
        LiveTracingMonitor.LIZLLL(str, LiveTracingMonitor.EventModule.OPEN_PLATFORM, LiveTracingMonitor.EventType.BUSSINESS_API_CALL, jSONObject, jSONObject2, extra);
    }

    @Override // com.bytedance.android.live.broadcastgame.api.interactgame.IInteractGameMonitorService
    public void logGameStatusStart(int i, C1463530o4y c1463530o4y, long j, Throwable th, String logId) throws JSONException {
        Intrinsics.checkNotNullParameter(logId, "logId");
        JSONObject jSONObject = new JSONObject();
        BaseMonitor.LJIILJJIL(jSONObject, "log_id", logId);
        BaseMonitor.LJIILJJIL(jSONObject, "play_id", String.valueOf(j));
        logService$default(this, "ttlive_interactive_game_status_start_all", i, c1463530o4y, jSONObject, 0L, null, 48, null);
        if (i == 1) {
            logService$default(this, "ttlive_interactive_game_status_start_error", i, c1463530o4y, jSONObject, 0L, th, 16, null);
        }
    }

    @Override // com.bytedance.android.live.broadcastgame.api.interactgame.IInteractGameMonitorService
    public void logGameStatusStop(int i, C1463530o4y c1463530o4y, long j, Throwable th, String logId) throws JSONException {
        Intrinsics.checkNotNullParameter(logId, "logId");
        JSONObject jSONObject = new JSONObject();
        BaseMonitor.LJIILJJIL(jSONObject, "play_id", String.valueOf(j));
        BaseMonitor.LJIILJJIL(jSONObject, "log_id", logId);
        logService$default(this, "ttlive_interactive_game_status_stop_all", i, c1463530o4y, jSONObject, 0L, null, 48, null);
        if (i == 1) {
            logService$default(this, "ttlive_interactive_game_status_stop_error", i, c1463530o4y, jSONObject, 0L, th, 16, null);
        }
    }

    @Override // com.bytedance.android.live.broadcastgame.api.interactgame.IInteractGameMonitorService
    public void logEffectBatchLoadEnd(int i, List<C1463530o4y> games, long j, int i2, String errorMsg) throws JSONException {
        long jLJIILL;
        Intrinsics.checkNotNullParameter(games, "games");
        Intrinsics.checkNotNullParameter(errorMsg, "errorMsg");
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(games, 10));
        Iterator<T> it = games.iterator();
        while (it.hasNext()) {
            C1464280o6B c1464280o6BLIZ = ((C1463530o4y) it.next()).LIZ();
            if (c1464280o6BLIZ != null) {
                jLJIILL = c1464280o6BLIZ.LJIILL();
            } else {
                jLJIILL = 0;
            }
            arrayList.add(Long.valueOf(jLJIILL));
        }
        JSONObject jSONObject = new JSONObject();
        long jCurrentTimeMillis = System.currentTimeMillis() - j;
        BaseMonitor.LJIILJJIL(jSONObject, "game_id_arr", arrayList.toString());
        BaseMonitor.LJIILIIL(jSONObject, "downloaded_count", arrayList.size());
        if (i == 0) {
            monitorStatusAndDuration("ttlive_effect_game_resource_preload_all", 0, jCurrentTimeMillis, jSONObject);
            return;
        }
        BaseMonitor.LJIILIIL(jSONObject, "error_code", i2);
        BaseMonitor.LJIILJJIL(jSONObject, "error_msg", errorMsg);
        monitorStatusAndDuration("ttlive_effect_game_resource_preload_all", 1, jCurrentTimeMillis, jSONObject);
        monitorStatusAndDuration("ttlive_effect_game_resource_preload_error", 1, jCurrentTimeMillis, jSONObject);
    }

    @Override // com.bytedance.android.live.broadcastgame.api.interactgame.IInteractGameMonitorService
    public void logInteractGamePreCheck(int i, C1463530o4y c1463530o4y, String failedCode, String switchId, String switchName) throws JSONException {
        Intrinsics.checkNotNullParameter(failedCode, "failedCode");
        Intrinsics.checkNotNullParameter(switchId, "switchId");
        Intrinsics.checkNotNullParameter(switchName, "switchName");
        if (Intrinsics.areEqual(this.mCurrentGameIdentifier, "")) {
            this.mCurrentGameIdentifier = generateCurrentGameIdentifier();
        }
        if (i == 0) {
            logService$default(this, "ttlive_interactive_game_check_all", i, c1463530o4y, null, 0L, null, 56, null);
            return;
        }
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("status_code", failedCode);
        if (switchId.length() > 0 && switchName.length() > 0) {
            jSONObject.put("switch_game_id", switchId);
            jSONObject.put("switch_game_name", switchName);
        }
        logService$default(this, "ttlive_interactive_game_check_all", i, c1463530o4y, jSONObject, 0L, null, 48, null);
    }

    @Deprecated(message = "后续不要使用这个上报了")
    private final void logService(String str, int i, C1463530o4y c1463530o4y, JSONObject jSONObject, long j, Throwable th) throws JSONException {
        JSONObject jSONObject2 = jSONObject;
        if (jSONObject2 == null) {
            jSONObject2 = new JSONObject();
        }
        if (c1463530o4y != null) {
            BaseMonitor.LJIILJJIL(jSONObject2, "game_name", c1463530o4y.b);
            C1449600niV.LIZIZ(jSONObject2, c1463530o4y.LIZ(), true);
        }
        C1449600niV.LIZ(th, jSONObject2);
        BaseMonitor.LJIILJJIL(jSONObject2, "current_game_identifer", this.mCurrentGameIdentifier);
        if (j != -1) {
            monitorStatusAndDuration(str, i, j, jSONObject2);
        } else {
            monitorStatus(str, i, jSONObject2);
        }
    }

    @Deprecated(message = "后续不要使用这个上报了")
    private final void logServiceWithGameExtra(String str, int i, C1464280o6B c1464280o6B, JSONObject jSONObject, long j, Throwable th) throws JSONException {
        JSONObject jSONObject2 = jSONObject;
        if (jSONObject2 == null) {
            jSONObject2 = new JSONObject();
        }
        C1449600niV.LIZIZ(jSONObject2, c1464280o6B, false);
        C1449600niV.LIZ(th, jSONObject2);
        BaseMonitor.LJIILJJIL(jSONObject2, "current_game_identifer", this.mCurrentGameIdentifier);
        if (j != -1) {
            monitorStatusAndDuration(str, i, j, jSONObject2);
        } else {
            monitorStatus(str, i, jSONObject2);
        }
    }

    @Override // com.bytedance.android.live.broadcastgame.api.interactgame.IInteractGameMonitorService
    public void logEffectGameResourceLoad(int i, C1463530o4y c1463530o4y, int i2, long j, int i3, String errorMsg) throws JSONException {
        Intrinsics.checkNotNullParameter(errorMsg, "errorMsg");
        JSONObject jSONObject = new JSONObject();
        BaseMonitor.LJIILIIL(jSONObject, "try_count", i2);
        if (i == 1) {
            BaseMonitor.LJIILIIL(jSONObject, "error_code", i3);
            BaseMonitor.LJIILJJIL(jSONObject, "error_msg", errorMsg);
            logService$default(this, "ttlive_effect_game_resource_load_error", i, c1463530o4y, jSONObject, System.currentTimeMillis() - j, null, 32, null);
        }
        logService$default(this, "ttlive_effect_game_resource_load_all", i, c1463530o4y, jSONObject, System.currentTimeMillis() - j, null, 32, null);
    }

    public static /* synthetic */ void monitor$default(InteractGameMonitorService interactGameMonitorService, String str, int i, JSONObject jSONObject, long j, int i2, Object obj) throws JSONException {
        if (obj == null) {
            if ((i2 & 8) != 0) {
                j = -1;
            }
            interactGameMonitorService.monitor(str, i, jSONObject, j);
            return;
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: monitor");
    }

    public static /* synthetic */ void logService$default(InteractGameMonitorService interactGameMonitorService, String str, int i, C1463530o4y c1463530o4y, JSONObject jSONObject, long j, Throwable th, int i2, Object obj) throws JSONException {
        long j2 = j;
        JSONObject jSONObject2 = jSONObject;
        if (obj == null) {
            Throwable th2 = null;
            if ((i2 & 8) != 0) {
                jSONObject2 = null;
            }
            if ((i2 & 16) != 0) {
                j2 = -1;
            }
            if ((i2 & 32) == 0) {
                th2 = th;
            }
            interactGameMonitorService.logService(str, i, c1463530o4y, jSONObject2, j2, th2);
            return;
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: logService");
    }
}
