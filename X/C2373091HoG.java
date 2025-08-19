package X;

/* renamed from: X.1HoG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes49.dex */
public class C2373091HoG implements Comparable<C2373091HoG> {
    public final int a;
    public final int b;
    public final C2373111HoI c;

    public final int hashCode() {
        return (((this.a * 31) + this.b) * 31) + this.c.hashCode();
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C2373091HoG) || compareTo((C2373091HoG) obj) != 0) {
            return false;
        }
        return true;
    }

    @Override // java.lang.Comparable
    /* renamed from: LIZIZ, reason: merged with bridge method [inline-methods] */
    public final int compareTo(C2373091HoG c2373091HoG) {
        int i = this.a;
        int i2 = c2373091HoG.a;
        if (i < i2) {
            return -1;
        }
        if (i > i2) {
            return 1;
        }
        int i3 = this.b;
        int i4 = c2373091HoG.b;
        if (i3 < i4) {
            return -1;
        }
        if (i3 > i4) {
            return 1;
        }
        return this.c.compareTo(c2373091HoG.c);
    }

    public C2373091HoG(int i, int i2, C2373111HoI c2373111HoI) {
        if (i >= 0) {
            if (i2 > i) {
                if (!c2373111HoI.a) {
                    this.a = i;
                    this.b = i2;
                    this.c = c2373111HoI;
                    return;
                }
                throw new IllegalArgumentException("handlers.isMutable()");
            }
            throw new IllegalArgumentException("end <= start");
        }
        throw new IllegalArgumentException("start < 0");
    }
}
