package X;

import Y.AObjectS160S0100000_22;
import android.os.Bundle;
import android.os.Message;
import android.text.TextUtils;
import android.util.Log;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.monitor.LiveTracingMonitor;
import com.bytedance.android.live.core.monitor.trace.TraceMonitor;
import com.bytedance.android.live.livepullstream.api.apm.APMEvent;
import com.bytedance.android.live.livepullstream.api.apm.APMEventCreator;
import com.bytedance.android.live.platformplayer.utils.RoomBaseSessionExtKt;
import com.bytedance.android.live.room.apm.ILiveRoomAPMMonitor;
import com.bytedance.android.live.room.apm.ILiveRoomAPMTraceMonitor;
import com.bytedance.android.live.room.apm.IRoomEnterExtensionMonitor;
import com.bytedance.android.livesdk.chatroom.event.ApmTraceEvent;
import com.bytedance.android.livesdk.chatroom.room.LiveZygoteEventHub;
import com.bytedance.android.livesdk.chatroom.room.apm.RoomExitExtensionMonitor;
import com.bytedance.android.livesdk.log.MiddlewareLiveLogger;
import com.bytedance.android.livesdk.log.filter.ILiveLogFilter;
import com.bytedance.android.livesdk.room.api.IRoomLifecycleObserver;
import com.bytedance.android.livesdk.room.data.EndReason;
import com.bytedance.android.livesdk.room.data.EnterExtra;
import com.bytedance.android.livesdk.room.data.RoomError;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdkapi.depend.handler.WeakHandler;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.model.LiveRoomAPMConfig;
import com.bytedance.android.livesdkapi.roomplayer.IRoomEventHub;
import com.bytedance.android.logsdk.format.Spm;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import com.ss.android.ugc.aweme.setting.LivePhotoEditExperiments;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0a9d, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C928260a9d implements IRoomLifecycleObserver, ILiveRoomAPMMonitor {
    public Bundle a;
    public String b;
    public String c;
    public String d;
    public String e;
    public final IRoomEventHub f;
    public final LiveZygoteEventHub g;
    public JSONObject h;
    public JSONObject i;
    public JSONObject j;
    public List<APMEvent> k;
    public final LiveRoomAPMConfig l;

    /* renamed from: m, reason: collision with root package name */
    public final IRoomEnterExtensionMonitor f2723m;
    public RoomExitExtensionMonitor n;
    public final ILiveRoomAPMTraceMonitor o;
    public Map<String, String> p = Collections.emptyMap();
    public C928310a9i q = new C928310a9i();
    public int r = 0;
    public int s = 0;

    /* renamed from: t, reason: collision with root package name */
    public long f2724t = 0;
    public WeakHandler.IHandler u = new WeakHandler.IHandler() { // from class: X.0a9e
        @Override // com.bytedance.android.livesdkapi.depend.handler.WeakHandler.IHandler
        public final void handleMsg(Message message) {
            if (message.what == 2) {
                this.a.LIZIZ(APMEventCreator.create(APMEvent.Level.E, "enter room timeout"));
                JSONObject jSONObject = this.a.j;
                if (jSONObject != null) {
                    if (jSONObject.opt("network_status") == null) {
                        this.a.LIZ("network_status", "time_out");
                    }
                    if (this.a.j.opt("player_status") == null) {
                        this.a.LIZ("player_status", "time_out");
                    }
                }
                C928260a9d c928260a9d = this.a;
                C928310a9i c928310a9i = c928260a9d.q;
                c928310a9i.LIZ = true;
                c928310a9i.LIZIZ = true;
                c928310a9i.LIZJ = true;
                c928260a9d.LJII(1, "enter room timeout");
            }
        }
    };
    public final WeakHandler v;

    @Override // com.bytedance.android.livesdk.room.api.IRoomLifecycleObserver
    public final String businessTypeV2() {
        return "LiveRoomAPMMonitor";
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
    public final void onRoomPrepareV2() {
    }

    public final long LJ() {
        Bundle bundle = this.a;
        if (bundle == null) {
            return 0L;
        }
        Long lValueOf = Long.valueOf(bundle.getLong("live.intent.extra.EXTRA_BEGIN_START_ACTIVITY_TIME", 0L));
        if (lValueOf.longValue() > 0) {
            return lValueOf.longValue();
        }
        Long lValueOf2 = Long.valueOf(this.a.getLong("live.intent.extra.EXTRA_ACTIVITY_ON_CREATE_TIME", 0L));
        if (lValueOf2.longValue() > 0) {
            return lValueOf2.longValue();
        }
        return this.a.getLong("live.intent.extra.EXTRA_ENTER_ROOM_STAR_TIME", 0L);
    }

    public final void LJI() {
        LIZIZ(APMEventCreator.create(APMEvent.Level.I, "first frame ready x"));
        LIZJ("point_finish_first_frame_time", String.valueOf(System.currentTimeMillis()));
        long jCurrentTimeMillis = System.currentTimeMillis() - LJ();
        if (LJ() > 0 && jCurrentTimeMillis < this.l.LIZJ) {
            LIZLLL(jCurrentTimeMillis, "start_to_first_frame_cost");
        }
        LIZ("player_status", "success");
        this.q.LIZIZ = true;
        LJII(0, "");
    }

    @Override // com.bytedance.android.livesdk.room.api.IRoomLifecycleObserver
    public final void onRoomPreloadV2(Room room) {
        this.e = room.getEnterLogId();
        this.b = room.getIdStr();
        this.d = room.getOwnerUserIdString();
    }

    public final void LIZIZ(APMEvent aPMEvent) {
        String message;
        String message2;
        List<String> list = this.l.LJIIIIZZ;
        if (list == null || !list.contains(aPMEvent.getKey())) {
            if (((LinkedList) this.k).size() > this.l.LJIIIZ) {
                ((LinkedList) this.k).remove(0);
            }
            ((LinkedList) this.k).add(aPMEvent);
            if (aPMEvent.getLevel() == APMEvent.Level.E) {
                if (this.l.LJII) {
                    Spm spmObtain = Spm.obtain();
                    spmObtain.businessId(String.valueOf(this.b));
                    spmObtain.addArg("user_id", String.valueOf(this.c));
                    spmObtain.result(LivePhotoEditExperiments.DEFAULT);
                    spmObtain.addArg("tag", "LiveRoomMonitor");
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
            if (!this.l.LJI) {
                return;
            }
            Spm spmObtain2 = Spm.obtain();
            spmObtain2.businessId(String.valueOf(this.b));
            spmObtain2.addArg("user_id", String.valueOf(this.c));
            spmObtain2.result(CameraPositionSearchWaitTime.DEFAULT);
            spmObtain2.addArg("tag", "LiveRoomMonitor");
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
        LJIIIIZZ(str, str2, this.j);
    }

    public final void LIZJ(String str, String str2) {
        LJIIIIZZ(str, str2, this.i);
    }

    public final void LIZLLL(long j, String str) {
        JSONObject jSONObject = this.h;
        if (jSONObject != null) {
            try {
                jSONObject.put(str, j);
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.b.a.li.ch.r.apm.liv89", "safalon", "org/json/JSONException", ProfileManager.VERSION);
            }
        }
    }

    public static void LJFF(Map map, JSONObject jSONObject) throws JSONException {
        if (map != null && jSONObject != null && !map.isEmpty()) {
            for (Map.Entry entry : map.entrySet()) {
                try {
                    jSONObject.put((String) entry.getKey(), entry.getValue());
                } catch (JSONException e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.li.ch.r.apm.liv89", "matj", "org/json/JSONException", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                }
            }
        }
    }

    public final void LJIIIZ(List<APMEvent> list, JSONObject jSONObject) throws JSONException {
        if (list != null && jSONObject != null) {
            try {
                JSONArray jSONArray = new JSONArray();
                Iterator<APMEvent> it = list.iterator();
                while (it.hasNext()) {
                    jSONArray.put(it.next().toJSONObject());
                }
                jSONObject.put("event_list", jSONArray.toString());
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.li.ch.r.apm.liv89", "sin1apmetj", "java/lang/Exception", ProfileManager.VERSION);
                LJIIIIZZ("event_list_error", e.getMessage(), jSONObject);
            }
        }
    }

    @Override // com.bytedance.android.livesdk.room.api.IRoomLifecycleObserver
    public final void onRoomEnterV2(Room room, EnterExtra enterExtra) {
        this.e = room.getEnterLogId();
        this.b = room.getIdStr();
        this.d = room.getOwnerUserIdString();
        APMEvent.Level level = APMEvent.Level.I;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("log_id=");
        sb.append(room.getEnterLogId());
        LIZIZ(APMEventCreator.create(level, "room/enter request success", StringBuilderCache.release(sb)));
        LIZLLL(System.currentTimeMillis() - LJ(), "start_to_entered_cost");
        LIZJ("anchor_tab_type", String.valueOf(room.getAnchorTabType()));
        LIZJ("room_auth", String.valueOf(room.getRoomAuthStatus()));
        LIZJ("enter_room_log_id", room.getEnterLogId());
        long jOptLong = this.i.optLong("point_start_request_time", -1L);
        LIZJ("point_finish_request_time", String.valueOf(System.currentTimeMillis()));
        long jCurrentTimeMillis = System.currentTimeMillis() - jOptLong;
        if (jOptLong > 0 && jCurrentTimeMillis < this.l.LIZJ) {
            LIZLLL(jCurrentTimeMillis, "enter_request_start_to_end_cost");
        }
        LIZ("network_status", "success");
        this.f2724t = System.currentTimeMillis();
        this.q.LIZ = true;
        LJII(0, "");
    }

    public C928260a9d(AbstractC904960ZVj abstractC904960ZVj, LiveRoomAPMConfig liveRoomAPMConfig) {
        Fragment fragmentInvoke;
        WeakHandler weakHandler = new WeakHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper(), this.u);
        QmiHandler.setName2(weakHandler, "LiveRoomAPMMonitor_<init>_mHandler");
        this.v = weakHandler;
        Bundle bundle = abstractC904960ZVj.LIZIZ;
        this.a = bundle == null ? Bundle.EMPTY : bundle;
        LiveZygoteEventHub liveZygoteEventHub = abstractC904960ZVj.LJ;
        this.g = liveZygoteEventHub;
        IRoomEventHub playerEventHub = RoomBaseSessionExtKt.getPlayerEventHub(abstractC904960ZVj);
        this.f = playerEventHub;
        this.h = new JSONObject();
        this.i = new JSONObject();
        this.j = new JSONObject();
        this.k = new LinkedList();
        this.l = liveRoomAPMConfig;
        this.f2723m = abstractC904960ZVj.LJJIZ;
        this.o = abstractC904960ZVj.LJJJ;
        if (liveRoomAPMConfig.LIZ) {
            this.b = String.valueOf(abstractC904960ZVj.LJIIL);
            this.c = abstractC904960ZVj.LJIILJJIL;
            LIZIZ(APMEventCreator.create(APMEvent.Level.I, "monitor start"));
            Function0<? extends Fragment> function0 = abstractC904960ZVj.LJJIJL;
            if (function0 != null && (fragmentInvoke = function0.invoke()) != null && playerEventHub != null) {
                playerEventHub.getPlayerMediaError().observe(fragmentInvoke, new AObjectS160S0100000_22(this, 71));
                if (playerEventHub.getFirstFrame().getValue().booleanValue()) {
                    LJI();
                }
                playerEventHub.getFirstFrame().observe(fragmentInvoke, new AObjectS160S0100000_22(this, 72));
                playerEventHub.getPlaying().observe(fragmentInvoke, new AObjectS160S0100000_22(this, 73));
                playerEventHub.getReset().observe(fragmentInvoke, new AObjectS160S0100000_22(this, 74));
                liveZygoteEventHub.getEnterFailed().observe(fragmentInvoke, new AObjectS160S0100000_22(this, 75));
                liveZygoteEventHub.LJJIIZ.observe(fragmentInvoke, new AObjectS160S0100000_22(this, 76));
                liveZygoteEventHub.LJJIIJZLJL.observe(fragmentInvoke, new AObjectS160S0100000_22(this, 77));
                liveZygoteEventHub.LJIIJ.observe(fragmentInvoke, new AObjectS160S0100000_22(this, 78));
                liveZygoteEventHub.LJII.observe(fragmentInvoke, new AObjectS160S0100000_22(this, 64));
                liveZygoteEventHub.LJIIIIZZ.observe(fragmentInvoke, new AObjectS160S0100000_22(this, 65));
                liveZygoteEventHub.LJIIIZ.observe(fragmentInvoke, new AObjectS160S0100000_22(this, 66));
                liveZygoteEventHub.LIZ.observe(fragmentInvoke, new AObjectS160S0100000_22(this, 67));
                liveZygoteEventHub.LIZJ.observe(fragmentInvoke, new AObjectS160S0100000_22(this, 68));
                liveZygoteEventHub.LJJIJ.observe(fragmentInvoke, new AObjectS160S0100000_22(this, 69));
                liveZygoteEventHub.getApmEvent().observe(fragmentInvoke, new AObjectS160S0100000_22(this, 70));
            }
        }
    }

    public final void LJII(int i, String str) {
        C928310a9i c928310a9i = this.q;
        if (c928310a9i.LIZIZ && c928310a9i.LIZJ && c928310a9i.LIZ) {
            QmiHandler.removeMessages2(this.v, 2);
            if (this.r > 0) {
                return;
            }
            HashMap map = new HashMap();
            ILiveLogFilter filter = MiddlewareLiveLogger.inst().getFilter(C274780Aj3.class);
            ILiveLogFilter filter2 = MiddlewareLiveLogger.inst().getFilter(Room.class);
            if (filter != null) {
                filter.filter(map);
            }
            if (filter2 != null) {
                filter2.filter(map);
            }
            long jLJ = LJ();
            long jCurrentTimeMillis = System.currentTimeMillis() - jLJ;
            if (jLJ > 0 && jCurrentTimeMillis < this.l.LIZJ) {
                LIZJ("duration", String.valueOf(jCurrentTimeMillis));
                LIZLLL(jCurrentTimeMillis, "start_to_total_ready_cost");
                LIZIZ(APMEventCreator.create(APMEvent.Level.I, "enter_start", jLJ));
            }
            LIZ("status_code", String.valueOf(i));
            LIZ("preview_extra", this.a.getString("live.intent.extra.preview_trace_extra", ""));
            APMEvent.Level level = APMEvent.Level.I;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("enter_code=");
            sb.append(i);
            sb.append(", desc=");
            sb.append(str);
            sb.append(", total cost=");
            sb.append(jCurrentTimeMillis);
            LIZIZ(APMEventCreator.create(level, "enter_finish", StringBuilderCache.release(sb)));
            LJIIIZ(this.k, this.i);
            this.p = new HashMap(map);
            LJFF(map, this.i);
            String strValueOf = null;
            if (C914880Zo3.LIZ()) {
                C929660aBt c929660aBtLIZ = C929670aBu.LIZ("ttlive_room_apm_enter", LiveTracingMonitor.EventModule.ROOM_APM.getName());
                c929660aBtLIZ.LJ = "webcast_client_room_apm";
                c929660aBtLIZ.LJIIIZ = Integer.valueOf(i);
                c929660aBtLIZ.LJIIJ = str;
                c929660aBtLIZ.LJI = this.b;
                c929660aBtLIZ.LJIIIIZZ = C1423605ax.LIZ();
                c929660aBtLIZ.LJII = this.d;
                c929660aBtLIZ.LIZLLL = this.e;
                C2237351Cao traceMeta = c929660aBtLIZ.LIZ();
                JSONObject jSONObject = this.j;
                JSONObject jSONObject2 = this.h;
                JSONObject jSONObject3 = this.i;
                Intrinsics.checkNotNullParameter(traceMeta, "traceMeta");
                TraceMonitor.LJI(traceMeta, jSONObject, jSONObject2, jSONObject3);
                if (!C04OR.LIZ.getValue().LIZJ) {
                    LiveTracingMonitor.LJII("ttlive_room_apm_stats", null, null, null);
                }
            } else {
                LiveTracingMonitor.LIZIZ("ttlive_room_apm_enter", LiveTracingMonitor.EventModule.ROOM_APM, LiveTracingMonitor.EventType.BUSSINESS_API_CALL, i, str, this.j, this.h, this.i);
            }
            this.h = new JSONObject();
            this.i = new JSONObject();
            ((LinkedList) this.k).clear();
            this.r++;
            IRoomEnterExtensionMonitor iRoomEnterExtensionMonitor = this.f2723m;
            if (iRoomEnterExtensionMonitor != null) {
                iRoomEnterExtensionMonitor.markEnterUpload4EnterMonitor();
                strValueOf = this.f2723m.getSid();
            }
            if (TextUtils.isEmpty(strValueOf)) {
                strValueOf = String.valueOf(System.currentTimeMillis());
            }
            RoomExitExtensionMonitor roomExitExtensionMonitor = new RoomExitExtensionMonitor(strValueOf);
            this.n = roomExitExtensionMonitor;
            roomExitExtensionMonitor.markEnterUpload4ExitMonitor(this.b, this.c);
        }
    }

    public final void LJIIIIZZ(String str, String str2, JSONObject jSONObject) throws JSONException {
        if (jSONObject != null) {
            try {
                jSONObject.put(str, str2);
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.b.a.li.ch.r.apm.liv89", "safastr", "org/json/JSONException", ProfileManager.VERSION);
            }
        }
    }

    @Override // com.bytedance.android.livesdk.room.api.IRoomLifecycleObserver
    public final void onRoomExitV2(long j, String str, boolean z, Room room, RoomError roomError, EndReason endReason) throws JSONException {
        int errorCode;
        APMEvent.Level level;
        ILiveRoomAPMTraceMonitor iLiveRoomAPMTraceMonitor;
        List list;
        if (!Boolean.TRUE.equals(this.g.LIZ.getValue()) || this.s > 0) {
            return;
        }
        QmiHandler.removeMessages2(this.v, 2);
        if (endReason != null) {
            LIZ("exit_code", C04SL.LIZ.getEnterRoomErrorCode(endReason));
        } else {
            LIZ("exit_code", "unknown");
        }
        if (this.g.getEnterFailed().getValue() != null && !TextUtils.isEmpty(this.g.getEnterFailed().getValue().getLogId())) {
            LIZJ("enter_room_log_id", this.g.getEnterFailed().getValue().getLogId());
        }
        if (endReason instanceof EndReason.PLAYER_ERROR) {
            RxBus.LIZJ().LIZ(new ApmTraceEvent("enter_error", "msg: ttplayer init failed"));
        } else if (endReason instanceof EndReason.ENTER_FAILED) {
            RxBus rxBusLIZJ = RxBus.LIZJ();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("code: ");
            if (roomError.getErrorCode() > 0) {
                errorCode = roomError.getErrorCode();
            } else {
                errorCode = 103;
            }
            sb.append(errorCode);
            sb.append(", msg: ");
            sb.append(roomError.LIZJ);
            rxBusLIZJ.LIZ(new ApmTraceEvent("enter_error,", StringBuilderCache.release(sb)));
        }
        String stackTraceString = "";
        if (this.r == 0) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("roomId=");
            sb2.append(j);
            sb2.append(",userId=");
            sb2.append(str);
            sb2.append(", error=");
            sb2.append(roomError);
            sb2.append(", exit_error_ms=");
            sb2.append(roomError.LIZJ);
            String strRelease = StringBuilderCache.release(sb2);
            if (!TextUtils.isEmpty(roomError.LIZJ)) {
                endReason.getClass();
                if (!TextUtils.equals(endReason.getClass().getSimpleName(), "STOP_WITHOUT_RELEASE_PLAYER")) {
                    try {
                        stackTraceString = Log.getStackTraceString(new Throwable());
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.b.a.li.ch.r.apm.liv89", "oroexiv2", "java/lang/Exception", ProfileManager.VERSION);
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("apm getStackTraceString error: ");
                        sb3.append(e.getMessage());
                        ALogger.i("LiveRoomMonitor", StringBuilderCache.release(sb3));
                    }
                    strRelease = strRelease + ", reason=" + roomError.LJ + ", trace=" + stackTraceString;
                }
            }
            LIZIZ(APMEventCreator.create(APMEvent.Level.E, "abnormal exit room", strRelease));
            C928310a9i c928310a9i = this.q;
            c928310a9i.LIZ = true;
            c928310a9i.LIZIZ = true;
            c928310a9i.LIZJ = true;
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append(roomError.LIZJ);
            sb4.append(" ");
            sb4.append(C04SL.LIZ.getEnterRoomErrorCode(roomError.LJ));
            LJII(2, StringBuilderCache.release(sb4));
        } else {
            C04SL c04sl = C04SL.LIZ;
            boolean zIsUserExit = c04sl.isUserExit(roomError.LJ);
            StringBuilder sb5 = StringBuilderCache.get();
            sb5.append("error=");
            sb5.append(roomError);
            sb5.append(", exit_error_ms=");
            sb5.append(roomError.LIZJ);
            sb5.append(", reason=");
            sb5.append(roomError.LJ);
            sb5.append(", endCode=");
            sb5.append(roomError.LJII);
            String strRelease2 = StringBuilderCache.release(sb5);
            if (!TextUtils.isEmpty(roomError.LJFF)) {
                StringBuilder sb6 = StringBuilderCache.get();
                sb6.append(strRelease2);
                sb6.append(", sourceKey=");
                sb6.append(roomError.LJFF);
                strRelease2 = StringBuilderCache.release(sb6);
            }
            if (!TextUtils.isEmpty(roomError.LJI)) {
                StringBuilder sb7 = StringBuilderCache.get();
                sb7.append(strRelease2);
                sb7.append(", sourceValue=");
                sb7.append(roomError.LJI);
                strRelease2 = StringBuilderCache.release(sb7);
            }
            if (!TextUtils.isEmpty(roomError.LJIIIIZZ)) {
                StringBuilder sb8 = StringBuilderCache.get();
                sb8.append(strRelease2);
                sb8.append(", playerState=");
                sb8.append(roomError.LJIIIIZZ);
                strRelease2 = StringBuilderCache.release(sb8);
            }
            if (zIsUserExit) {
                level = APMEvent.Level.I;
            } else {
                level = APMEvent.Level.E;
            }
            LIZIZ(APMEventCreator.create(level, "exit room", strRelease2));
            if (!zIsUserExit) {
                StringBuilder sb9 = StringBuilderCache.get();
                sb9.append(roomError.getErrorCode());
                sb9.append("");
                LIZJ("status_code", StringBuilderCache.release(sb9));
                StringBuilder sb10 = StringBuilderCache.get();
                sb10.append(roomError.LIZJ);
                sb10.append(" ");
                sb10.append(c04sl.getEnterRoomErrorCode(roomError.LJ));
                LIZJ("status_msg", StringBuilderCache.release(sb10));
            }
            if (this.f2724t > 0) {
                long jCurrentTimeMillis = System.currentTimeMillis();
                long j2 = this.f2724t;
                if (jCurrentTimeMillis > j2) {
                    LIZLLL(jCurrentTimeMillis - j2, "watch_live_duration");
                    LIZJ("duration", String.valueOf(jCurrentTimeMillis - this.f2724t));
                }
            }
            LiveRoomAPMConfig liveRoomAPMConfig = this.l;
            int i = liveRoomAPMConfig.LIZLLL;
            if (i == 2 || (i == 1 && !zIsUserExit)) {
                int i2 = liveRoomAPMConfig.LJIIJ;
                if (i2 == 2 || (i2 == 1 && !zIsUserExit)) {
                    LIZJ("trace", Log.getStackTraceString(new Exception()));
                }
                APMEvent.Level level2 = APMEvent.Level.I;
                StringBuilder sb11 = StringBuilderCache.get();
                sb11.append("upload events by exit room; hashCode=");
                sb11.append(hashCode());
                LIZIZ(APMEventCreator.create(level2, StringBuilderCache.release(sb11)));
                LJFF(this.p, this.i);
                if (this.k != null && (iLiveRoomAPMTraceMonitor = this.o) != null && (iLiveRoomAPMTraceMonitor.getEventHashMap() instanceof HashMap) && this.l != null) {
                    HashMap map = (HashMap) this.o.getEventHashMap();
                    for (Object obj : map.keySet()) {
                        if ((map.get(obj) instanceof List) && (list = (List) map.get(obj)) != null) {
                            while (list.size() > this.l.LJIIIZ) {
                                list.remove(list.size() - 1);
                            }
                            ((LinkedList) this.k).addAll(list);
                        }
                    }
                }
                LJIIIZ(this.k, this.i);
                if (C914880Zo3.LIZ()) {
                    C929660aBt c929660aBtLIZ = C929670aBu.LIZ("ttlive_room_apm_exit", LiveTracingMonitor.EventModule.ROOM_APM.getName());
                    c929660aBtLIZ.LJ = "webcast_client_room_apm";
                    c929660aBtLIZ.LJI = this.b;
                    c929660aBtLIZ.LJII = this.d;
                    c929660aBtLIZ.LJIIIIZZ = C1423605ax.LIZ();
                    C2237351Cao traceMeta = c929660aBtLIZ.LIZ();
                    JSONObject jSONObject = this.j;
                    JSONObject jSONObject2 = this.h;
                    JSONObject jSONObject3 = this.i;
                    Intrinsics.checkNotNullParameter(traceMeta, "traceMeta");
                    TraceMonitor.LJI(traceMeta, jSONObject, jSONObject2, jSONObject3);
                } else {
                    LiveTracingMonitor.LIZLLL("ttlive_room_apm_exit", LiveTracingMonitor.EventModule.ROOM_APM, LiveTracingMonitor.EventType.BUSSINESS_API_CALL, this.j, this.h, this.i);
                }
                this.i = new JSONObject();
                this.h = new JSONObject();
                ((LinkedList) this.k).clear();
                RoomExitExtensionMonitor roomExitExtensionMonitor = this.n;
                if (roomExitExtensionMonitor != null) {
                    roomExitExtensionMonitor.markExitUpload4ExitMonitor();
                }
            }
        }
        this.s++;
    }
}
