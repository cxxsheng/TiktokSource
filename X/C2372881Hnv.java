package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.concurrent.ConcurrentHashMap;

/* renamed from: X.1Hnv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes49.dex */
public final class C2372881Hnv implements InterfaceC2372871Hnu, InterfaceC2372911Hny, Comparable<C2372881Hnv> {
    public static final ConcurrentHashMap<Object, C2372881Hnv> c = new ConcurrentHashMap<>(10000, 0.75f);
    public static final C2372901Hnx d = new ThreadLocal<C2372891Hnw>() { // from class: X.1Hnx
        @Override // java.lang.ThreadLocal
        public final C2372891Hnw initialValue() {
            return new C2372891Hnw();
        }
    };
    public final int a;
    public final InterfaceC2372871Hnu b;

    @Override // X.InterfaceC2372871Hnu
    public final int LIZIZ() {
        return this.b.LIZIZ();
    }

    @Override // X.InterfaceC2372871Hnu
    public final C2372761Hnj getType() {
        return this.b.getType();
    }

    @Override // X.InterfaceC2372911Hny
    public final String toHuman() {
        return LJI(true);
    }

    public final String toString() {
        return LJI(false);
    }

    public final int LIZJ() {
        return this.b.getType().LIZLLL();
    }

    public final int hashCode() {
        return (this.b.hashCode() * 31) + this.a;
    }

    public final boolean LJ() {
        int i = this.b.getType().b;
        if (i != 4 && i != 7) {
            return false;
        }
        return true;
    }

    public final String LJFF() {
        int i = this.a;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("v");
        sb.append(i);
        return StringBuilderCache.release(sb);
    }

    public final C2372881Hnv LJII(int i) {
        if (this.a == i) {
            return this;
        }
        return LIZLLL(i, this.b);
    }

    @Override // java.lang.Comparable
    public final int compareTo(C2372881Hnv c2372881Hnv) {
        C2372881Hnv c2372881Hnv2 = c2372881Hnv;
        int i = this.a;
        int i2 = c2372881Hnv2.a;
        if (i < i2) {
            return -1;
        }
        if (i > i2) {
            return 1;
        }
        if (this != c2372881Hnv2) {
            int iCompareTo = this.b.getType().a.compareTo(c2372881Hnv2.b.getType().a);
            if (iCompareTo != 0) {
                return iCompareTo;
            }
            return 0;
        }
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2372881Hnv)) {
            if (!(obj instanceof C2372891Hnw)) {
                return false;
            }
            C2372891Hnw c2372891Hnw = (C2372891Hnw) obj;
            int i = c2372891Hnw.LIZ;
            InterfaceC2372871Hnu interfaceC2372871Hnu = c2372891Hnw.LIZIZ;
            if (this.a == i && this.b.equals(interfaceC2372871Hnu)) {
                return true;
            }
            return false;
        }
        C2372881Hnv c2372881Hnv = (C2372881Hnv) obj;
        int i2 = c2372881Hnv.a;
        InterfaceC2372871Hnu interfaceC2372871Hnu2 = c2372881Hnv.b;
        if (this.a == i2 && this.b.equals(interfaceC2372871Hnu2)) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0049  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.String LJI(boolean r4) {
        /*
            r3 = this;
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r0 = 40
            r2.<init>(r0)
            java.lang.String r0 = r3.LJFF()
            r2.append(r0)
            java.lang.String r0 = ":"
            r2.append(r0)
            X.1Hnu r0 = r3.b
            X.1Hnj r1 = r0.getType()
            r2.append(r1)
            X.1Hnu r0 = r3.b
            if (r1 == r0) goto L36
            java.lang.String r0 = "="
            r2.append(r0)
            if (r4 == 0) goto L49
            X.1Hnu r1 = r3.b
            boolean r0 = r1 instanceof X.C2372681Hnb
            if (r0 == 0) goto L3b
            X.1Hnb r1 = (X.C2372681Hnb) r1
            java.lang.String r0 = r1.LJFF()
            r2.append(r0)
        L36:
            java.lang.String r0 = r2.toString()
            return r0
        L3b:
            X.1Hnu r1 = r3.b
            boolean r0 = r1 instanceof X.AbstractC2372861Hnt
            if (r0 == 0) goto L49
            java.lang.String r0 = r1.toHuman()
            r2.append(r0)
            goto L36
        L49:
            X.1Hnu r0 = r3.b
            r2.append(r0)
            goto L36
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C2372881Hnv.LJI(boolean):java.lang.String");
    }

    public C2372881Hnv(int i, InterfaceC2372871Hnu interfaceC2372871Hnu) {
        if (i >= 0) {
            if (interfaceC2372871Hnu != null) {
                this.a = i;
                this.b = interfaceC2372871Hnu;
                return;
            }
            throw new NullPointerException("type == null");
        }
        throw new IllegalArgumentException("reg < 0");
    }

    public static C2372881Hnv LIZLLL(int i, InterfaceC2372871Hnu interfaceC2372871Hnu) {
        C2372881Hnv c2372881HnvPutIfAbsent;
        C2372891Hnw c2372891Hnw = d.get();
        c2372891Hnw.LIZ = i;
        c2372891Hnw.LIZIZ = interfaceC2372871Hnu;
        ConcurrentHashMap<Object, C2372881Hnv> concurrentHashMap = c;
        C2372881Hnv c2372881Hnv = concurrentHashMap.get(c2372891Hnw);
        if (c2372881Hnv == null && (c2372881HnvPutIfAbsent = concurrentHashMap.putIfAbsent((c2372881Hnv = new C2372881Hnv(c2372891Hnw.LIZ, c2372891Hnw.LIZIZ)), c2372881Hnv)) != null) {
            return c2372881HnvPutIfAbsent;
        }
        return c2372881Hnv;
    }
}
