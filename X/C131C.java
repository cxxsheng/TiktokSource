package X;

import Y.ACallableS133S0200000_40;
import bolts.Task;
import com.ss.android.ugc.aweme.feature.ab.OneSmartDataTrackConfig;
import com.ss.android.ugc.aweme.feature.api.ISmartDataTrackerService;
import com.ss.android.ugc.aweme.feature.api.SmartDataTrackerService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.ml.impl.profile.SmartMyTabPreloadConfig;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.ugc.clientai.core.api.SmartInputData;
import com.ss.ugc.clientai.core.api.SmartOutputData;
import com.ss.ugc.clientai.core.api.SmartService;
import java.util.Calendar;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.131C, reason: invalid class name */
/* loaded from: classes36.dex */
public final class C131C extends SmartService implements InterfaceC19936012sd, InterfaceC19961812wn {
    public static final /* synthetic */ int o = 0;
    public boolean e;
    public SmartMyTabPreloadConfig f;
    public SmartService g;
    public C131T h;
    public float i;
    public int j;
    public long k;
    public long l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f4037m;
    public int n;

    @Override // com.ss.ugc.clientai.core.api.SmartService
    public final void LJIIIZ() {
        SmartService smartService = this.g;
        if (smartService != null) {
            smartService.LJIIIZ();
        }
    }

    public C131C() {
        super("smart_my_tab_preload");
        this.i = 0.5f;
        this.j = -1;
        this.n = -1;
    }

    @Override // com.ss.ugc.clientai.core.api.SmartService
    public final SmartOutputData LJII() {
        SmartService smartService = this.g;
        if (smartService != null) {
            return smartService.LJII();
        }
        return null;
    }

    @Override // com.ss.ugc.clientai.core.api.SmartService
    public final boolean enable() {
        SmartService smartService = this.g;
        if (smartService != null) {
            return smartService.enable();
        }
        return false;
    }

    public final void LJIILJJIL(int i) {
        OneSmartDataTrackConfig track;
        String str;
        Aweme awemeLJIIJJI;
        C131T c131t = this.h;
        if (c131t != null) {
            C19948512ue c19948512ue = new C19948512ue();
            c19948512ue.LJIIJJI(Integer.valueOf(i), "trigger_type");
            c131t.LJ(CameraPositionSearchWaitTime.DEFAULT, c19948512ue);
        }
        SmartMyTabPreloadConfig smartMyTabPreloadConfig = this.f;
        if (smartMyTabPreloadConfig != null && (track = smartMyTabPreloadConfig.getTrack()) != null) {
            SmartDataTrackerService.Companion.getClass();
            ISmartDataTrackerService iSmartDataTrackerService = C131S.LIZ;
            if (iSmartDataTrackerService.enable(track.getScene())) {
                AbstractC19939512tC abstractC19939512tC = AbstractC19939512tC.LJIILJJIL;
                String str2 = null;
                if (abstractC19939512tC != null) {
                    str = abstractC19939512tC.LIZIZ;
                } else {
                    str = null;
                }
                AbstractC19939512tC abstractC19939512tCLJ = C19939612tD.LJ(str);
                if (abstractC19939512tCLJ != null) {
                    awemeLJIIJJI = abstractC19939512tCLJ.LJIIJJI();
                    str2 = abstractC19939512tCLJ.LJFF;
                } else {
                    awemeLJIIJJI = null;
                }
                SmartInputData smartInputDataLJFF = C199875132g.LJFF(awemeLJIIJJI, str2);
                Map<String, Object> mapImportantMap = smartInputDataLJFF.importantMap();
                mapImportantMap.put("real_cur_time_ms", Long.valueOf(System.currentTimeMillis()));
                mapImportantMap.put("real_report_type", Integer.valueOf(i));
                mapImportantMap.put("real_last_run_time_ms", Long.valueOf(this.k));
                iSmartDataTrackerService.onSceneRealCheckAndReport(track.getScene(), smartInputDataLJFF);
            }
        }
    }

    @Override // com.ss.ugc.clientai.core.api.SmartService
    public final C19948512ue LIZLLL(String method, C19948512ue c19948512ue) {
        int i;
        Intrinsics.checkNotNullParameter(method, "method");
        if (Intrinsics.areEqual(method, "callPreloadEnvDelay") && !this.f4037m) {
            this.f4037m = true;
            if (enable() && (i = this.n) > 0) {
                C20010613Bd.LIZJ(i, new Runnable() { // from class: X.131F
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        this.a.LJIIIZ();
                    }
                });
                return null;
            }
            return null;
        }
        return null;
    }

    @Override // X.InterfaceC19961812wn
    public final boolean LIZ(C131V monitorData, C19948512ue realExtData) throws JSONException {
        Object obj;
        Intrinsics.checkNotNullParameter(monitorData, "monitorData");
        Intrinsics.checkNotNullParameter(realExtData, "realExtData");
        JSONObject jSONObject = monitorData.LIZJ;
        int iLJFF = realExtData.LJFF("trigger_type");
        JSONObject jSONObject2 = monitorData.LJFF;
        if (jSONObject2.has("threshold")) {
            if (jSONObject.optDouble("f_result", 0.0d) >= jSONObject2.optDouble("threshold", 0.0d)) {
                obj = "true";
            } else {
                obj = "false";
            }
            jSONObject.put("s_result", obj);
        }
        long jCurrentTimeMillis = -1;
        long jOptLong = jSONObject2.optLong("run_cur_time_ms", -1L);
        jSONObject2.remove("run_cur_time_ms");
        if (jOptLong > 0) {
            jCurrentTimeMillis = System.currentTimeMillis() - jOptLong;
        }
        jSONObject2.put("trigger_type", iLJFF);
        jSONObject2.put("gap_time", jCurrentTimeMillis);
        jSONObject2.put("wait_time", this.j);
        if (iLJFF == 1 && jCurrentTimeMillis > 0 && jCurrentTimeMillis <= this.j) {
            jSONObject.put("ss_result", "true");
            return false;
        }
        jSONObject.put("ss_result", "false");
        return false;
    }

    @Override // X.InterfaceC19936012sd
    public void onSmartCommonEvent(String type, C19948512ue c19948512ue) {
        Intrinsics.checkNotNullParameter(type, "type");
        if (Intrinsics.areEqual(type, "enter_my_tab")) {
            LJIILJJIL(1);
            return;
        }
        if (!Intrinsics.areEqual(type, "app_enter_background") || this.k <= 0 || this.j <= 0) {
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        long j = jCurrentTimeMillis - this.l;
        if (jCurrentTimeMillis - this.k <= this.j || j <= 5000) {
            return;
        }
        LJIILJJIL(3);
        this.l = jCurrentTimeMillis;
    }

    @Override // com.ss.ugc.clientai.core.api.SmartService
    public final void LJIIJJI(long j, SmartInputData smartInputData, final SmartService.Callback callback) {
        String str;
        Aweme awemeLJIIJJI;
        String str2;
        final int iIntValue;
        Integer num;
        if (smartInputData != null && enable()) {
            AbstractC19939512tC abstractC19939512tC = AbstractC19939512tC.LJIILJJIL;
            if (abstractC19939512tC != null) {
                str = abstractC19939512tC.LIZIZ;
            } else {
                str = null;
            }
            AbstractC19939512tC abstractC19939512tCLJ = C19939612tD.LJ(str);
            if (abstractC19939512tCLJ != null) {
                awemeLJIIJJI = abstractC19939512tCLJ.LJIIJJI();
            } else {
                awemeLJIIJJI = null;
            }
            smartInputData.LJII = awemeLJIIJJI;
            if (abstractC19939512tCLJ == null || (str2 = abstractC19939512tCLJ.LJFF) == null) {
                str2 = "";
            }
            smartInputData.LIZIZ = str2;
            final Map<String, Object> mapImportantMap = smartInputData.importantMap();
            Object obj = mapImportantMap.get("has_red_dot");
            if (!(obj instanceof Boolean)) {
                obj = null;
            }
            boolean zAreEqual = Intrinsics.areEqual(obj, Boolean.TRUE);
            Object obj2 = mapImportantMap.get("red_dot_num");
            if ((obj2 instanceof Integer) && (num = (Integer) obj2) != null) {
                iIntValue = num.intValue();
            } else {
                iIntValue = 0;
            }
            final long jCurrentTimeMillis = System.currentTimeMillis();
            this.k = jCurrentTimeMillis;
            mapImportantMap.put("run_cur_time_ms", Long.valueOf(jCurrentTimeMillis));
            mapImportantMap.put("has_red_dot", Integer.valueOf(zAreEqual ? 1 : 0));
            mapImportantMap.put("red_dot_num", Integer.valueOf(iIntValue));
            SmartService smartService = this.g;
            if (smartService != null) {
                final int i = zAreEqual ? 1 : 0;
                smartService.LJIIJJI(0L, smartInputData, new SmartService.Callback() { // from class: X.131E
                    @Override // com.ss.ugc.clientai.core.api.SmartService.Callback
                    public final void onSmartResult(SmartOutputData smartOutputData) {
                        float fLIZIZ;
                        C131T c131t;
                        Number number;
                        Object extData = null;
                        if (smartOutputData != null) {
                            extData = smartOutputData.getExtData("threshold");
                        }
                        if ((extData instanceof Number) && (number = (Number) extData) != null) {
                            fLIZIZ = number.floatValue();
                        } else {
                            Calendar calendar = C19975512z0.LIZ;
                            C131C c131c = this;
                            fLIZIZ = C19975512z0.LIZIZ(c131c.f, c131c.i);
                        }
                        if (smartOutputData != null) {
                            smartOutputData.LIZJ().put("threshold", Float.valueOf(fLIZIZ));
                            if (smartOutputData.getValue() != null && (c131t = this.h) != null) {
                                long j2 = jCurrentTimeMillis;
                                Map<String, Object> map = mapImportantMap;
                                int i2 = i;
                                int i3 = iIntValue;
                                ConcurrentHashMap<String, Object> concurrentHashMapLIZLLL = c131t.LIZLLL();
                                concurrentHashMapLIZLLL.put("threshold", Float.valueOf(fLIZIZ));
                                concurrentHashMapLIZLLL.put("run_cur_time_ms", Long.valueOf(j2));
                                concurrentHashMapLIZLLL.put("trigger_run_type", map.get("trigger_run_type"));
                                concurrentHashMapLIZLLL.put("smart_run_times", map.get("smart_run_times"));
                                concurrentHashMapLIZLLL.put("has_red_dot", Integer.valueOf(i2));
                                concurrentHashMapLIZLLL.put("red_dot_num", Integer.valueOf(i3));
                            }
                        }
                        Task.callInBackground(new ACallableS133S0200000_40(callback, smartOutputData, 9));
                    }
                });
                return;
            }
            return;
        }
        if (callback != null) {
            callback.onSmartResult(null);
        }
    }
}
