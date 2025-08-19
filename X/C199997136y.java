package X;

import android.content.Context;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.pythia.predict.PowerSubScorePredictManager;
import com.bytedance.pythia.predict.PredictManager;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.136y, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public class C199997136y {
    public static volatile C199998136z LIZ;
    public static C199998136z LIZIZ;

    public static void LIZLLL(C19958512wG event) {
        C199998136z c199998136z = LIZIZ;
        if (c199998136z != null) {
            Intrinsics.checkNotNullParameter(event, "event");
            AnonymousClass1370 anonymousClass1370 = c199998136z.LJI;
            if (anonymousClass1370 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("eventManager");
            }
            anonymousClass1370.LIZIZ(event);
        }
    }

    public static void LIZJ(Context appContext) {
        if (LIZIZ == null && LIZ == null) {
            synchronized (C199997136y.class) {
                if (LIZ == null) {
                    C199998136z c199998136z = new C199998136z();
                    Intrinsics.checkNotNullParameter(appContext, "appContext");
                    if (c199998136z.LJIIIIZZ == null) {
                        PredictManager predictManager = new PredictManager();
                        predictManager.LIZIZ();
                        c199998136z.LJIIIIZZ = predictManager;
                    }
                    if (c199998136z.LJIIIZ == null) {
                        PowerSubScorePredictManager powerSubScorePredictManager = new PowerSubScorePredictManager();
                        powerSubScorePredictManager.LIZIZ();
                        c199998136z.LJIIIZ = powerSubScorePredictManager;
                    }
                    LIZ = c199998136z;
                }
            }
        }
    }

    public static void LIZ(C136P collector) {
        C199998136z c199998136z = LIZIZ;
        if (c199998136z != null) {
            Intrinsics.checkNotNullParameter(collector, "collector");
            C199994136v c199994136v = c199998136z.LJFF;
            if (c199994136v == null) {
                Intrinsics.throwUninitializedPropertyAccessException("collectManager");
            }
            c199994136v.getClass();
            if (!c199994136v.LJFF.containsKey(collector.LIZIZ())) {
                AnonymousClass1345 anonymousClass1345 = c199994136v.LIZ;
                if (anonymousClass1345 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("config");
                }
                C501140JeH c501140JeH = anonymousClass1345.LIZ.get(collector.LIZIZ());
                collector.LIZ = c199994136v.LJIIIIZZ;
                collector.LIZLLL(c501140JeH);
                c199994136v.LIZ(collector);
            }
        }
    }

    public static void LJ(String source) {
        C199998136z c199998136z = LIZIZ;
        if (c199998136z != null) {
            c199998136z.getClass();
            Intrinsics.checkNotNullParameter(source, "source");
            C199918133x c199918133x = c199998136z.LIZIZ;
            if (c199918133x == null) {
                Intrinsics.throwUninitializedPropertyAccessException("config");
            }
            Set<String> set = c199918133x.LJI;
            if (set != null && !set.contains(source)) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("requestUpdate: not allowed source=");
                sb.append(source);
                StringBuilderCache.release(sb);
                return;
            }
            AnonymousClass1370 anonymousClass1370 = c199998136z.LJI;
            if (anonymousClass1370 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("eventManager");
            }
            anonymousClass1370.LIZIZ(new C19958512wG("request_update", source));
        }
    }

    public static void LIZIZ(Context context, C199918133x c199918133x, AnonymousClass1340 anonymousClass1340) {
        C199998136z c199998136z;
        if (LIZIZ != null) {
            return;
        }
        synchronized (C199997136y.class) {
            if (LIZIZ == null) {
                if (LIZ != null) {
                    c199998136z = LIZ;
                } else {
                    c199998136z = new C199998136z();
                }
                c199998136z.LIZ(context, c199918133x, anonymousClass1340);
                LIZIZ = c199998136z;
                if (LIZ == null) {
                    LIZ = c199998136z;
                }
            }
        }
    }
}
