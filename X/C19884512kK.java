package X;

/* renamed from: X.12kK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public class C19884512kK implements C02GK, Cloneable {
    public final String a;
    public final String b;

    @Override // X.C02GK
    public final String getName() {
        return this.a;
    }

    @Override // X.C02GK
    public final String getValue() {
        return this.b;
    }

    public final Object clone() {
        return super.clone();
    }

    public final int hashCode() {
        int iHashCode;
        String str = this.a;
        int iHashCode2 = 0;
        if (str != null) {
            iHashCode = str.hashCode();
        } else {
            iHashCode = 0;
        }
        int i = 629 + iHashCode;
        String str2 = this.b;
        if (str2 != null) {
            iHashCode2 = str2.hashCode();
        }
        return (i * 37) + iHashCode2;
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [X.12kL] */
    public final String toString() {
        final int length = this.a.length();
        String str = this.b;
        if (str != null) {
            length += str.length() + 1;
        }
        ?? r1 = new Object(length) { // from class: X.12kL
            public char[] LIZ;
            public int LIZIZ;

            public final String toString() {
                return new String(this.LIZ, 0, this.LIZIZ);
            }

            {
                if (length >= 0) {
                    this.LIZ = new char[length];
                    return;
                }
                throw new IllegalArgumentException("Buffer capacity may not be negative");
            }

            public final void LIZ(String str2) {
                if (str2 == null) {
                    str2 = "null";
                }
                int length2 = str2.length();
                int i = this.LIZIZ + length2;
                char[] cArr = this.LIZ;
                if (i > cArr.length) {
                    char[] cArr2 = new char[Math.max(cArr.length << 1, i)];
                    System.arraycopy(this.LIZ, 0, cArr2, 0, this.LIZIZ);
                    this.LIZ = cArr2;
                }
                str2.getChars(0, length2, this.LIZ, this.LIZIZ);
                this.LIZIZ = i;
            }
        };
        r1.LIZ(this.a);
        if (this.b != null) {
            r1.LIZ("=");
            r1.LIZ(this.b);
        }
        return r1.toString();
    }

    public final boolean equals(Object obj) {
        if (obj == null) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C02GK)) {
            return false;
        }
        C19884512kK c19884512kK = (C19884512kK) obj;
        if (!this.a.equals(c19884512kK.a)) {
            return false;
        }
        String str = this.b;
        String str2 = c19884512kK.b;
        if (str == null) {
            if (str2 != null) {
                return false;
            }
        } else if (!str.equals(str2)) {
            return false;
        }
        return true;
    }

    public C19884512kK(String str, String str2) {
        if (str != null) {
            this.a = str;
            this.b = str2;
            return;
        }
        throw new IllegalArgumentException("Name may not be null");
    }
}
