package X;

import android.os.SystemClock;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import java.util.ArrayList;

/* renamed from: X.02bQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C662102bQ {
    public static long LIZ = 0;
    public static long LIZIZ = 0;
    public static boolean LIZJ = true;
    public static boolean LIZLLL;

    public static void LIZ() {
        C661402bJ.LIZ().LIZIZ(1, new InterfaceC661302bI() { // from class: X.02bV
            @Override // X.InterfaceC661302bI
            public final void onResult(boolean z) {
            }
        });
        C661402bJ c661402bJLIZ = C661402bJ.LIZ();
        InterfaceC659002av interfaceC659002av = new InterfaceC659002av() { // from class: X.02bR
            @Override // X.InterfaceC659002av
            public final void LIZ() {
                boolean z;
                boolean z2;
                if (C662102bQ.LIZLLL) {
                    boolean z3 = false;
                    if (C662102bQ.LIZ != 0) {
                        if (SystemClock.elapsedRealtime() - C662102bQ.LIZ < PageSessionHandleDelay.DEFAULT) {
                            z = true;
                        } else {
                            C662102bQ.LIZ = 0L;
                            z = false;
                        }
                    } else {
                        z = false;
                    }
                    if (z) {
                        C662102bQ.LIZJ = true;
                        C662102bQ.LIZIZ++;
                        return;
                    }
                    if (C662402bT.LIZLLL) {
                        if (C662102bQ.LIZIZ % C662402bT.LIZIZ != 0) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        C662102bQ.LIZJ = z2;
                        if (C662302bS.LIZJ) {
                            C662102bQ.LIZJ = false;
                            C662302bS.LIZJ = false;
                        } else if (!z2) {
                            if (C662302bS.LIZ && C662402bT.LIZJ && C662102bQ.LIZIZ % 2 == 0) {
                                C662302bS.LIZJ = true;
                                C662102bQ.LIZJ = true;
                            }
                            if (C662102bQ.LIZIZ > 180) {
                                C662102bQ.LIZIZ = C662402bT.LIZIZ;
                                C662302bS.LIZ();
                            }
                        }
                    } else {
                        long j = C662102bQ.LIZIZ;
                        long j2 = C662402bT.LIZIZ;
                        if (j % j2 == 0) {
                            z3 = true;
                        }
                        C662102bQ.LIZJ = z3;
                        if (C662102bQ.LIZIZ > 180 && z3) {
                            C662102bQ.LIZIZ = j2;
                            C662302bS.LIZ();
                        }
                    }
                    C662102bQ.LIZIZ++;
                }
            }
        };
        AbstractC660702bC abstractC660702bC = c661402bJLIZ.LIZLLL;
        if (abstractC660702bC != null && abstractC660702bC.LIZJ != 3 && !((ArrayList) c661402bJLIZ.LJ).contains(interfaceC659002av)) {
            ((ArrayList) c661402bJLIZ.LJ).add(interfaceC659002av);
        }
        LIZLLL = true;
    }
}
