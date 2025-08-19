package X;

import com.bytedance.android.live.core.monitor.BaseMonitor;
import com.bytedance.android.live.core.monitor.LiveTracingMonitor;
import com.bytedance.android.live.core.monitor.trace.TraceMonitor;
import com.bytedance.android.livesdk.config.SSettingKey;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.ss.android.ugc.bytex.pthread.base.proxy.PthreadHandlerThreadV2;
import java.text.SimpleDateFormat;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Random;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0nlM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public abstract class AbstractC1451370nlM {
    public static final C963120b3r LIZ;
    public static final String LIZIZ;
    public static final String LIZJ;
    public static final C1451380nlN LIZLLL;
    public static final HashMap<String, C1451460nlV> LJ;
    public static PthreadHandlerThreadV2 LJFF;
    public static TransmitHandler LJI;

    public abstract String LIZLLL();

    public final C1451460nlV LIZ() {
        C1451460nlV c1451460nlV;
        boolean zLIZ = LIZ.LIZ();
        HashMap<String, C1451460nlV> map = LJ;
        if (map != null) {
            c1451460nlV = map.get(LIZLLL());
        } else {
            c1451460nlV = null;
        }
        boolean z = false;
        if (c1451460nlV != null && c1451460nlV.LIZ()) {
            z = true;
        }
        if (!zLIZ || !z) {
            return null;
        }
        return c1451460nlV;
    }

    static {
        C963120b3r value = new SSettingKey<C963120b3r>() { // from class: X.0nlY
            {
                new C963120b3r(false, null);
                new C963120b3r(false, null);
            }
        }.getValue();
        LIZ = value;
        LIZIZ = "webcast_client_game_live";
        LIZJ = "anchor_screen_shot";
        LIZLLL = new C1451380nlN(0);
        LJ = new HashMap<>();
        List<C1451460nlV> listLIZIZ = value.LIZIZ();
        if (listLIZIZ != null) {
            for (C1451460nlV c1451460nlV : listLIZIZ) {
                HashMap<String, C1451460nlV> map = LJ;
                if (map != null) {
                    map.put(c1451460nlV.LIZIZ(), c1451460nlV);
                }
            }
        }
    }

    public static C1451450nlU LIZJ() {
        C1451380nlN c1451380nlN = LIZLLL;
        c1451380nlN.getClass();
        JSONObject jSONObject = new JSONObject();
        BaseMonitor.LJIIL(jSONObject, "live_source", c1451380nlN.LIZJ);
        BaseMonitor.LJIIL(jSONObject, "retry_state", c1451380nlN.LIZLLL);
        BaseMonitor.LJIIL(jSONObject, "reconnect_state", c1451380nlN.LJ);
        BaseMonitor.LJIILIIL(jSONObject, "push_duration", C1451380nlN.LIZ(c1451380nlN.LJFF));
        BaseMonitor.LJIILJJIL(jSONObject, "webcast_sdk_version", String.valueOf(C468020IGv.LIZ));
        BaseMonitor.LJIILLIIL(jSONObject, "saved_state_from_fragment", c1451380nlN.LJII);
        BaseMonitor.LJIILLIIL(jSONObject, "saved_state_from_activity", c1451380nlN.LJIIIIZZ);
        JSONObject jSONObject2 = new JSONObject();
        BaseMonitor.LJIILIIL(jSONObject2, "enter_fragment_duration", C1451380nlN.LIZ(c1451380nlN.LJI));
        return new C1451450nlU(jSONObject, jSONObject2, 2);
    }

    public static boolean LIZIZ(LiveMode liveMode) {
        if (liveMode == LiveMode.SCREEN_RECORD && LIZ.LIZ()) {
            return true;
        }
        return false;
    }

    public final void LJI(HashMap<String, String> map) {
        Intrinsics.checkNotNullParameter(map, "map");
        C1451460nlV c1451460nlVLIZ = LIZ();
        if (c1451460nlVLIZ != null && c1451460nlVLIZ.LJFF()) {
            C1451380nlN c1451380nlN = LIZLLL;
            map.putAll(MapsKt__MapsKt.hashMapOf(TuplesKt.to("room_id", c1451380nlN.LIZIZ), TuplesKt.to("live_source", String.valueOf(c1451380nlN.LIZJ)), TuplesKt.to("retry_state", String.valueOf(c1451380nlN.LIZLLL)), TuplesKt.to("reconnect_state", String.valueOf(c1451380nlN.LJ)), TuplesKt.to("push_duration", String.valueOf(C1451380nlN.LIZ(c1451380nlN.LJFF))), TuplesKt.to("enter_fragment_duration", String.valueOf(C1451380nlN.LIZ(c1451380nlN.LJI))), TuplesKt.to("saved_state_from_fragment", String.valueOf(c1451380nlN.LJII)), TuplesKt.to("saved_state_from_activity", String.valueOf(c1451380nlN.LJIIIIZZ))));
            map.put("game_live_module", LIZLLL());
            C2359291HGy.LIZLLL().sendLogAsync("livesdk_anchor_game_live_trace", map, new Object[0]);
        }
    }

    public static void LJFF(AbstractC1451370nlM abstractC1451370nlM, JSONObject category, JSONObject extra) {
        JSONObject jSONObject = new JSONObject();
        abstractC1451370nlM.getClass();
        Intrinsics.checkNotNullParameter(category, "category");
        Intrinsics.checkNotNullParameter(extra, "extra");
        C1451460nlV c1451460nlVLIZ = abstractC1451370nlM.LIZ();
        if (c1451460nlVLIZ != null && c1451460nlVLIZ.LJ()) {
            category.put("game_live_module", abstractC1451370nlM.LIZLLL());
            LiveTracingMonitor.LJ("ttlive_anchor_game_live_trace", LiveTracingMonitor.EventModule.GAME_LIVE, category, jSONObject, extra);
        }
    }

    public final void LJ(int i, String step, String statusMsg, final JSONObject category, final JSONObject metric, final JSONObject extra) {
        Object objCreateFailure;
        Intrinsics.checkNotNullParameter(step, "step");
        Intrinsics.checkNotNullParameter(category, "category");
        Intrinsics.checkNotNullParameter(metric, "metric");
        Intrinsics.checkNotNullParameter(extra, "extra");
        Intrinsics.checkNotNullParameter(statusMsg, "statusMsg");
        C1451460nlV c1451460nlVLIZ = LIZ();
        if (c1451460nlVLIZ != null && c1451460nlVLIZ.LIZLLL()) {
            C1451380nlN c1451380nlN = LIZLLL;
            if (c1451380nlN.LIZ.length() <= 0) {
                String str = new SimpleDateFormat("SSSssmmHHddMMyyyy", Locale.CHINA).format(Long.valueOf(System.currentTimeMillis()));
                StringBuilder sb = StringBuilderCache.get();
                sb.append(str);
                sb.append((int) (new Random().nextDouble() * 1000000000));
                String strRelease = StringBuilderCache.release(sb);
                Intrinsics.checkNotNullParameter(strRelease, "<set-?>");
                c1451380nlN.LIZ = strRelease;
            }
            try {
                objCreateFailure = C1606010rmm.LIZIZ.user().getCurUserId();
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.l.bro.api.mon.gam.abs113", "tra1olivtra1pla1", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            if (Result.m1872isFailureimpl(objCreateFailure)) {
                objCreateFailure = "0";
            }
            String str2 = (String) objCreateFailure;
            C929660aBt c929660aBtLIZ = C929670aBu.LIZ(LIZLLL(), LIZJ);
            c929660aBtLIZ.LJ = LIZIZ;
            C1451380nlN c1451380nlN2 = LIZLLL;
            c929660aBtLIZ.LJI = c1451380nlN2.LIZIZ;
            c929660aBtLIZ.LJIIIIZZ = str2;
            c929660aBtLIZ.LJII = str2;
            c929660aBtLIZ.LJFF = step;
            c929660aBtLIZ.LIZJ = c1451380nlN2.LIZ;
            c929660aBtLIZ.LJIIIZ = Integer.valueOf(i);
            c929660aBtLIZ.LJIIJ = statusMsg;
            final C2237351Cao c2237351CaoLIZ = c929660aBtLIZ.LIZ();
            if (LJFF == null) {
                PthreadHandlerThreadV2 pthreadHandlerThreadV2 = new PthreadHandlerThreadV2("game live trace");
                LJFF = pthreadHandlerThreadV2;
                ThreadMethodProxy.start(pthreadHandlerThreadV2);
                TransmitHandler transmitHandler = new TransmitHandler(pthreadHandlerThreadV2.getLooper());
                QmiHandler.setName2(transmitHandler, "AbsGameLiveTrace_traceOnLiveTracePlatform_handler");
                LJI = transmitHandler;
            }
            TransmitHandler transmitHandler2 = LJI;
            if (transmitHandler2 != null) {
                transmitHandler2.post(new Runnable() { // from class: X.0mpB
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        TraceMonitor.LJI(c2237351CaoLIZ, category, metric, extra);
                    }
                });
            }
        }
    }
}
