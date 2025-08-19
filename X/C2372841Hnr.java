package X;

import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.1Hnr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes49.dex */
public final class C2372841Hnr<D, V> {
    public final C2372751Hni<D> LIZ;
    public final String LIZIZ;
    public final C2372821Hnp LIZJ;

    public final int hashCode() {
        return this.LIZ.hashCode() + (this.LIZIZ.hashCode() * 37);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.LIZ);
        sb.append(".");
        sb.append(this.LIZIZ);
        return StringBuilderCache.release(sb);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C2372841Hnr) {
            C2372841Hnr c2372841Hnr = (C2372841Hnr) obj;
            if (c2372841Hnr.LIZ.equals(this.LIZ) && c2372841Hnr.LIZIZ.equals(this.LIZIZ)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public C2372841Hnr(C2372751Hni<D> c2372751Hni, C2372751Hni<V> c2372751Hni2, String str) {
        if (c2372751Hni2 != null && str != null) {
            this.LIZ = c2372751Hni;
            this.LIZIZ = str;
            this.LIZJ = new C2372821Hnp(c2372751Hni.LIZJ, new C2372811Hno(new C2372681Hnb(str), new C2372681Hnb(c2372751Hni2.LIZ)));
            return;
        }
        throw null;
    }
}
