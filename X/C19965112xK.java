package X;

import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feature.ab.OneSmartDataTrackConfig;
import com.ss.android.ugc.aweme.feature.api.ISmartDataTrackerService;
import com.ss.android.ugc.aweme.feature.api.SmartDataTrackerService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.ml.api.MLCommonService;
import com.ss.android.ugc.aweme.ml.impl.art_score.SmartArtScoreConfig;
import com.ss.android.ugc.aweme.ml.infra.InputFeaturesConfig;
import com.ss.android.ugc.aweme.ml.infra.PortraitFilterConfig;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.ugc.clientai.core.api.SmartInputData;
import com.ss.ugc.clientai.core.api.SmartOutputData;
import com.ss.ugc.clientai.core.api.SmartService;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.12xK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C19965112xK extends SmartService implements InterfaceC19936012sd, InterfaceC19961812wn {
    public static final /* synthetic */ int s = 0;
    public boolean e;
    public SmartArtScoreConfig f;
    public SmartService g;
    public C131T h;
    public int i;
    public long j;
    public boolean k;
    public final Object l;

    /* renamed from: m, reason: collision with root package name */
    public long f4016m;
    public int n;
    public long o;
    public JSONObject p;
    public ScheduledFuture<?> q;
    public final RunnableC19962312ws r;

    @Override // com.ss.ugc.clientai.core.api.SmartService
    public final SmartOutputData LJII() {
        SmartService smartService;
        if (this.k || (smartService = this.g) == null) {
            return null;
        }
        return smartService.LJII();
    }

    @Override // com.ss.ugc.clientai.core.api.SmartService
    public final boolean enable() {
        SmartService smartService = this.g;
        if (smartService != null) {
            return smartService.enable();
        }
        return false;
    }

    /* JADX WARN: Type inference failed for: r0v4, types: [X.12ws] */
    public C19965112xK() {
        super("smart_art_prf_score");
        this.l = 0;
        this.o = 120000L;
        this.r = new Runnable() { // from class: X.12ws
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                if (!AppMonitor.INSTANCE.isAppBackground()) {
                    Aweme awemeLIZLLL = null;
                    final SmartInputData smartInputData = new SmartInputData(0, 1, null);
                    this.a.getClass();
                    MLCommonService.Companion.getClass();
                    InterfaceC19890612lJ awemeAdapter = C03W1.LIZ.getAwemeAdapter();
                    if (awemeAdapter != null) {
                        awemeLIZLLL = ((C19895012m1) awemeAdapter).LIZLLL();
                    }
                    smartInputData.LJII = awemeLIZLLL;
                    final C19965112xK c19965112xK = this.a;
                    SmartService smartService = c19965112xK.g;
                    if (smartService != null) {
                        smartService.runAsync(smartInputData, new SmartService.Callback() { // from class: X.12xG
                            @Override // com.ss.ugc.clientai.core.api.SmartService.Callback
                            public final void onSmartResult(SmartOutputData smartOutputData) throws JSONException {
                                OneSmartDataTrackConfig track;
                                Object obj;
                                Object obj2;
                                Object obj3;
                                Object obj4;
                                System.currentTimeMillis();
                                c19965112xK.LJIIIIZZ(smartOutputData);
                                SmartArtScoreConfig smartArtScoreConfig = c19965112xK.f;
                                if (smartArtScoreConfig != null && (track = smartArtScoreConfig.getTrack()) != null) {
                                    SmartInputData smartInputData2 = smartInputData;
                                    C19965112xK c19965112xK2 = c19965112xK;
                                    smartInputData2.importantMap().put("pre_gc_info", c19965112xK2.p);
                                    C199864131v c199864131v = SmartDataTrackerService.Companion;
                                    c199864131v.getClass();
                                    ISmartDataTrackerService iSmartDataTrackerService = C131S.LIZ;
                                    if (iSmartDataTrackerService.enable(track.getScene())) {
                                        c199864131v.getClass();
                                        iSmartDataTrackerService.onSceneRealCheckAndReport(track.getScene(), smartInputData2);
                                    }
                                    JSONObject jSONObject = new JSONObject();
                                    Map<String, Object> map = smartInputData2.LIZLLL;
                                    if (map != null && (obj4 = map.get("gc_count")) != null) {
                                        jSONObject.put("gc_count", obj4);
                                    }
                                    Map<String, Object> map2 = smartInputData2.LIZLLL;
                                    if (map2 != null && (obj3 = map2.get("gc_block_count")) != null) {
                                        jSONObject.put("gc_block_count", obj3);
                                    }
                                    Map<String, Object> map3 = smartInputData2.LIZLLL;
                                    if (map3 != null && (obj2 = map3.get("gc_time")) != null) {
                                        jSONObject.put("gc_time", obj2);
                                    }
                                    Map<String, Object> map4 = smartInputData2.LIZLLL;
                                    if (map4 != null && (obj = map4.get("gc_block_time")) != null) {
                                        jSONObject.put("gc_block_time", obj);
                                    }
                                    c19965112xK2.p = jSONObject;
                                }
                            }
                        });
                    }
                }
            }
        };
    }

    @Override // X.InterfaceC19961812wn
    public final boolean LIZ(C131V monitorData, C19948512ue realExtData) {
        Intrinsics.checkNotNullParameter(monitorData, "monitorData");
        Intrinsics.checkNotNullParameter(realExtData, "realExtData");
        monitorData.getClass();
        Object obj = this.l;
        InputFeaturesConfig realConfig = monitorData.LIZ.getRealConfig();
        if (realConfig != null && realConfig.getFeatureFilterKeys() != null) {
            C19956312vu.LIZIZ(monitorData, realExtData, C199875132g.LJFF(C19948912ui.LIZ(String.valueOf(obj)), null));
            return false;
        }
        return true;
    }

    @Override // X.InterfaceC19936012sd
    public void onSmartCommonEvent(String event, C19948512ue c19948512ue) {
        Intrinsics.checkNotNullParameter(event, "event");
        int iHashCode = event.hashCode();
        if (iHashCode != -1877535187) {
            if (iHashCode != -1704536429) {
                if (iHashCode == 1032536588 && event.equals("app_background")) {
                    if (AppMonitor.INSTANCE.isAppBackground()) {
                        ScheduledFuture<?> scheduledFuture = this.q;
                        if (scheduledFuture != null) {
                            scheduledFuture.cancel(false);
                            return;
                        }
                        return;
                    }
                    if (this.n != 1) {
                        return;
                    }
                    this.q = C20010613Bd.LIZ().scheduleWithFixedDelay(this.r, this.f4016m, this.o, TimeUnit.MILLISECONDS);
                    return;
                }
                return;
            }
            if (!event.equals("play_first_frame") || this.n != 0) {
                return;
            }
            LJIILJJIL(this.f4016m, c19948512ue);
            return;
        }
        if (!event.equals("play_stop") || this.n != 2) {
            return;
        }
        LJIILJJIL(this.f4016m, c19948512ue);
    }

    public final void LJIILJJIL(long j, final C19948512ue c19948512ue) {
        List<String> triggerEventType;
        SmartArtScoreConfig smartArtScoreConfig;
        SmartArtScoreConfig smartArtScoreConfig2;
        int i;
        SmartArtScoreConfig smartArtScoreConfig3 = this.f;
        if (smartArtScoreConfig3 != null && (triggerEventType = smartArtScoreConfig3.getTriggerEventType()) != null && c19948512ue != null && c19948512ue.LJIIIZ("enterType") != null) {
            if (CollectionsKt___CollectionsKt.contains(triggerEventType, c19948512ue.LJIIIZ("enterType")) || triggerEventType.contains("all")) {
                SmartArtScoreConfig smartArtScoreConfig4 = this.f;
                if ((smartArtScoreConfig4 != null && smartArtScoreConfig4.getOpenForTrack()) || ((smartArtScoreConfig = this.f) != null && smartArtScoreConfig.getTriggerByDefault())) {
                    final SmartInputData smartInputDataLJFF = C199875132g.LJFF(C19947612uV.LIZ(c19948512ue), c19948512ue.LJIIIZ("enterType"));
                    if (enable() && (smartArtScoreConfig2 = this.f) != null) {
                        int i2 = smartArtScoreConfig2.skipCount;
                        if (i2 > 0 && (i = this.i) < i2) {
                            this.i = i + 1;
                            return;
                        }
                        if (smartArtScoreConfig2.runTimeGap > 0) {
                            long jCurrentTimeMillis = System.currentTimeMillis();
                            if (jCurrentTimeMillis - this.j < smartArtScoreConfig2.runTimeGap) {
                                return;
                            } else {
                                this.j = jCurrentTimeMillis;
                            }
                        }
                        PortraitFilterConfig filters = smartArtScoreConfig2.getFilters();
                        if (filters != null) {
                            PortraitFilterConfig.Companion.getClass();
                            if (!C1760140vnN.LIZ(filters)) {
                                this.k = true;
                                return;
                            }
                            this.k = false;
                        }
                        SmartService smartService = this.g;
                        if (smartService == null) {
                            return;
                        }
                        smartService.LJIIJJI(j, smartInputDataLJFF, new SmartService.Callback() { // from class: X.12xH
                            @Override // com.ss.ugc.clientai.core.api.SmartService.Callback
                            public final void onSmartResult(SmartOutputData smartOutputData) {
                                OneSmartDataTrackConfig track;
                                C131T c131t;
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append("runAsync aid:");
                                Aweme awemeLIZ = C19947612uV.LIZ(c19948512ue);
                                String aid = null;
                                if (awemeLIZ != null) {
                                    aid = awemeLIZ.getAid();
                                }
                                sb.append(aid);
                                sb.append(", result:");
                                sb.append(smartOutputData);
                                StringBuilderCache.release(sb);
                                this.LJIIIIZZ(smartOutputData);
                                SmartArtScoreConfig smartArtScoreConfig5 = this.f;
                                if (smartArtScoreConfig5 != null && smartArtScoreConfig5.getRealFeatureKeys() != null && (c131t = this.h) != null) {
                                    ConcurrentHashMap<String, Object> concurrentHashMapLIZLLL = c131t.LIZLLL();
                                    concurrentHashMapLIZLLL.put("cur_gc_count", C1277440jEp.LIZ("art.gc.gc-count"));
                                    concurrentHashMapLIZLLL.put("cur_gc_block_count", C1277440jEp.LIZ("art.gc.blocking-gc-count"));
                                }
                                SmartArtScoreConfig smartArtScoreConfig6 = this.f;
                                if (smartArtScoreConfig6 != null && (track = smartArtScoreConfig6.getTrack()) != null) {
                                    SmartInputData smartInputData = smartInputDataLJFF;
                                    SmartDataTrackerService.Companion.getClass();
                                    ISmartDataTrackerService iSmartDataTrackerService = C131S.LIZ;
                                    if (iSmartDataTrackerService.enable(track.getScene())) {
                                        iSmartDataTrackerService.onSceneRealCheckAndReport(track.getScene(), smartInputData);
                                    }
                                }
                            }
                        });
                    }
                }
            }
        }
    }
}
