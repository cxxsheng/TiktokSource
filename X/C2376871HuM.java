package X;

/* renamed from: X.1HuM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes49.dex */
public final class C2376871HuM implements InterfaceC603602Gx, Cloneable {
    public final String a;
    public final String b;

    @Override // X.InterfaceC603602Gx
    public final String getName() {
        return this.a;
    }

    @Override // X.InterfaceC603602Gx
    public final String getValue() {
        return this.b;
    }

    public final Object clone() {
        return super.clone();
    }

    public final int hashCode() {
        return C1621710sC6.LIZ(C1621710sC6.LIZ(17, this.a), this.b);
    }

    public final String toString() {
        int length = this.a.length();
        String str = this.b;
        if (str != null) {
            length += str.length() + 1;
        }
        C2376821HuH c2376821HuH = new C2376821HuH(length);
        c2376821HuH.LIZIZ(this.a);
        if (this.b != null) {
            c2376821HuH.LIZIZ("=");
            c2376821HuH.LIZIZ(this.b);
        }
        return c2376821HuH.toString();
    }

    public final boolean equals(Object obj) {
        if (obj == null) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof InterfaceC603602Gx)) {
            return false;
        }
        C2376871HuM c2376871HuM = (C2376871HuM) obj;
        if (!this.a.equals(c2376871HuM.a)) {
            return false;
        }
        String str = this.b;
        String str2 = c2376871HuM.b;
        if (str == null) {
            if (str2 != null) {
                return false;
            }
        } else if (!str.equals(str2)) {
            return false;
        }
        return true;
    }

    public C2376871HuM(String str, String str2) {
        if (str != null) {
            this.a = str;
            this.b = str2;
            return;
        }
        throw new IllegalArgumentException("Name may not be null");
    }
}
