package X;

/* renamed from: X.1HuL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes49.dex */
public final class C2376861HuL implements C1A6V, Cloneable {
    public final String a;
    public final String b;
    public final InterfaceC603602Gx[] c;

    @Override // X.C1A6V
    public final String getName() {
        return this.a;
    }

    @Override // X.C1A6V
    public final String getValue() {
        return this.b;
    }

    public final Object clone() {
        return super.clone();
    }

    @Override // X.C1A6V
    public final InterfaceC603602Gx[] getParameters() {
        return (InterfaceC603602Gx[]) this.c.clone();
    }

    public final int hashCode() {
        int iLIZ = C1621710sC6.LIZ(C1621710sC6.LIZ(17, this.a), this.b);
        int i = 0;
        while (true) {
            InterfaceC603602Gx[] interfaceC603602GxArr = this.c;
            if (i < interfaceC603602GxArr.length) {
                iLIZ = C1621710sC6.LIZ(iLIZ, interfaceC603602GxArr[i]);
                i++;
            } else {
                return iLIZ;
            }
        }
    }

    public final String toString() {
        C2376821HuH c2376821HuH = new C2376821HuH(64);
        c2376821HuH.LIZIZ(this.a);
        if (this.b != null) {
            c2376821HuH.LIZIZ("=");
            c2376821HuH.LIZIZ(this.b);
        }
        for (int i = 0; i < this.c.length; i++) {
            c2376821HuH.LIZIZ("; ");
            c2376821HuH.LIZIZ(String.valueOf(this.c[i]));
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
        if (!(obj instanceof C1A6V)) {
            return false;
        }
        C2376861HuL c2376861HuL = (C2376861HuL) obj;
        if (!this.a.equals(c2376861HuL.a)) {
            return false;
        }
        String str = this.b;
        String str2 = c2376861HuL.b;
        if (str == null) {
            if (str2 != null) {
                return false;
            }
        } else if (!str.equals(str2)) {
            return false;
        }
        InterfaceC603602Gx[] interfaceC603602GxArr = this.c;
        InterfaceC603602Gx[] interfaceC603602GxArr2 = c2376861HuL.c;
        if (interfaceC603602GxArr == null) {
            if (interfaceC603602GxArr2 != null) {
                return false;
            }
        } else {
            if (interfaceC603602GxArr2 == null || interfaceC603602GxArr.length != interfaceC603602GxArr2.length) {
                return false;
            }
            for (int i = 0; i < interfaceC603602GxArr.length; i++) {
                InterfaceC603602Gx interfaceC603602Gx = interfaceC603602GxArr[i];
                InterfaceC603602Gx interfaceC603602Gx2 = interfaceC603602GxArr2[i];
                if (interfaceC603602Gx == null) {
                    if (interfaceC603602Gx2 != null) {
                        return false;
                    }
                } else if (!interfaceC603602Gx.equals(interfaceC603602Gx2)) {
                    return false;
                }
            }
        }
        return true;
    }

    public C2376861HuL(String str, String str2, InterfaceC603602Gx[] interfaceC603602GxArr) {
        if (str != null) {
            this.a = str;
            this.b = str2;
            if (interfaceC603602GxArr != null) {
                this.c = interfaceC603602GxArr;
                return;
            } else {
                this.c = new InterfaceC603602Gx[0];
                return;
            }
        }
        throw new IllegalArgumentException("Name may not be null");
    }
}
