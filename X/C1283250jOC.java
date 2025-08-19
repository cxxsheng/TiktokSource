package X;

import Y.ARunnableS155S0000000_27;
import com.ss.android.ugc.aweme.experiment.LockSampleAB;
import com.ss.android.ugc.aweme.lego.LegoExecutor;
import java.util.ArrayList;
import java.util.List;

/* renamed from: X.0jOC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1283250jOC {
    public static volatile int LIZ = -1;
    public static volatile long LIZIZ;
    public static final List<InterfaceC1283280jOF> LIZJ = new ArrayList();
    public static final ARunnableS155S0000000_27 LIZLLL = new ARunnableS155S0000000_27(86);

    public static void LIZ(final int i) {
        int i2 = 0;
        if (LIZ <= -1) {
            int i3 = 1 << i;
            if ((LockSampleAB.LIZ().LIZ() & i3) == i3 && LIZIZ <= 0) {
                LegoExecutor.INSTANCE.getLegoHandler().post(new Runnable() { // from class: X.0jOD
                    /* JADX WARN: Removed duplicated region for block: B:27:0x00da  */
                    /* JADX WARN: Removed duplicated region for block: B:28:0x00dd  */
                    /* JADX WARN: Removed duplicated region for block: B:34:0x0100  */
                    @Override // java.lang.Runnable
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                        To view partially-correct add '--show-bad-code' argument
                    */
                    public final void run() {
                        /*
                            Method dump skipped, instructions count: 260
                            To view this dump add '--comments-level debug' option
                        */
                        throw new UnsupportedOperationException("Method not decompiled: X.RunnableC1283260jOD.run():void");
                    }
                });
                LIZIZ = System.currentTimeMillis();
                return;
            }
        }
        if (((ArrayList) LIZJ).isEmpty()) {
            return;
        }
        while (true) {
            List<InterfaceC1283280jOF> list = LIZJ;
            if (i2 < ((ArrayList) list).size()) {
                InterfaceC1283280jOF interfaceC1283280jOF = (InterfaceC1283280jOF) ((ArrayList) list).get(i2);
                if (interfaceC1283280jOF != null) {
                    interfaceC1283280jOF.LIZ(i);
                }
                i2++;
            } else {
                return;
            }
        }
    }
}
