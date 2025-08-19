package X;

import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.136W, reason: invalid class name */
/* loaded from: classes36.dex */
public final class C136W implements InterfaceC199984136l {
    public static final C136W LIZIZ = new C136W();
    public final C199975136c LIZ;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PowerConfig{mConfig=");
        sb.append(this.LIZ);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public C136W() {
        C136X c136x = new C136X();
        c136x.LIZLLL = true;
        c136x.LIZJ = true;
        c136x.LJ = true;
        c136x.LJFF = true;
        c136x.LJII = true;
        c136x.LJI = true;
        c136x.LIZ = 30000;
        c136x.LIZIZ = false;
        this.LIZ = c136x.LIZ();
    }

    public C136W(C136V c136v) {
        C136X c136x = new C136X();
        c136x.LIZ = c136v.LIZ;
        c136x.LIZLLL = c136v.LIZJ;
        c136x.LIZJ = c136v.LIZIZ;
        c136x.LJ = c136v.LIZLLL;
        c136x.LJFF = c136v.LJ;
        c136x.LJII = c136v.LJI;
        c136x.LJI = c136v.LJFF;
        c136x.LIZIZ = false;
        this.LIZ = new C199975136c(c136x);
    }
}
