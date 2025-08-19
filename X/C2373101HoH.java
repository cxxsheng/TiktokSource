package X;

/* renamed from: X.1HoH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes49.dex */
public class C2373101HoH implements Comparable<C2373101HoH> {
    public final C2372771Hnk a;
    public final int b;

    public final int hashCode() {
        return (this.b * 31) + this.a.hashCode();
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C2373101HoH) || compareTo((C2373101HoH) obj) != 0) {
            return false;
        }
        return true;
    }

    @Override // java.lang.Comparable
    /* renamed from: LIZIZ, reason: merged with bridge method [inline-methods] */
    public final int compareTo(C2373101HoH c2373101HoH) {
        int i = this.b;
        int i2 = c2373101HoH.b;
        if (i < i2) {
            return -1;
        }
        if (i > i2) {
            return 1;
        }
        return this.a.compareTo(c2373101HoH.a);
    }

    public C2373101HoH(C2372771Hnk c2372771Hnk, int i) {
        if (i >= 0) {
            this.b = i;
            this.a = c2372771Hnk;
            return;
        }
        throw new IllegalArgumentException("handler < 0");
    }
}
