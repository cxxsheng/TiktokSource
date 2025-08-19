package X;

import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.1GRX, reason: invalid class name */
/* loaded from: classes48.dex */
public final class C1GRX {
    public static void LIZ(C1GRY c1gry) {
        C1500620p2n.LIZ.LIZ.getClass();
        C524120KaF c524120KaF = C524120KaF.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("reportImpl() >>> evenType: ");
        sb.append(c1gry.LIZ);
        sb.append(", businessType: ");
        sb.append(c1gry.LIZIZ);
        C524120KaF.LIZ(c524120KaF, StringBuilderCache.release(sb));
        InterfaceC939760aSB interfaceC939760aSB = (InterfaceC939760aSB) ServiceManager.getService(InterfaceC939760aSB.class);
        if (interfaceC939760aSB != null) {
            String str = c1gry.LIZ;
            if (str == null) {
                str = "";
            }
            String str2 = c1gry.LIZIZ;
            if (str2 == null) {
                str2 = "";
            }
            interfaceC939760aSB.reportTraceEvent(str, str2, c1gry.LIZJ, c1gry.LJ, c1gry.LIZLLL, c1gry.LJIIIZ, c1gry.LJIIJ, c1gry.LJFF, c1gry.LJII, c1gry.LJIIIIZZ, c1gry.LJI);
        }
    }
}
