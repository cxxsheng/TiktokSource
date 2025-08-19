package X;

import android.content.Context;
import android.os.SystemClock;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.pythia.predict.PowerSubScorePredictManager;
import com.bytedance.pythia.predict.PredictManager;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArraySet;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.136z, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C199998136z {
    public Context LIZ;
    public C199918133x LIZIZ;
    public AnonymousClass1340 LIZJ;
    public PredictManager LIZLLL;
    public PowerSubScorePredictManager LJ;
    public C199994136v LJFF;
    public AnonymousClass1370 LJI;
    public C0ITX LJII;
    public PredictManager LJIIIIZZ;
    public PowerSubScorePredictManager LJIIIZ;
    public long LJIIL;
    public long LJIILIIL;
    public final CopyOnWriteArraySet<C137I> LJIIJ = new CopyOnWriteArraySet<>();
    public final CopyOnWriteArraySet<C137M> LJIIJJI = new CopyOnWriteArraySet<>();
    public final AnonymousClass1374 LJIILJJIL = new C137G() { // from class: X.1374
        @Override // X.C137G
        public final void LIZ(int i) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Predict failed: code=");
            sb.append(i);
            StringBuilderCache.release(sb);
        }

        @Override // X.C137G
        public final void LIZIZ(C987680bhT profile) {
            Intrinsics.checkNotNullParameter(profile, "profile");
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Predict success: result=");
            sb.append(profile);
            StringBuilderCache.release(sb);
            Iterator<C137I> it = this.LIZ.LJIIJ.iterator();
            while (it.hasNext()) {
                it.next().LIZIZ(profile);
            }
        }
    };
    public final AnonymousClass1375 LJIILL = new C137H() { // from class: X.1375
        @Override // X.C137H
        public final void LIZ(int i) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("power sub score Predict failed: code=");
            sb.append(i);
            StringBuilderCache.release(sb);
        }

        @Override // X.C137H
        public final void LIZIZ(C134M score) {
            Intrinsics.checkNotNullParameter(score, "score");
            StringBuilder sb = StringBuilderCache.get();
            sb.append("power sub score Predict success: result=");
            sb.append(score);
            StringBuilderCache.release(sb);
            Iterator<C137M> it = this.LIZ.LJIIJJI.iterator();
            while (it.hasNext()) {
                it.next().LIZ();
            }
        }
    };

    public final void LIZ(Context context, C199918133x config, AnonymousClass1340 powerSubScoreConfig) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(powerSubScoreConfig, "powerSubScoreConfig");
        this.LIZ = context;
        this.LIZIZ = config;
        this.LIZJ = powerSubScoreConfig;
        C0ITX c0itx = new C0ITX();
        this.LJII = c0itx;
        AnonymousClass1370 anonymousClass1370 = new AnonymousClass1370(c0itx);
        this.LJI = anonymousClass1370;
        long j = config.LIZLLL;
        if (j > 0) {
            AnonymousClass1379 anonymousClass1379 = anonymousClass1370.LIZIZ;
            anonymousClass1379.b = j;
            C0ITX c0itx2 = anonymousClass1370.LIZJ;
            c0itx2.getClass();
            TransmitHandler handler = c0itx2.LIZ;
            Intrinsics.checkNotNullParameter(handler, "handler");
            anonymousClass1379.a = handler;
            handler.postDelayed(anonymousClass1379, anonymousClass1379.b);
        }
        C199994136v c199994136v = new C199994136v();
        this.LJFF = c199994136v;
        Context context2 = this.LIZ;
        if (context2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("appContext");
        }
        AnonymousClass1370 eventManager = this.LJI;
        if (eventManager == null) {
            Intrinsics.throwUninitializedPropertyAccessException("eventManager");
        }
        Map<String, C501140JeH> map = config.LIZIZ;
        Intrinsics.checkNotNullExpressionValue(map, "config.collectorConfigs");
        AnonymousClass1345 anonymousClass1345 = new AnonymousClass1345(map);
        String[] strArr = config.LJFF;
        Intrinsics.checkNotNullExpressionValue(strArr, "config.concernedCollectors");
        List<String> mainScoreConcernedCollectors = ArraysKt___ArraysKt.toList(strArr);
        String[] strArr2 = powerSubScoreConfig.LIZLLL;
        Intrinsics.checkNotNullExpressionValue(strArr2, "powerSubScoreConfig.concernedCollectors");
        List<String> powerScoreConcernedCollectors = ArraysKt___ArraysKt.toList(strArr2);
        Intrinsics.checkNotNullParameter(context2, "context");
        Intrinsics.checkNotNullParameter(eventManager, "eventManager");
        Intrinsics.checkNotNullParameter(mainScoreConcernedCollectors, "mainScoreConcernedCollectors");
        Intrinsics.checkNotNullParameter(powerScoreConcernedCollectors, "powerScoreConcernedCollectors");
        c199994136v.LIZIZ = context2;
        c199994136v.LIZJ = eventManager;
        c199994136v.LIZ = anonymousClass1345;
        c199994136v.LIZLLL = mainScoreConcernedCollectors;
        c199994136v.LJ = powerScoreConcernedCollectors;
        C199919133y c199919133y = C199919133y.LIZIZ;
        for (Map.Entry<String, C501140JeH> entry : anonymousClass1345.LIZ.entrySet()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("create(");
            sb.append(c199919133y);
            sb.append("): ");
            sb.append(entry.getKey());
            sb.append('-');
            sb.append(entry.getValue());
            StringBuilderCache.release(sb);
            C136P c136pLIZ = c199919133y.LIZ(entry.getKey());
            if (c136pLIZ != null) {
                C199995136w c199995136w = c199994136v.LJIIIIZZ;
                C501140JeH value = entry.getValue();
                c136pLIZ.LIZ = c199995136w;
                c136pLIZ.LIZLLL(value);
                c199994136v.LIZ(c136pLIZ);
            }
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("CollectManager init, collector size is ");
        sb2.append(c199994136v.LJFF.size());
        sb2.append(", concerned collectors,main:");
        sb2.append(mainScoreConcernedCollectors);
        sb2.append(",power:");
        sb2.append(powerScoreConcernedCollectors);
        StringBuilderCache.release(sb2);
        PredictManager predictManager = this.LJIIIIZZ;
        if (predictManager == null) {
            predictManager = new PredictManager();
            this.LJIIIIZZ = predictManager;
        }
        this.LIZLLL = predictManager;
        C199918133x c199918133x = this.LIZIZ;
        if (c199918133x == null) {
            Intrinsics.throwUninitializedPropertyAccessException("config");
        }
        C11HC c11hc = c199918133x.LIZ;
        Intrinsics.checkNotNullExpressionValue(c11hc, "config.predictEngine");
        C0ITX c0itx3 = this.LJII;
        if (c0itx3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("scheduler");
        }
        C199918133x c199918133x2 = this.LIZIZ;
        if (c199918133x2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("config");
        }
        int i = c199918133x2.LJII;
        C199918133x c199918133x3 = this.LIZIZ;
        if (c199918133x3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("config");
        }
        int i2 = c199918133x3.LJIIIIZZ;
        C199918133x c199918133x4 = this.LIZIZ;
        if (c199918133x4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("config");
        }
        C137B c137b = new C137B(c11hc, c0itx3, i, i2, c199918133x4.LJIIIZ);
        final PredictManager predictManager2 = this.LIZLLL;
        if (predictManager2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("predictManager");
        }
        Context context3 = this.LIZ;
        if (context3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("appContext");
        }
        predictManager2.getClass();
        Intrinsics.checkNotNullParameter(context3, "context");
        predictManager2.LIZIZ = c137b;
        C0ITX.LIZ(c137b.LIZIZ, new Runnable() { // from class: X.137D
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                predictManager2.LIZIZ();
            }
        });
        PredictManager predictManager3 = this.LIZLLL;
        if (predictManager3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("predictManager");
        }
        predictManager3.LIZ = this.LJIILJJIL;
        C137J c137j = new C137J() { // from class: X.1372
            @Override // X.C137J
            public final void onEvent(C19958512wG c19958512wG) {
                final C199998136z c199998136z = this.LIZ;
                c199998136z.getClass();
                long jUptimeMillis = SystemClock.uptimeMillis();
                long j2 = jUptimeMillis - c199998136z.LJIIL;
                C199918133x c199918133x5 = c199998136z.LIZIZ;
                if (c199918133x5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("config");
                }
                if (j2 < c199918133x5.LIZJ) {
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("skip prediction for frequency limitation, minInterval=");
                    C199918133x c199918133x6 = c199998136z.LIZIZ;
                    if (c199918133x6 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("config");
                    }
                    sb3.append(c199918133x6.LIZJ);
                    StringBuilderCache.release(sb3);
                    return;
                }
                c199998136z.LJIIL = jUptimeMillis;
                AnonymousClass1370 anonymousClass13702 = c199998136z.LJI;
                if (anonymousClass13702 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("eventManager");
                }
                anonymousClass13702.LIZIZ(new C19958512wG("on_predict", null));
                C0ITX c0itx4 = c199998136z.LJII;
                if (c0itx4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("scheduler");
                }
                C0ITX.LIZ(c0itx4, new Runnable() { // from class: X.1377
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        C199994136v c199994136v2 = c199998136z.LJFF;
                        if (c199994136v2 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("collectManager");
                        }
                        if (!c199994136v2.LJI) {
                            return;
                        }
                        C199994136v c199994136v3 = c199998136z.LJFF;
                        if (c199994136v3 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("collectManager");
                        }
                        Map<String, ? extends Object> mapLIZIZ = c199994136v3.LIZIZ("main_score");
                        PredictManager predictManager4 = c199998136z.LIZLLL;
                        if (predictManager4 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("predictManager");
                        }
                        predictManager4.LIZJ(mapLIZIZ);
                    }
                });
            }
        };
        C199918133x c199918133x5 = this.LIZIZ;
        if (c199918133x5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("config");
        }
        for (String event : c199918133x5.LJ) {
            if (!Intrinsics.areEqual(event, "on_predict")) {
                AnonymousClass1370 anonymousClass13702 = this.LJI;
                if (anonymousClass13702 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("eventManager");
                }
                Intrinsics.checkNotNullExpressionValue(event, "event");
                anonymousClass13702.LIZ(event, c137j);
            }
        }
        PowerSubScorePredictManager powerSubScorePredictManager = this.LJIIIZ;
        if (powerSubScorePredictManager == null) {
            powerSubScorePredictManager = new PowerSubScorePredictManager();
            this.LJIIIZ = powerSubScorePredictManager;
        }
        this.LJ = powerSubScorePredictManager;
        AnonymousClass1340 anonymousClass1340 = this.LIZJ;
        if (anonymousClass1340 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("powerSubScoreConfig");
        }
        C11HC c11hc2 = anonymousClass1340.LIZ;
        Intrinsics.checkNotNullExpressionValue(c11hc2, "powerSubScoreConfig.predictEngine");
        C0ITX c0itx4 = this.LJII;
        if (c0itx4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("scheduler");
        }
        AnonymousClass1340 anonymousClass13402 = this.LIZJ;
        if (anonymousClass13402 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("powerSubScoreConfig");
        }
        int i3 = anonymousClass13402.LJ;
        AnonymousClass1340 anonymousClass13403 = this.LIZJ;
        if (anonymousClass13403 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("powerSubScoreConfig");
        }
        int i4 = anonymousClass13403.LJFF;
        AnonymousClass1340 anonymousClass13404 = this.LIZJ;
        if (anonymousClass13404 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("powerSubScoreConfig");
        }
        C137A c137a = new C137A(c11hc2, c0itx4, i3, i4, anonymousClass13404.LJI);
        final PowerSubScorePredictManager powerSubScorePredictManager2 = this.LJ;
        if (powerSubScorePredictManager2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("powerSubScorePredictManager");
        }
        Context context4 = this.LIZ;
        if (context4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("appContext");
        }
        powerSubScorePredictManager2.getClass();
        Intrinsics.checkNotNullParameter(context4, "context");
        powerSubScorePredictManager2.LIZIZ = c137a;
        C0ITX.LIZ(c137a.LIZIZ, new Runnable() { // from class: X.137C
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                powerSubScorePredictManager2.LIZIZ();
            }
        });
        PowerSubScorePredictManager powerSubScorePredictManager3 = this.LJ;
        if (powerSubScorePredictManager3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("powerSubScorePredictManager");
        }
        powerSubScorePredictManager3.LIZ = this.LJIILL;
        C137J c137j2 = new C137J() { // from class: X.1371
            @Override // X.C137J
            public final void onEvent(C19958512wG c19958512wG) {
                final C199998136z c199998136z = this.LIZ;
                c199998136z.getClass();
                long jUptimeMillis = SystemClock.uptimeMillis();
                long j2 = jUptimeMillis - c199998136z.LJIILIIL;
                AnonymousClass1340 anonymousClass13405 = c199998136z.LIZJ;
                if (anonymousClass13405 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("powerSubScoreConfig");
                }
                if (j2 < anonymousClass13405.LIZIZ) {
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("skip power score prediction for frequency limitation, minInterval=");
                    AnonymousClass1340 anonymousClass13406 = c199998136z.LIZJ;
                    if (anonymousClass13406 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("powerSubScoreConfig");
                    }
                    sb3.append(anonymousClass13406.LIZIZ);
                    StringBuilderCache.release(sb3);
                    return;
                }
                c199998136z.LJIILIIL = jUptimeMillis;
                AnonymousClass1370 anonymousClass13703 = c199998136z.LJI;
                if (anonymousClass13703 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("eventManager");
                }
                anonymousClass13703.LIZIZ(new C19958512wG("on_power_score_predict", null));
                C0ITX c0itx5 = c199998136z.LJII;
                if (c0itx5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("scheduler");
                }
                C0ITX.LIZ(c0itx5, new Runnable() { // from class: X.1376
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        C199994136v c199994136v2 = c199998136z.LJFF;
                        if (c199994136v2 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("collectManager");
                        }
                        if (!c199994136v2.LJII) {
                            return;
                        }
                        C199994136v c199994136v3 = c199998136z.LJFF;
                        if (c199994136v3 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("collectManager");
                        }
                        Map<String, ? extends Object> mapLIZIZ = c199994136v3.LIZIZ("power_score");
                        PowerSubScorePredictManager powerSubScorePredictManager4 = c199998136z.LJ;
                        if (powerSubScorePredictManager4 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("powerSubScorePredictManager");
                        }
                        powerSubScorePredictManager4.LIZJ(mapLIZIZ);
                    }
                });
            }
        };
        AnonymousClass1340 anonymousClass13405 = this.LIZJ;
        if (anonymousClass13405 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("powerSubScoreConfig");
        }
        for (String event2 : anonymousClass13405.LIZJ) {
            if (!Intrinsics.areEqual(event2, "on_predict")) {
                AnonymousClass1370 anonymousClass13703 = this.LJI;
                if (anonymousClass13703 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("eventManager");
                }
                Intrinsics.checkNotNullExpressionValue(event2, "event");
                anonymousClass13703.LIZ(event2, c137j2);
            }
        }
    }
}
