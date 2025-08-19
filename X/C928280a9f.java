package X;

import Y.AObjectS160S0100000_22;
import android.os.Bundle;
import android.os.Message;
import android.text.TextUtils;
import android.util.Log;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.monitor.LiveTracingMonitor;
import com.bytedance.android.live.core.monitor.trace.TraceMonitor;
import com.bytedance.android.live.livepullstream.api.apm.APMEvent;
import com.bytedance.android.live.livepullstream.api.apm.APMEventCreator;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.api.IRoomModuleService;
import com.bytedance.android.livesdk.log.model.ReplayEpisodeLog;
import com.bytedance.android.livesdk.room.data.EndReason;
import com.bytedance.android.livesdk.room.data.RoomError;
import com.bytedance.android.livesdkapi.depend.handler.WeakHandler;
import com.bytedance.android.livesdkapi.depend.model.live.episode.Episode;
import com.bytedance.android.livesdkapi.depend.model.live.episode.EpisodeMod;
import com.bytedance.android.livesdkapi.model.LiveRoomAPMConfig;
import com.bytedance.android.logsdk.format.Spm;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import com.ss.android.ugc.aweme.setting.LivePhotoEditExperiments;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0a9f, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C928280a9f implements C071S {
    public JSONObject a;
    public JSONObject b;
    public JSONObject c;
    public List<APMEvent> d;
    public final LiveRoomAPMConfig e;
    public C928300a9h f;
    public final Bundle g;
    public String h;
    public String i;
    public String j;
    public String k;
    public final InterfaceC18369071g l;

    /* renamed from: m, reason: collision with root package name */
    public final DataCenter f2725m;
    public long n;
    public WeakHandler.IHandler o = new WeakHandler.IHandler() { // from class: X.0a9g
        @Override // com.bytedance.android.livesdkapi.depend.handler.WeakHandler.IHandler
        public final void handleMsg(Message message) {
            if (message.what == 2) {
                this.a.LIZJ(APMEventCreator.create(APMEvent.Level.E, "enter room timeout"));
                if (this.a.c.opt("network_status") == null) {
                    this.a.LIZ("network_status", "time_out");
                }
                if (this.a.c.opt("player_status") == null) {
                    this.a.LIZ("player_status", "time_out");
                }
                C928280a9f c928280a9f = this.a;
                c928280a9f.f.LIZJ = true;
                c928280a9f.LJII(1, "");
            }
        }
    };
    public final WeakHandler p;

    public final long LJFF() {
        Bundle bundle = this.g;
        if (bundle == null) {
            return 0L;
        }
        Long lValueOf = Long.valueOf(bundle.getLong("live.intent.extra.EXTRA_BEGIN_START_ACTIVITY_TIME", 0L));
        if (lValueOf.longValue() > 0) {
            return lValueOf.longValue();
        }
        Long lValueOf2 = Long.valueOf(this.g.getLong("live.intent.extra.EXTRA_ACTIVITY_ON_CREATE_TIME", 0L));
        if (lValueOf2.longValue() > 0) {
            return lValueOf2.longValue();
        }
        return this.g.getLong("live.intent.extra.EXTRA_ENTER_ROOM_STAR_TIME", 0L);
    }

    public final void LIZIZ(Map<String, String> map) {
        if (map == null) {
            return;
        }
        if (map.containsKey("enter_from_merge")) {
            LIZ("enter_from_merge", map.get("enter_from_merge"));
        }
        if (map.containsKey("enter_method")) {
            LIZ("enter_method", map.get("enter_method"));
        }
        if (map.containsKey("action_type")) {
            LIZ("action_type", map.get("action_type"));
        }
    }

    @Override // X.C071S
    public final void MR(Episode episode) {
        this.i = episode.attachRoomIdStr;
        this.k = C1708206fl.LIZ(episode);
        APMEvent.Level level = APMEvent.Level.I;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("log_id=");
        sb.append(episode.getRequestLogID());
        LIZJ(APMEventCreator.create(level, "room/enter request success", StringBuilderCache.release(sb)));
        LIZLLL("room_auth", String.valueOf(episode.getRoomAuthStatus()));
        LIZLLL("log_id", episode.getRequestLogID());
        long jOptLong = this.b.optLong("point_start_request_time", -1L);
        LIZLLL("point_finish_request_time", String.valueOf(System.currentTimeMillis()));
        if (jOptLong > 0) {
            LJ(System.currentTimeMillis() - jOptLong, "enter_request_start_to_end_cost");
        }
        LIZ("network_status", "success");
        this.f.LIZIZ = true;
        LJII(0, "");
    }

    public final void LIZJ(APMEvent aPMEvent) {
        String message;
        String message2;
        List<String> list = this.e.LJIIIIZZ;
        if (list == null || !list.contains(aPMEvent.getKey())) {
            if (((ArrayList) this.d).size() > this.e.LJIIIZ) {
                ((ArrayList) this.d).remove(0);
            }
            ((ArrayList) this.d).add(aPMEvent);
            if (aPMEvent.getLevel() == APMEvent.Level.E) {
                if (this.e.LJII) {
                    Spm spmObtain = Spm.obtain();
                    spmObtain.businessId(String.valueOf(this.h));
                    spmObtain.addArg("user_id", String.valueOf(this.j));
                    spmObtain.result(LivePhotoEditExperiments.DEFAULT);
                    spmObtain.addArg("tag", "VSEpisodeAPMMonitor");
                    spmObtain.addArg("key", aPMEvent.getKey());
                    if (aPMEvent.getMessage() == null) {
                        message2 = "";
                    } else {
                        message2 = aPMEvent.getMessage();
                    }
                    spmObtain.addArg("message", message2);
                    ArrayList<String> arrayList = C1614210s00.LIZ;
                    C1614210s00.LIZIZ(spmObtain, "");
                    return;
                }
                return;
            }
            if (!this.e.LJI) {
                return;
            }
            Spm spmObtain2 = Spm.obtain();
            spmObtain2.businessId(String.valueOf(this.h));
            spmObtain2.addArg("user_id", String.valueOf(this.j));
            spmObtain2.result(CameraPositionSearchWaitTime.DEFAULT);
            spmObtain2.addArg("tag", "VSEpisodeAPMMonitor");
            spmObtain2.addArg("key", aPMEvent.getKey());
            if (aPMEvent.getMessage() == null) {
                message = "";
            } else {
                message = aPMEvent.getMessage();
            }
            spmObtain2.addArg("message", message);
            ArrayList<String> arrayList2 = C1614210s00.LIZ;
            C1614210s00.LIZIZ(spmObtain2, "");
        }
    }

    public final void LIZ(String str, String str2) {
        LJIIIIZZ(str, str2, this.c);
    }

    public final void LIZLLL(String str, String str2) {
        LJIIIIZZ(str, str2, this.b);
    }

    public final void LJ(long j, String str) {
        JSONObject jSONObject = this.a;
        if (jSONObject != null) {
            try {
                jSONObject.put(str, j);
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.b.a.li.ch.vs_1.log.rep15", "safalon", "org/json/JSONException", ProfileManager.VERSION);
            }
        }
    }

    public static void LJI(Map map, JSONObject jSONObject) throws JSONException {
        if (map != null && jSONObject != null && !map.isEmpty()) {
            for (Map.Entry entry : map.entrySet()) {
                try {
                    jSONObject.put((String) entry.getKey(), entry.getValue());
                } catch (JSONException e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.li.ch.vs_1.log.rep15", "matj", "org/json/JSONException", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                }
            }
        }
    }

    public final void LJIIIZ(List<APMEvent> list, JSONObject jSONObject) throws JSONException {
        if (list != null && jSONObject != null) {
            try {
                JSONArray jSONArray = new JSONArray();
                Iterator it = ((ArrayList) list).iterator();
                while (it.hasNext()) {
                    jSONArray.put(((APMEvent) it.next()).toJSONObject());
                }
                jSONObject.put("event_list", jSONArray.toString());
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.li.ch.vs_1.log.rep15", "sin1apmetj", "java/lang/Exception", ProfileManager.VERSION);
                LJIIIIZZ("event_list_error", e.getMessage(), jSONObject);
            }
        }
    }

    public final void LJII(int i, String str) {
        Map<String, String> map;
        Episode episode;
        C928300a9h c928300a9h = this.f;
        if (!c928300a9h.LIZJ || !c928300a9h.LIZIZ || c928300a9h.LJ) {
            return;
        }
        c928300a9h.LJ = true;
        QmiHandler.removeMessages2(this.p, 2);
        DataCenter dataCenter = this.f2725m;
        if (dataCenter != null && dataCenter.get("data_vs_episode_data", (String) null) != null && (episode = (Episode) this.f2725m.get("data_vs_episode_data", (String) null)) != null) {
            LIZLLL("business_id", String.valueOf(episode.getIdExt()));
            LIZLLL("episode", episode.toString());
            EpisodeMod episodeMod = episode.episodeMod;
            if (episodeMod != null) {
                LIZ("state_type", String.valueOf(episodeMod.episodeStage));
                LIZ("record_type", String.valueOf(episodeMod.episodeRecordType));
            }
        }
        DataCenter dataCenter2 = this.f2725m;
        if (dataCenter2 == null) {
            map = Collections.emptyMap();
        } else {
            map = new HashMap<>();
            if (C1756906nc.LJFF() != null) {
                C1756906nc.LJFF().LIZJ(dataCenter2, ReplayEpisodeLog.class, map);
            }
        }
        LIZIZ(map);
        long jLJFF = LJFF();
        long jCurrentTimeMillis = System.currentTimeMillis() - jLJFF;
        if (jLJFF > 0 && jCurrentTimeMillis < this.e.LIZJ) {
            LIZLLL("duration", String.valueOf(jCurrentTimeMillis));
            if (i != 1) {
                LJ(jCurrentTimeMillis, "start_to_total_ready_cost");
            }
            LIZJ(APMEventCreator.create(APMEvent.Level.I, "enter_start", jLJFF));
        }
        if (i != 1) {
            LIZ("status_code", String.valueOf(i));
        } else {
            C928300a9h c928300a9h2 = this.f;
            if (!c928300a9h2.LIZIZ) {
                LIZ("status_code", String.valueOf(5));
            } else if (!c928300a9h2.LIZJ) {
                LIZ("status_code", String.valueOf(6));
            } else {
                LIZ("status_code", String.valueOf(i));
            }
        }
        if (TextUtils.isEmpty(str)) {
            LIZLLL("status_msg", str);
        }
        LIZLLL("metric", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(this.a));
        LIZLLL("category", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(this.c));
        APMEvent.Level level = APMEvent.Level.I;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("enter_code=");
        sb.append(i);
        sb.append(", desc=");
        sb.append(str);
        sb.append(", total cost=");
        sb.append(jCurrentTimeMillis);
        LIZJ(APMEventCreator.create(level, "enter_finish", StringBuilderCache.release(sb)));
        LJIIIZ(this.d, this.b);
        LJI(map, this.b);
        if (C914880Zo3.LIZ()) {
            C929660aBt c929660aBtLIZ = C929670aBu.LIZ("ttlive_vs_apm_enter", LiveTracingMonitor.EventModule.vs.getName());
            c929660aBtLIZ.LJ = "webcast_client_room_apm";
            c929660aBtLIZ.LJIIIZ = Integer.valueOf(i);
            c929660aBtLIZ.LJIIJ = str;
            c929660aBtLIZ.LJI = this.i;
            c929660aBtLIZ.LJII = this.k;
            c929660aBtLIZ.LJIIIIZZ = String.valueOf(((IUserService) ServiceManager.getService(IUserService.class)).user().getCurrentUserIdStr());
            C2237351Cao traceMeta = c929660aBtLIZ.LIZ();
            JSONObject jSONObject = this.c;
            JSONObject jSONObject2 = this.a;
            JSONObject jSONObject3 = this.b;
            Intrinsics.checkNotNullParameter(traceMeta, "traceMeta");
            TraceMonitor.LJI(traceMeta, jSONObject, jSONObject2, jSONObject3);
        } else {
            LiveTracingMonitor.LIZLLL("ttlive_vs_apm_enter", LiveTracingMonitor.EventModule.vs, LiveTracingMonitor.EventType.BUSSINESS_API_CALL, this.c, this.a, this.b);
        }
        ((ArrayList) this.d).clear();
        this.b = new JSONObject();
        this.c = new JSONObject();
        this.a = new JSONObject();
        this.n = System.currentTimeMillis();
    }

    public final void LJIIIIZZ(String str, String str2, JSONObject jSONObject) throws JSONException {
        if (jSONObject != null) {
            try {
                jSONObject.put(str, str2);
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.b.a.li.ch.vs_1.log.rep15", "safastr", "org/json/JSONException", ProfileManager.VERSION);
            }
        }
    }

    @Override // X.C071S
    public final void tS(long j, String str, boolean z, Episode episode, RoomError roomError) throws JSONException {
        APMEvent.Level level;
        Map<String, String> map;
        C928300a9h c928300a9h = this.f;
        if (c928300a9h.LIZ && !c928300a9h.LIZLLL && ServiceManager.getService(IRoomModuleService.class) != null && ((IRoomModuleService) ServiceManager.getService(IRoomModuleService.class)).getLiveRoomMonitorHelper() != null) {
            this.f.LIZLLL = true;
            QmiHandler.removeMessages2(this.p, 2);
            EndReason endReason = roomError.LJ;
            if (endReason != null) {
                LIZ("exit_code", ((IRoomModuleService) ServiceManager.getService(IRoomModuleService.class)).getLiveRoomMonitorHelper().getEnterRoomErrorCode(endReason));
            } else {
                LIZ("exit_code", "unknown");
            }
            if (this.l.LIZ().getValue() != null && !TextUtils.isEmpty(this.l.LIZ().getValue().get("log_id"))) {
                LIZLLL("log_id", this.l.LIZ().getValue().get("log_id"));
            }
            boolean zIsUserExit = ((IRoomModuleService) ServiceManager.getService(IRoomModuleService.class)).getLiveRoomMonitorHelper().isUserExit(endReason);
            if (zIsUserExit) {
                level = APMEvent.Level.I;
            } else {
                level = APMEvent.Level.E;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("error=");
            sb.append(roomError);
            sb.append(", exit_error_ms=");
            sb.append(roomError.LIZJ);
            sb.append(", reason=");
            sb.append(roomError.LJ);
            LIZJ(APMEventCreator.create(level, "exit room", StringBuilderCache.release(sb)));
            if (!zIsUserExit) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(roomError.getErrorCode());
                sb2.append("");
                LIZLLL("status_code", StringBuilderCache.release(sb2));
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append(roomError.LIZJ);
                sb3.append(" ");
                sb3.append(((IRoomModuleService) ServiceManager.getService(IRoomModuleService.class)).getLiveRoomMonitorHelper().getEnterRoomErrorCode(endReason));
                LIZLLL("status_msg", StringBuilderCache.release(sb3));
            }
            if (this.n > 0) {
                long jCurrentTimeMillis = System.currentTimeMillis();
                long j2 = this.n;
                if (jCurrentTimeMillis > j2) {
                    LJ(jCurrentTimeMillis - j2, "watch_live_duration");
                    LIZLLL("duration", String.valueOf(jCurrentTimeMillis - this.n));
                }
            }
            LiveRoomAPMConfig liveRoomAPMConfig = this.e;
            int i = liveRoomAPMConfig.LIZLLL;
            if (i == 2 || (i == 1 && !zIsUserExit)) {
                int i2 = liveRoomAPMConfig.LJIIJ;
                if (i2 == 2 || (i2 == 1 && !zIsUserExit)) {
                    LIZLLL("trace", Log.getStackTraceString(new Exception()));
                }
                APMEvent.Level level2 = APMEvent.Level.I;
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append("upload events by exit room=");
                sb4.append(hashCode());
                LIZJ(APMEventCreator.create(level2, StringBuilderCache.release(sb4)));
                DataCenter dataCenter = this.f2725m;
                if (dataCenter == null) {
                    map = Collections.emptyMap();
                } else {
                    map = new HashMap<>();
                    if (C1756906nc.LJFF() != null) {
                        C1756906nc.LJFF().LIZJ(dataCenter, ReplayEpisodeLog.class, map);
                    }
                }
                LIZIZ(map);
                LJI(map, this.b);
                LJIIIZ(this.d, this.b);
                if (C914880Zo3.LIZ()) {
                    C929660aBt c929660aBtLIZ = C929670aBu.LIZ("ttlive_vs_apm_exit", LiveTracingMonitor.EventModule.vs.getName());
                    c929660aBtLIZ.LJ = "webcast_client_room_apm";
                    c929660aBtLIZ.LJI = this.i;
                    c929660aBtLIZ.LJII = this.k;
                    c929660aBtLIZ.LJIIIIZZ = String.valueOf(((IUserService) ServiceManager.getService(IUserService.class)).user().getCurrentUserIdStr());
                    C2237351Cao traceMeta = c929660aBtLIZ.LIZ();
                    JSONObject jSONObject = this.c;
                    JSONObject jSONObject2 = this.a;
                    JSONObject jSONObject3 = this.b;
                    Intrinsics.checkNotNullParameter(traceMeta, "traceMeta");
                    TraceMonitor.LJI(traceMeta, jSONObject, jSONObject2, jSONObject3);
                } else {
                    LiveTracingMonitor.LIZLLL("ttlive_vs_apm_exit", LiveTracingMonitor.EventModule.vs, LiveTracingMonitor.EventType.BUSSINESS_API_CALL, this.c, this.a, this.b);
                }
                this.b = new JSONObject();
                this.a = new JSONObject();
                ((ArrayList) this.d).clear();
                C928300a9h c928300a9h2 = this.f;
                c928300a9h2.LIZJ = false;
                c928300a9h2.LIZIZ = false;
                c928300a9h2.LIZLLL = false;
                c928300a9h2.LIZ = false;
                c928300a9h2.LJ = false;
            }
        }
    }

    public C928280a9f(Bundle bundle, Fragment fragment, String str, String str2, C18365071c c18365071c, DataCenter dataCenter, LiveRoomAPMConfig liveRoomAPMConfig) {
        WeakHandler weakHandler = new WeakHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper(), this.o);
        QmiHandler.setName2(weakHandler, "ReplayEpisodeAPMMonitor_<init>_mHandler");
        this.p = weakHandler;
        this.a = new JSONObject();
        this.b = new JSONObject();
        this.c = new JSONObject();
        this.d = new ArrayList();
        this.f = new C928300a9h();
        this.g = bundle == null ? Bundle.EMPTY : bundle;
        this.l = c18365071c;
        this.f2725m = dataCenter;
        this.e = liveRoomAPMConfig;
        if (liveRoomAPMConfig.LIZ) {
            this.h = str;
            this.j = str2;
            LIZJ(APMEventCreator.create(APMEvent.Level.I, "monitor start"));
            if (fragment != null) {
                c18365071c.LJ.observe(fragment, new AObjectS160S0100000_22(this, 265));
                c18365071c.LIZIZ.observe(fragment, new AObjectS160S0100000_22(this, 266), true);
                c18365071c.LJFF.observe(fragment, new AObjectS160S0100000_22(this, 267));
                c18365071c.LJJ.observe(fragment, new AObjectS160S0100000_22(this, 268));
                c18365071c.LJIIJJI.observe(fragment, new AObjectS160S0100000_22(this, 269));
                c18365071c.LJJI.observe(fragment, new AObjectS160S0100000_22(this, 270));
                c18365071c.LJII.observe(fragment, new AObjectS160S0100000_22(this, 271));
                c18365071c.LJIIL.observe(fragment, new AObjectS160S0100000_22(this, 272));
            }
        }
    }
}
