package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.lang.ref.WeakReference;

/* renamed from: X.0g2E, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1154310g2E implements InterfaceC1154300g2D, InterfaceC1154320g2F {
    public boolean LIZ;
    public boolean LIZIZ;
    public final C1154350g2I LIZJ;
    public final C1154340g2H LIZLLL;

    @Override // X.InterfaceC1154320g2F
    public final boolean LIZ() {
        if (this.LIZIZ && this.LIZ) {
            return true;
        }
        return false;
    }

    public final void LIZIZ() {
        this.LIZJ.getClass();
        C1154350g2I.LIZIZ(true);
        C1154350g2I c1154350g2I = this.LIZJ;
        c1154350g2I.getClass();
        c1154350g2I.a = new WeakReference<>(this);
        C1154340g2H c1154340g2H = this.LIZLLL;
        c1154340g2H.a++;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(" ILuckyCatPage screenIncrement, currentCnt = ");
        sb.append(c1154340g2H.a);
        C1160410gC4.LIZJ("LuckyMonitor", StringBuilderCache.release(sb));
        c1154340g2H.LIZ();
    }

    public final void LIZJ() {
        this.LIZJ.getClass();
        C1154350g2I.LIZIZ(false);
        C1154340g2H c1154340g2H = this.LIZLLL;
        c1154340g2H.a--;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(" ILuckyCatPage screenDecrement, currentCnt = ");
        sb.append(c1154340g2H.a);
        C1160410gC4.LIZJ("LuckyMonitor", StringBuilderCache.release(sb));
        c1154340g2H.LIZ();
    }

    public final void LIZLLL(boolean z) {
        this.LIZ = z;
        if (z) {
            this.LIZJ.getClass();
            C1154350g2I.LIZIZ(true);
        } else {
            this.LIZJ.getClass();
            C1154350g2I.LIZIZ(false);
        }
    }

    public C1154310g2E(C1154350g2I c1154350g2I, C1154340g2H c1154340g2H) {
        this.LIZJ = c1154350g2I;
        this.LIZLLL = c1154340g2H;
    }
}
