package X;

import com.bytedance.android.live.broadcast.bgbroadcast.game.Command;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0nnG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public class C1452550nnG {
    public final String LIZ;
    public Command LIZIZ;
    public final /* synthetic */ C1452540nnF LIZJ;

    public boolean LIZJ(Command cmd) {
        Intrinsics.checkNotNullParameter(cmd, "cmd");
        int i = C1452380nmz.LIZ[cmd.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i != 4) {
                        if (i != 5) {
                            return false;
                        }
                        C1452540nnF c1452540nnF = this.LIZJ;
                        C1452540nnF.LJIIJJI(c1452540nnF, c1452540nnF.LJIILIIL, null, 6);
                        return true;
                    }
                    C1452540nnF c1452540nnF2 = this.LIZJ;
                    C1452540nnF.LJIIJJI(c1452540nnF2, c1452540nnF2.LJIIJ, null, 6);
                    return true;
                }
                C1452540nnF c1452540nnF3 = this.LIZJ;
                C1452540nnF.LJIIJJI(c1452540nnF3, c1452540nnF3.LJIIJJI, null, 6);
                return true;
            }
            C1456350ntO.LJIIIZ("back_to_front", null);
            C1452540nnF c1452540nnF4 = this.LIZJ;
            C1452540nnF.LJIIJJI(c1452540nnF4, c1452540nnF4.LJIIIZ, null, 6);
            return true;
        }
        C1452540nnF c1452540nnF5 = this.LIZJ;
        C1452540nnF.LJIIJJI(c1452540nnF5, c1452540nnF5.LJIIIIZZ, null, 6);
        return true;
    }

    public C1452550nnG(C1452540nnF c1452540nnF, String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        this.LIZJ = c1452540nnF;
        this.LIZ = name;
    }

    public void LIZ(C1452550nnG oldState, C1452550nnG currentState) {
        Intrinsics.checkNotNullParameter(oldState, "oldState");
        Intrinsics.checkNotNullParameter(currentState, "currentState");
        Iterator it = ((ArrayList) this.LIZJ.LJFF).iterator();
        while (it.hasNext()) {
            ((InterfaceC1452630nnO) it.next()).LJIILJJIL(oldState, currentState);
        }
    }

    public void LIZIZ(C1452550nnG currentState, C1452550nnG newState) {
        Intrinsics.checkNotNullParameter(currentState, "currentState");
        Intrinsics.checkNotNullParameter(newState, "newState");
        Iterator<InterfaceC1452630nnO> it = this.LIZJ.LJFF.iterator();
        while (it.hasNext()) {
            it.next().LJIILIIL(currentState, newState);
        }
    }
}
