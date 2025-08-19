package X;

import android.content.Context;
import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.1G1R, reason: invalid class name */
/* loaded from: classes47.dex */
public final class C1G1R {
    public final Context LIZ;
    public final boolean LIZIZ;
    public final boolean LIZJ;
    public final C0I63 LIZLLL;
    public final C444020HMn LJ;
    public final C1G1X LJFF;
    public final InterfaceC2329681G1b LJI;
    public C1G1V LJII;
    public final C1G28 LJIIIIZZ;
    public final InterfaceC445720HTb LJIIIZ;
    public final int LJIIJ;
    public final C0I65 LJIIJJI;
    public final C1G24 LJIIL;
    public final InterfaceC444860HPt LJIILIIL;
    public final C0I67 LJIILJJIL;
    public final C1G27 LJIILL;

    public C1G1R(C1G1T c1g1t) {
        this.LIZLLL = c1g1t.LIZ;
        this.LJFF = c1g1t.LIZIZ;
        this.LJI = c1g1t.LIZJ;
        this.LIZ = c1g1t.LIZLLL;
        C1G1V c1g1v = c1g1t.LJ;
        this.LJII = c1g1v == null ? new C1G1V(new C1G1U()) : c1g1v;
        this.LIZIZ = c1g1t.LJFF;
        this.LJIIIIZZ = c1g1t.LJI;
        this.LJIIIZ = c1g1t.LJII;
        this.LIZJ = c1g1t.LJIIIIZZ;
        int i = c1g1t.LJIIIZ;
        this.LJIIJ = i <= 0 ? 1024 : i;
        this.LJIIJJI = c1g1t.LJIIJ;
        this.LJIIL = c1g1t.LJIIJJI;
        this.LJIILIIL = c1g1t.LJIIL;
        this.LJIILJJIL = c1g1t.LJIILIIL;
        this.LJIILL = c1g1t.LJIILJJIL;
        this.LJ = new C444020HMn();
        if (C1G1S.LJIIIZ()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("SDKConfig, init settings config:");
            sb.append(this.LJII);
            C444500HOj.LIZIZ(StringBuilderCache.release(sb));
        }
    }
}
