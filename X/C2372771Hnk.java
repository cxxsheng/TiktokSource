package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

/* renamed from: X.1Hnk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes49.dex */
public final class C2372771Hnk extends AbstractC2372851Hns {
    public static final ConcurrentMap<C2372761Hnj, C2372771Hnk> c = new ConcurrentHashMap(1000, 0.75f);
    public static final C2372771Hnk d;
    public static final C2372771Hnk e;
    public static final C2372771Hnk f;
    public final C2372761Hnj a;
    public C2372681Hnb b;

    @Override // X.AbstractC2372861Hnt
    public final String LJ() {
        return "type";
    }

    @Override // X.InterfaceC2372871Hnu
    public final C2372761Hnj getType() {
        return C2372761Hnj.r;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    @Override // X.InterfaceC2372911Hny
    public final String toHuman() {
        return this.a.toHuman();
    }

    public final C2372681Hnb LJFF() {
        if (this.b == null) {
            this.b = new C2372681Hnb(this.a.a);
        }
        return this.b;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("type{");
        sb.append(toHuman());
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    static {
        C2372771Hnk c2372771Hnk = new C2372771Hnk(C2372761Hnj.v);
        d = c2372771Hnk;
        C2372771Hnk c2372771Hnk2 = new C2372771Hnk(C2372761Hnj.y);
        C2372771Hnk c2372771Hnk3 = new C2372771Hnk(C2372761Hnj.z);
        C2372771Hnk c2372771Hnk4 = new C2372771Hnk(C2372761Hnj.A);
        C2372771Hnk c2372771Hnk5 = new C2372771Hnk(C2372761Hnj.B);
        C2372771Hnk c2372771Hnk6 = new C2372771Hnk(C2372761Hnj.C);
        C2372771Hnk c2372771Hnk7 = new C2372771Hnk(C2372761Hnj.E);
        C2372771Hnk c2372771Hnk8 = new C2372771Hnk(C2372761Hnj.D);
        C2372771Hnk c2372771Hnk9 = new C2372771Hnk(C2372761Hnj.F);
        C2372771Hnk c2372771Hnk10 = new C2372771Hnk(C2372761Hnj.G);
        C2372771Hnk c2372771Hnk11 = new C2372771Hnk(C2372761Hnj.H);
        C2372771Hnk c2372771Hnk12 = new C2372771Hnk(C2372761Hnj.I);
        C2372771Hnk c2372771Hnk13 = new C2372771Hnk(C2372761Hnj.f4997J);
        C2372771Hnk c2372771Hnk14 = new C2372771Hnk(C2372761Hnj.K);
        C2372771Hnk c2372771Hnk15 = new C2372771Hnk(C2372761Hnj.L);
        C2372771Hnk c2372771Hnk16 = new C2372771Hnk(C2372761Hnj.N);
        C2372771Hnk c2372771Hnk17 = new C2372771Hnk(C2372761Hnj.M);
        C2372771Hnk c2372771Hnk18 = new C2372771Hnk(C2372761Hnj.P);
        C2372771Hnk c2372771Hnk19 = new C2372771Hnk(C2372761Hnj.s);
        e = c2372771Hnk19;
        f = new C2372771Hnk(C2372761Hnj.u);
        LJI(c2372771Hnk);
        LJI(c2372771Hnk2);
        LJI(c2372771Hnk3);
        LJI(c2372771Hnk4);
        LJI(c2372771Hnk5);
        LJI(c2372771Hnk6);
        LJI(c2372771Hnk7);
        LJI(c2372771Hnk8);
        LJI(c2372771Hnk9);
        LJI(c2372771Hnk10);
        LJI(c2372771Hnk11);
        LJI(c2372771Hnk12);
        LJI(c2372771Hnk13);
        LJI(c2372771Hnk14);
        LJI(c2372771Hnk15);
        LJI(c2372771Hnk16);
        LJI(c2372771Hnk17);
        LJI(c2372771Hnk18);
        LJI(c2372771Hnk19);
    }

    @Override // X.AbstractC2372861Hnt
    public final int LIZLLL(AbstractC2372861Hnt abstractC2372861Hnt) {
        return this.a.a.compareTo(((C2372771Hnk) abstractC2372861Hnt).a.a);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C2372771Hnk) || this.a != ((C2372771Hnk) obj).a) {
            return false;
        }
        return true;
    }

    public C2372771Hnk(C2372761Hnj c2372761Hnj) {
        if (c2372761Hnj != null) {
            if (c2372761Hnj != C2372761Hnj.p) {
                this.a = c2372761Hnj;
                this.b = null;
                return;
            }
            throw new UnsupportedOperationException("KNOWN_NULL is not representable");
        }
        throw new NullPointerException("type == null");
    }

    public static void LJI(C2372771Hnk c2372771Hnk) {
        if (c.putIfAbsent(c2372771Hnk.a, c2372771Hnk) == null) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Attempted re-init of ");
        sb.append(c2372771Hnk);
        throw new IllegalStateException(StringBuilderCache.release(sb));
    }
}
