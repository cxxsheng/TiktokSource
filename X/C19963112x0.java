package X;

import com.GlobalProxyLancet;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.ml.feature.producer.time_series.FeatureConfig;
import com.ss.android.ugc.aweme.ml.feature.producer.time_series.TimeSeriesFeatureTrackerConfig;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.ugc.clientai.core.api.SmartServiceManager;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.ConcurrentLinkedDeque;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.random.Random;
import org.json.JSONException;

/* renamed from: X.12x0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C19963112x0 implements InterfaceC19936012sd {
    public static final /* synthetic */ int j = 0;
    public boolean a;
    public TimeSeriesFeatureTrackerConfig b;
    public int f;
    public boolean g;
    public ScheduledFuture<?> h;
    public int c = 10000;
    public long d = Constants.ASSEMBLE_PUSH_NETWORK_INTERVAL;
    public long e = Constants.ASSEMBLE_PUSH_NETWORK_INTERVAL;
    public final RunnableC19963712x6 i = new Runnable() { // from class: X.12x6
        public CallbackRunnable _d_p;

        @Override // java.lang.Runnable
        public final void run() throws JSONException {
            this.a.LIZ(2, false);
        }
    };

    public final void LIZIZ() {
        this.g = true;
        long jCurrentTimeMillis = System.currentTimeMillis();
        long j2 = this.e;
        long j3 = (((jCurrentTimeMillis / j2) + 1) * j2) - jCurrentTimeMillis;
        if (j3 > this.c) {
            LIZ(1, true);
        }
        this.h = C20010613Bd.LIZ().scheduleWithFixedDelay(this.i, j3, this.d, TimeUnit.MILLISECONDS);
    }

    @Override // X.InterfaceC19936012sd
    public void onSmartCommonEvent(String event, C19948512ue c19948512ue) throws JSONException {
        C19963412x3 c19963412x3;
        Intrinsics.checkNotNullParameter(event, "event");
        if (Intrinsics.areEqual(event, "app_background")) {
            if (AppMonitor.INSTANCE.isAppBackground()) {
                if (this.g) {
                    if (C19963212x1.LIZ && (c19963412x3 = C19963212x1.LIZIZ) != null) {
                        C19963212x1.LIZIZ = null;
                        if (!c19963412x3.LIZIZ.a) {
                            c19963412x3.LIZ.cancel(false);
                            c19963412x3.LIZIZ.run();
                        }
                    }
                    LIZ(3, true);
                    ScheduledFuture<?> scheduledFuture = this.h;
                    if (scheduledFuture != null) {
                        scheduledFuture.cancel(false);
                        return;
                    }
                    return;
                }
                return;
            }
            this.f = 0;
            LIZIZ();
            return;
        }
        Intrinsics.areEqual(event, "time_series_update");
    }

    public final void LIZ(int i, boolean z) throws JSONException {
        ArrayList<FeatureConfig> totalFeatureList;
        long jNextLong;
        String strLJIIJJI;
        ConcurrentLinkedDeque<String> concurrentLinkedDeque;
        int i2 = i;
        TimeSeriesFeatureTrackerConfig timeSeriesFeatureTrackerConfig = this.b;
        if (timeSeriesFeatureTrackerConfig != null && (totalFeatureList = timeSeriesFeatureTrackerConfig.getTotalFeatureList()) != null) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            int i3 = this.f;
            if (i3 == 0) {
                i2 = 1;
            }
            C967350bAg c967350bAg = new C967350bAg();
            StringBuilder sb = StringBuilderCache.get();
            sb.append(jCurrentTimeMillis);
            sb.append('#');
            sb.append(i2);
            c967350bAg.LJFF(StringBuilderCache.release(sb), "feature_id");
            c967350bAg.LJI("timestamp", Long.valueOf(jCurrentTimeMillis), false);
            c967350bAg.LJI("feature_mode", Integer.valueOf(i2), false);
            c967350bAg.LJI("report_index", Integer.valueOf(i3), false);
            Iterator<FeatureConfig> it = totalFeatureList.iterator();
            while (it.hasNext()) {
                FeatureConfig next = it.next();
                C19948612uf c19948612ufLJIIL = C595102Dq.LIZ().LJIIL(next.getProducerName());
                if (c19948612ufLJIIL != null) {
                    for (String str : next.getFeatureList()) {
                        Object objLJFF = c19948612ufLJIIL.LJFF(str, null);
                        if (objLJFF == null) {
                            objLJFF = -1;
                        }
                        c967350bAg.LJFF(objLJFF, str);
                    }
                }
            }
            if (!z) {
                jNextLong = Random.Default.nextLong(0L, this.d);
            } else {
                jNextLong = 0;
            }
            if (C19963212x1.LIZ) {
                ConcurrentLinkedQueue<C967350bAg> concurrentLinkedQueue = C19963212x1.LIZJ;
                concurrentLinkedQueue.add(c967350bAg);
                if (jNextLong == 0) {
                    C19963212x1.LIZ();
                } else if (concurrentLinkedQueue.size() > C19963212x1.LIZLLL) {
                    RunnableC19963612x5 runnableC19963612x5 = new RunnableC19963612x5(c967350bAg);
                    ScheduledFuture<?> scheduledFutureSchedule = C20010613Bd.LIZ().schedule(runnableC19963612x5, jNextLong, TimeUnit.MILLISECONDS);
                    Intrinsics.checkNotNull(scheduledFutureSchedule);
                    C19963212x1.LIZIZ = new C19963412x3(scheduledFutureSchedule, runnableC19963612x5);
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("featureReportTaskSchedule delay time:");
                    sb2.append(jNextLong);
                    StringBuilderCache.release(sb2);
                }
            }
            if (C19951612v9.LIZ) {
                C19951812vB c19951812vB = C19951712vA.LIZ;
                c19951812vB.getClass();
                Keva kevaLIZ = c19951812vB.LIZ();
                if (kevaLIZ != null && (strLJIIJJI = C19948712ug.LJIIJJI(c967350bAg, "feature_id")) != null) {
                    long jLJIIIIZZ = C19948712ug.LJIIIIZZ(c967350bAg, "timestamp", 0L);
                    if (jLJIIIIZZ > 0) {
                        c19951812vB.LIZLLL.put(strLJIIJJI, c967350bAg);
                        c19951812vB.LIZIZ.addFirst(strLJIIJJI);
                        if (Intrinsics.areEqual(C19952112vE.LIZ(System.currentTimeMillis()), C19952112vE.LIZ(c19951812vB.LIZJ)) && !c19951812vB.LIZ.isEmpty()) {
                            ConcurrentLinkedDeque<String> first = c19951812vB.LIZ.getFirst();
                            Intrinsics.checkNotNullExpressionValue(first, "getFirst(...)");
                            concurrentLinkedDeque = first;
                        } else {
                            concurrentLinkedDeque = new ConcurrentLinkedDeque<>();
                            c19951812vB.LIZ.addFirst(concurrentLinkedDeque);
                        }
                        concurrentLinkedDeque.addFirst(strLJIIJJI);
                        c19951812vB.LIZJ = jLJIIIIZZ;
                        c19951812vB.LIZLLL(kevaLIZ);
                        kevaLIZ.storeLong("last_record_timestamp", c19951812vB.LIZJ);
                        kevaLIZ.storeString(strLJIIJJI, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(c967350bAg.LJIIIIZZ()));
                    }
                }
            }
            C19948512ue c19948512ue = new C19948512ue();
            c19948512ue.LJIIJJI(C19948712ug.LJIIJJI(c967350bAg, "feature_id"), "feature_id");
            c19948512ue.LJIIJJI(Long.valueOf(jCurrentTimeMillis), "timestamp");
            c19948512ue.LJIIJJI(Integer.valueOf(i2), "feature_mode");
            c19948512ue.LJIIJJI(Integer.valueOf(this.f), "report_index");
            c19948512ue.LJIIJJI(c967350bAg, "feature_info");
            SmartServiceManager.Companion.instance().onNotifyCommonEvent("time_series_update", c19948512ue);
            this.f++;
        }
    }
}
