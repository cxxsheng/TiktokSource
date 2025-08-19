package X;

/* renamed from: X.1HoI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes49.dex */
public final class C2373111HoI extends C2372961Ho3 implements Comparable<C2373111HoI> {
    public static final C2373111HoI c = new C2373111HoI(0);

    @Override // X.C2372961Ho3, X.InterfaceC2372911Hny
    public final String toHuman() {
        return LJIIIIZZ("", "");
    }

    public C2373111HoI(int i) {
        super(i);
    }

    public final C2373101HoH LJII(int i) {
        return (C2373101HoH) LIZLLL(i);
    }

    @Override // java.lang.Comparable
    /* renamed from: LJI, reason: merged with bridge method [inline-methods] */
    public final int compareTo(C2373111HoI c2373111HoI) {
        if (this == c2373111HoI) {
            return 0;
        }
        int length = this.b.length;
        int length2 = c2373111HoI.b.length;
        int iMin = Math.min(length, length2);
        for (int i = 0; i < iMin; i++) {
            int iLIZIZ = LJII(i).compareTo(c2373111HoI.LJII(i));
            if (iLIZIZ != 0) {
                return iLIZIZ;
            }
        }
        if (length < length2) {
            return -1;
        }
        if (length <= length2) {
            return 0;
        }
        return 1;
    }

    public final String LJIIIIZZ(String str, String str2) {
        int length;
        StringBuilder sb = new StringBuilder(100);
        int length2 = this.b.length;
        sb.append(str);
        sb.append(str2);
        sb.append("catch ");
        for (int i = 0; i < length2; i++) {
            C2373101HoH c2373101HoHLJII = LJII(i);
            if (i != 0) {
                sb.append(",\n");
                sb.append(str);
                sb.append("  ");
            }
            if (i == length2 - 1 && (length = this.b.length) != 0 && LJII(length - 1).a.equals(C2372771Hnk.d)) {
                sb.append("<any>");
            } else {
                sb.append(c2373101HoHLJII.a.toHuman());
            }
            sb.append(" -> ");
            sb.append(C2374501HqX.LIZLLL(c2373101HoHLJII.b));
        }
        return sb.toString();
    }
}
