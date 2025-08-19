package X;

import com.bytedance.pythia.predict.PowerSubScorePredictManager;
import com.bytedance.pythia.predict.PredictManager;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1373, reason: invalid class name */
/* loaded from: classes36.dex */
public final class AnonymousClass1373 {
    public static InterfaceC1279060jHR LIZ() {
        PredictManager predictManager;
        if (C199997136y.LIZ == null || (predictManager = C199997136y.LIZ.LJIIIIZZ) == null) {
            return null;
        }
        return predictManager.LIZLLL;
    }

    public static InterfaceC1013140cMX LIZIZ() {
        if (C199997136y.LIZ == null) {
            return null;
        }
        C199998136z c199998136z = C199997136y.LIZ;
        c199998136z.getClass();
        PowerSubScorePredictManager powerSubScorePredictManager = c199998136z.LJIIIZ;
        if (powerSubScorePredictManager == null) {
            return null;
        }
        return powerSubScorePredictManager.LIZLLL;
    }

    public static void LIZJ(C137I observer) {
        C199998136z c199998136z = C199997136y.LIZIZ;
        if (c199998136z == null) {
            return;
        }
        c199998136z.getClass();
        Intrinsics.checkNotNullParameter(observer, "observer");
        c199998136z.LJIIJ.add(observer);
    }

    public static void LIZLLL(C137I observer) {
        C199998136z c199998136z = C199997136y.LIZIZ;
        if (c199998136z == null) {
            return;
        }
        c199998136z.getClass();
        Intrinsics.checkNotNullParameter(observer, "observer");
        c199998136z.LJIIJ.remove(observer);
    }
}
