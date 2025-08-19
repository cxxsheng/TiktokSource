package X;

import com.bytedance.salamander.anniex.SLAnnieXMonitor;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.ALambdaS174S1100000_50;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1F6s, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2305671F6s {
    public static final C2305711F6w LJFF;
    public static final C2305671F6s LJI;
    public boolean LIZ;
    public final Map<String, SLAnnieXMonitor> LIZIZ = new LinkedHashMap();
    public C1547200qFv LIZJ = new C1547200qFv();
    public final ArrayList<C1F70> LIZLLL;
    public final SLAnnieXMonitor LJ;

    static {
        new C2305711F6w();
        new C2305711F6w();
        LJFF = new C2305711F6w();
        LJI = new C2305671F6s();
    }

    public C2305671F6s() {
        new ArrayList();
        this.LIZLLL = new ArrayList<>();
        this.LJ = new SLAnnieXMonitor("dummy");
    }

    public static void LIZIZ(String responseStr) {
        Intrinsics.checkNotNullParameter(responseStr, "responseStr");
        C2305691F6u c2305691F6u = C2305681F6t.LIZ;
        c2305691F6u.getClass();
        if (!LJI.LIZ) {
            C1F6A.LIZ.LIZIZ("HybridSettings", "disable parseSettingsWithV2Response");
        } else {
            C0IVM.LIZIZ.LIZ(new ALambdaS174S1100000_50(responseStr, (String) new ALambdaS174S1100000_50(c2305691F6u, responseStr, 12), 11));
        }
    }

    public final SLAnnieXMonitor LIZ(String sessionId) throws InterruptedException {
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        if (!this.LIZ) {
            return this.LJ;
        }
        SLAnnieXMonitor sLAnnieXMonitor = (SLAnnieXMonitor) ((LinkedHashMap) this.LIZIZ).get(sessionId);
        if (sLAnnieXMonitor != null) {
            return sLAnnieXMonitor;
        }
        C2305711F6w c2305711F6w = LJFF;
        c2305711F6w.LIZ();
        SLAnnieXMonitor sLAnnieXMonitor2 = (SLAnnieXMonitor) ((LinkedHashMap) this.LIZIZ).get(sessionId);
        if (sLAnnieXMonitor2 == null) {
            sLAnnieXMonitor2 = new SLAnnieXMonitor(sessionId);
            C950360ajH.LJ(this.LIZIZ, sessionId, sLAnnieXMonitor2);
        }
        c2305711F6w.LIZIZ();
        return sLAnnieXMonitor2;
    }
}
