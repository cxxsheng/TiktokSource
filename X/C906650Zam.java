package X;

import Y.AObjectS160S0100000_22;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.OnLifecycleEvent;
import com.bytedance.android.livesdk.player.LivePlayerClient;
import com.bytedance.android.livesdk.player.LivePlayerService;
import com.bytedance.android.livesdk.player.LivePlayerSpmLogger;
import com.bytedance.android.livesdk.player.monitor.LivePlayerExceptionLogger;
import com.bytedance.android.livesdk.player.monitor.LivePlayerVqosLogger;
import com.bytedance.android.livesdk.player.utils.PlayerNetworkUtils;
import com.bytedance.android.livesdkapi.host.ILivePlayerHostService;
import com.bytedance.android.livesdkapi.model.PlayerConfig;
import com.bytedance.android.livesdkapi.model.PlayerTrafficMonitorConfig;
import com.bytedance.android.livesdkapi.roomplayer.IRoomEventHub;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.lancet.JatoBoostLancet;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalLow;
import com.ss.android.ugc.aweme.simradar.lancet.AudioManagerLancet;
import com.ss.android.ugc.aweme.simradar.lancet.LocationManagerLancet;
import com.ss.android.ugc.aweme.video.experiment.PlayerJatoHelper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;
import java.lang.ref.WeakReference;
import java.util.Arrays;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0Zam, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C906650Zam implements InterfaceC907220Zbh {
    public final WeakReference<LivePlayerClient> a;
    public final PlayerTrafficMonitorConfig b;
    public final PlayerConfig c;
    public String d;
    public int e;
    public boolean f;
    public boolean g;
    public String h;
    public boolean i;
    public long j;
    public long k;
    public long l;

    /* renamed from: m, reason: collision with root package name */
    public long f2677m;
    public final C906740Zav n;
    public long o;
    public long p;
    public boolean q;
    public final C906660Zan r;
    public final AObjectS160S0100000_22 s;

    /* renamed from: t, reason: collision with root package name */
    public final AObjectS160S0100000_22 f2678t;
    public final C907240Zbj u;
    public final C906670Zao v;
    public final AObjectS160S0100000_22 w;
    public final AObjectS160S0100000_22 x;
    public final AObjectS160S0100000_22 y;
    public final AObjectS160S0100000_22 z;

    public final String LIZIZ() {
        Context context;
        ILivePlayerHostService iLivePlayerHostServiceHostService = LivePlayerService.INSTANCE.hostService();
        if (iLivePlayerHostServiceHostService != null && (context = iLivePlayerHostServiceHostService.context()) != null) {
            String strLIZIZ = PlayerNetworkUtils.LIZIZ(context);
            if (!(!Intrinsics.areEqual(strLIZIZ, "")) || strLIZIZ == null) {
                return "unknown";
            }
            return strLIZIZ;
        }
        return "error_application";
    }

    public final long LIZJ() {
        Map<String, String> liveStreamBaseInfo;
        String str;
        LivePlayerClient livePlayerClient = this.a.get();
        if (livePlayerClient != null && (liveStreamBaseInfo = livePlayerClient.getLiveStreamBaseInfo()) != null && (str = liveStreamBaseInfo.get("download_size")) != null) {
            return Long.parseLong(str);
        }
        return 0L;
    }

    public final void LJFF(String msg) {
        C905720ZYh livePlayerLogger$live_player_impl_release;
        LivePlayerSpmLogger livePlayerSpmLogger;
        Intrinsics.checkNotNullParameter(msg, "msg");
        LivePlayerClient livePlayerClient = this.a.get();
        if (livePlayerClient != null && (livePlayerLogger$live_player_impl_release = livePlayerClient.getLivePlayerLogger$live_player_impl_release()) != null && (livePlayerSpmLogger = livePlayerLogger$live_player_impl_release.LIZJ) != null) {
            livePlayerSpmLogger.logPlayerMonitor(msg, null);
        }
    }

    /* JADX WARN: Type inference failed for: r0v12, types: [X.0Zbj] */
    /* JADX WARN: Type inference failed for: r0v13, types: [X.0Zao] */
    /* JADX WARN: Type inference failed for: r0v9, types: [X.0Zan] */
    public C906650Zam(WeakReference<LivePlayerClient> client) {
        Intrinsics.checkNotNullParameter(client, "client");
        this.a = client;
        LivePlayerService livePlayerService = LivePlayerService.INSTANCE;
        this.b = (PlayerTrafficMonitorConfig) livePlayerService.getConfig(PlayerTrafficMonitorConfig.class);
        this.c = (PlayerConfig) livePlayerService.getConfig(PlayerConfig.class);
        this.d = "";
        this.e = -1;
        this.h = "";
        this.n = new C906740Zav();
        this.r = new ByteXGenericLifecycleObserver() { // from class: X.0Zan
            @Override // androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                if (event == Lifecycle.Event.ON_START) {
                    onAppForeground();
                } else if (event == Lifecycle.Event.ON_STOP) {
                    onAppBackground();
                }
            }

            @OnLifecycleEvent(Lifecycle.Event.ON_STOP)
            public final void onAppBackground() {
                IRoomEventHub eventHub;
                MutableLiveData<Boolean> startPullStream;
                LivePlayerClient livePlayerClient = this.a.a.get();
                if (livePlayerClient != null && (eventHub = livePlayerClient.getEventHub()) != null && (startPullStream = eventHub.getStartPullStream()) != null && Intrinsics.areEqual(startPullStream.getValue(), Boolean.TRUE)) {
                    this.a.LJI(5, "app_bg", true);
                }
            }

            @OnLifecycleEvent(Lifecycle.Event.ON_START)
            public final void onAppForeground() {
                IRoomEventHub eventHub;
                MutableLiveData<Boolean> startPullStream;
                LivePlayerClient livePlayerClient = this.a.a.get();
                if (livePlayerClient != null && (eventHub = livePlayerClient.getEventHub()) != null && (startPullStream = eventHub.getStartPullStream()) != null && Intrinsics.areEqual(startPullStream.getValue(), Boolean.TRUE)) {
                    C906650Zam c906650Zam = this.a;
                    if (c906650Zam.f) {
                        c906650Zam.LJI(4, "app_fg", false);
                    } else {
                        c906650Zam.LJI(-1, "app_fg", false);
                    }
                }
            }
        };
        this.s = new AObjectS160S0100000_22(this, 156);
        this.f2678t = new AObjectS160S0100000_22(this, 157);
        this.u = new BroadcastReceiver() { // from class: X.0Zbj
            public AsyncContext _async_context;

            @Override // android.content.BroadcastReceiver
            public final void onReceive(Context context, Intent intent) {
                boolean zReplay = CallbackContextCarrier.replay(this._async_context);
                try {
                    LIZ(intent);
                } finally {
                    CallbackContextCarrier.restore(zReplay);
                }
            }

            public final void LIZ(Intent intent) throws JSONException {
                String action;
                LivePlayerClient livePlayerClient;
                IRoomEventHub eventHub;
                MutableLiveData<Boolean> startPullStream;
                AudioManagerLancet.dealWithVolumeChangedActionReceive(intent);
                LocationManagerLancet.dealWithLocationEnableChanged(intent);
                if (!AppMonitor.INSTANCE.isAppBackground()) {
                    if (intent != null) {
                        if (!JatoBoostLancet.ignoreActionList.contains(intent.getAction()) && JatoBoostLancet.isEnable("onBroadcastReceiverReceive")) {
                            PlayerJatoHelper.onReceiverReceive();
                        }
                        action = intent.getAction();
                    }
                    action = null;
                } else if (intent != null) {
                    action = intent.getAction();
                } else {
                    action = null;
                }
                if (Intrinsics.areEqual(action, "android.net.conn.CONNECTIVITY_CHANGE") && (livePlayerClient = this.LIZ.a.get()) != null && (eventHub = livePlayerClient.getEventHub()) != null && (startPullStream = eventHub.getStartPullStream()) != null && Intrinsics.areEqual(startPullStream.getValue(), Boolean.TRUE)) {
                    C906650Zam c906650Zam = this.LIZ;
                    String strLIZIZ = c906650Zam.LIZIZ();
                    if (!Intrinsics.areEqual(strLIZIZ, c906650Zam.h)) {
                        c906650Zam.h = strLIZIZ;
                        c906650Zam.LIZ("nt_change", true);
                    }
                }
            }
        };
        this.v = new C906780Zaz() { // from class: X.0Zao
            @Override // X.InterfaceC906790Zb0
            public final void LIZ(Intent intent) throws JSONException {
                String action;
                LivePlayerClient livePlayerClient;
                IRoomEventHub eventHub;
                MutableLiveData<Boolean> startPullStream;
                if (intent != null) {
                    action = intent.getAction();
                } else {
                    action = null;
                }
                if (Intrinsics.areEqual(action, "android.net.conn.CONNECTIVITY_CHANGE") && (livePlayerClient = this.LIZ.a.get()) != null && (eventHub = livePlayerClient.getEventHub()) != null && (startPullStream = eventHub.getStartPullStream()) != null && Intrinsics.areEqual(startPullStream.getValue(), Boolean.TRUE)) {
                    C906650Zam c906650Zam = this.LIZ;
                    String strLIZIZ = c906650Zam.LIZIZ();
                    if (!Intrinsics.areEqual(strLIZIZ, c906650Zam.h)) {
                        c906650Zam.h = strLIZIZ;
                        c906650Zam.LIZ("nt_change", true);
                    }
                }
            }
        };
        this.w = new AObjectS160S0100000_22(this, BalanceExecutionNormalLow.ID);
        this.x = new AObjectS160S0100000_22(this, 158);
        this.y = new AObjectS160S0100000_22(this, 161);
        this.z = new AObjectS160S0100000_22(this, 159);
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0045  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final org.json.JSONObject LJ(org.json.JSONObject r5) throws org.json.JSONException {
        /*
            r4 = this;
            if (r5 != 0) goto L88
            java.lang.ref.WeakReference<com.bytedance.android.livesdk.player.LivePlayerClient> r0 = r4.a
            java.lang.Object r0 = r0.get()
            com.bytedance.android.livesdk.player.LivePlayerClient r0 = (com.bytedance.android.livesdk.player.LivePlayerClient) r0
            if (r0 == 0) goto L82
            X.0ZYh r0 = r0.getLivePlayerLogger$live_player_impl_release()
            if (r0 == 0) goto L82
            X.0ZYo r0 = r0.LJFF
            if (r0 == 0) goto L82
            org.json.JSONObject r3 = r0.LJIIIIZZ()
            if (r3 == 0) goto L82
        L1c:
            java.lang.String r1 = "traffic_session_id"
            java.lang.String r0 = r4.d
            r3.put(r1, r0)
            java.lang.String r1 = r4.LIZIZ()
            java.lang.String r0 = "traffic_state_nt"
            r3.put(r0, r1)
            java.lang.String r1 = "traffic_state_bg"
            boolean r0 = r4.g
            r3.put(r1, r0)
            java.lang.String r1 = "traffic_state_type"
            int r0 = r4.e
            r3.put(r1, r0)
            java.lang.String r2 = "traffic_state_total_traffic"
            long r0 = r4.LIZJ()
            r3.put(r2, r0)
        L43:
            if (r5 != 0) goto L81
            java.lang.ref.WeakReference<com.bytedance.android.livesdk.player.LivePlayerClient> r0 = r4.a
            java.lang.Object r0 = r0.get()
            com.bytedance.android.livesdk.player.LivePlayerClient r0 = (com.bytedance.android.livesdk.player.LivePlayerClient) r0
            java.lang.String r2 = ""
            if (r0 == 0) goto L5f
            java.util.Map r1 = r0.getLiveStreamBaseInfo()
            if (r1 == 0) goto L5f
            java.lang.String r0 = "play_url"
            java.lang.Object r1 = r1.get(r0)
            if (r1 != 0) goto L60
        L5f:
            r1 = r2
        L60:
            java.lang.String r0 = "cdn_play_url"
            r3.put(r0, r1)
            java.lang.ref.WeakReference<com.bytedance.android.livesdk.player.LivePlayerClient> r0 = r4.a
            java.lang.Object r0 = r0.get()
            com.bytedance.android.livesdk.player.LivePlayerClient r0 = (com.bytedance.android.livesdk.player.LivePlayerClient) r0
            java.lang.String r1 = "live_vv_session_id"
            if (r0 == 0) goto L7e
            java.util.Map r0 = r0.getLiveStreamBaseInfo()
            if (r0 == 0) goto L7e
            java.lang.Object r0 = r0.get(r1)
            if (r0 == 0) goto L7e
            r2 = r0
        L7e:
            r3.put(r1, r2)
        L81:
            return r3
        L82:
            org.json.JSONObject r3 = new org.json.JSONObject
            r3.<init>()
            goto L43
        L88:
            r3 = r5
            goto L1c
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C906650Zam.LJ(org.json.JSONObject):org.json.JSONObject");
    }

    @Override // X.InterfaceC907220Zbh
    public final void LIZLLL(long j) throws JSONException {
        long j2;
        String str;
        C905720ZYh livePlayerLogger$live_player_impl_release;
        LivePlayerExceptionLogger livePlayerExceptionLogger;
        C905720ZYh livePlayerLogger$live_player_impl_release2;
        LivePlayerVqosLogger livePlayerVqosLogger;
        if (j % this.b.getAppLogKeepAliveInterval() == 0) {
            long jLIZJ = LIZJ();
            long j3 = jLIZJ - this.o;
            this.o = jLIZJ;
            JSONObject jSONObjectLJ = LJ(null);
            jSONObjectLJ.put("keep_alive_traffic_from_last", j3);
            jSONObjectLJ.put("event_type", "keep-alive");
            StringBuilder sb = StringBuilderCache.get();
            sb.append("[keep-alive]: traffic from last: ");
            sb.append(j3);
            LJFF(StringBuilderCache.release(sb));
            LivePlayerClient livePlayerClient = this.a.get();
            if (livePlayerClient != null && (livePlayerLogger$live_player_impl_release2 = livePlayerClient.getLivePlayerLogger$live_player_impl_release()) != null && (livePlayerVqosLogger = livePlayerLogger$live_player_impl_release2.LIZIZ) != null) {
                livePlayerVqosLogger.LIZLLL("live_player_traffic_event", jSONObjectLJ, null);
            }
            C906740Zav c906740Zav = this.n;
            if (c906740Zav.LIZIZ) {
                if (!Intrinsics.areEqual(c906740Zav.LIZ, "wifi")) {
                    j2 = (this.j + jLIZJ) - this.n.LIZLLL;
                } else {
                    j2 = this.j;
                }
                float f = 1024;
                if ((j2 / f) / f > this.b.getMaxTrafficBeforeNotify()) {
                    str = "app_bg_mobile_exceed";
                } else {
                    return;
                }
            } else {
                if (!Intrinsics.areEqual(c906740Zav.LIZ, "wifi")) {
                    j2 = (this.k + jLIZJ) - this.n.LIZLLL;
                } else {
                    j2 = this.k;
                }
                float f2 = 1024;
                if ((j2 / f2) / f2 <= this.b.getMaxTrafficBeforeNotify()) {
                    return;
                } else {
                    str = "fg_mobile_exceed";
                }
            }
            if (j2 != this.p) {
                this.p = j2;
                float f3 = 1024;
                String str2 = String.format("%.3f", Arrays.copyOf(new Object[]{Float.valueOf((j2 / f3) / f3)}, 1));
                Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
                Map<String, String> mapMapOf = MapsKt__MapsKt.mapOf(TuplesKt.to("traffic_mb", str2), TuplesKt.to("maxTrafficBeforeNotify_mb", String.valueOf(this.b.getMaxTrafficBeforeNotify())));
                LivePlayerClient livePlayerClient2 = this.a.get();
                if (livePlayerClient2 != null && (livePlayerLogger$live_player_impl_release = livePlayerClient2.getLivePlayerLogger$live_player_impl_release()) != null && (livePlayerExceptionLogger = livePlayerLogger$live_player_impl_release.LIZLLL) != null) {
                    livePlayerExceptionLogger.LIZLLL("traffic_consumption", str, mapMapOf);
                }
            }
        }
    }

    public final Pair<Long, String> LIZ(String str, boolean z) throws JSONException {
        String str2;
        C905720ZYh livePlayerLogger$live_player_impl_release;
        LivePlayerVqosLogger livePlayerVqosLogger;
        IRoomEventHub eventHub;
        MutableLiveData<Boolean> startPullStream;
        LivePlayerClient livePlayerClient = this.a.get();
        if ((livePlayerClient == null || (eventHub = livePlayerClient.getEventHub()) == null || (startPullStream = eventHub.getStartPullStream()) == null || !Intrinsics.areEqual(startPullStream.getValue(), Boolean.TRUE)) && !Intrinsics.areEqual(str, "play_stop")) {
            return new Pair<>(0L, "");
        }
        long jLIZJ = LIZJ();
        C906740Zav c906740Zav = this.n;
        long j = jLIZJ - c906740Zav.LIZLLL;
        if (c906740Zav.LIZIZ) {
            if (Intrinsics.areEqual(c906740Zav.LIZ, "wifi")) {
                this.l += j;
                str2 = "app_bg_wifi";
            } else {
                this.j += j;
                str2 = "app_bg_mobile";
            }
        } else if (Intrinsics.areEqual(c906740Zav.LIZ, "wifi")) {
            this.f2677m += j;
            str2 = "fg_wifi";
        } else {
            this.k += j;
            str2 = "fg_mobile";
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append('[');
        sb.append(str);
        sb.append("]: calculateTraffic trafficDelta: ");
        sb.append(j);
        sb.append(", trafficScene: ");
        sb.append(str2);
        LJFF(StringBuilderCache.release(sb));
        if (z) {
            JSONObject jSONObjectLJ = LJ(null);
            jSONObjectLJ.put("traffic_from_last", String.valueOf(j));
            jSONObjectLJ.put("traffic_cause_from_last", str2);
            jSONObjectLJ.put("event_type", str);
            LivePlayerClient livePlayerClient2 = this.a.get();
            if (livePlayerClient2 != null && (livePlayerLogger$live_player_impl_release = livePlayerClient2.getLivePlayerLogger$live_player_impl_release()) != null && (livePlayerVqosLogger = livePlayerLogger$live_player_impl_release.LIZIZ) != null) {
                livePlayerVqosLogger.LIZLLL("live_player_traffic_event", jSONObjectLJ, null);
            }
        }
        C906740Zav c906740Zav2 = this.n;
        String strLIZIZ = LIZIZ();
        c906740Zav2.getClass();
        Intrinsics.checkNotNullParameter(strLIZIZ, "<set-?>");
        c906740Zav2.LIZ = strLIZIZ;
        c906740Zav2.LIZIZ = this.g;
        c906740Zav2.LIZJ = this.e;
        c906740Zav2.LIZLLL = LIZJ();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("[TrafficEvent]: ");
        sb2.append(str);
        sb2.append(", updateTrafficState: (");
        sb2.append(c906740Zav2.LIZ);
        sb2.append(", ");
        sb2.append(c906740Zav2.LIZIZ);
        sb2.append(", ");
        sb2.append(c906740Zav2.LIZJ);
        sb2.append(", ");
        sb2.append(c906740Zav2.LIZLLL);
        sb2.append(')');
        LJFF(StringBuilderCache.release(sb2));
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("[TrafficRecord]: mobile:(fg, bg)=(");
        sb3.append(this.k);
        sb3.append(", ");
        sb3.append(this.j);
        sb3.append("); wifi:(fg, bg)=(");
        sb3.append(this.f2677m);
        sb3.append(", ");
        sb3.append(this.l);
        sb3.append(')');
        LJFF(StringBuilderCache.release(sb3));
        return new Pair<>(Long.valueOf(j), str2);
    }

    public final void LJI(int i, String str, boolean z) {
        if (z == this.g && i == this.e) {
            return;
        }
        this.e = i;
        if (z) {
            if (i != 4) {
                if (i == 5) {
                    this.g = true;
                }
            } else {
                this.f = true;
            }
        } else if (i != -1) {
            if (i == 4) {
                this.g = false;
            }
        } else {
            this.f = false;
            this.g = false;
        }
        LIZ(str, true);
    }
}
