package X;

import okio.ByteString;

/* renamed from: X.1A7c, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes41.dex */
public final class C2178371A7c {
    public static final ByteString LIZLLL = ByteString.encodeUtf8(":status");
    public static final ByteString LJ = ByteString.encodeUtf8(":method");
    public static final ByteString LJFF = ByteString.encodeUtf8(":path");
    public static final ByteString LJI = ByteString.encodeUtf8(":scheme");
    public static final ByteString LJII = ByteString.encodeUtf8(":authority");
    public static final ByteString LJIIIIZZ = ByteString.encodeUtf8(":host");
    public static final ByteString LJIIIZ = ByteString.encodeUtf8(":version");
    public final ByteString LIZ;
    public final ByteString LIZIZ;
    public final int LIZJ;

    public final int hashCode() {
        return ((527 + this.LIZ.hashCode()) * 31) + this.LIZIZ.hashCode();
    }

    public final String toString() {
        return String.format("%s: %s", this.LIZ.utf8(), this.LIZIZ.utf8());
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C2178371A7c)) {
            return false;
        }
        C2178371A7c c2178371A7c = (C2178371A7c) obj;
        if (!this.LIZ.equals(c2178371A7c.LIZ) || !this.LIZIZ.equals(c2178371A7c.LIZIZ)) {
            return false;
        }
        return true;
    }

    public C2178371A7c(ByteString byteString, String str) {
        this(byteString, ByteString.encodeUtf8(str));
    }

    public C2178371A7c(String str, String str2) {
        this(ByteString.encodeUtf8(str), ByteString.encodeUtf8(str2));
    }

    public C2178371A7c(ByteString byteString, ByteString byteString2) {
        this.LIZ = byteString;
        this.LIZIZ = byteString2;
        this.LIZJ = byteString.size() + 32 + byteString2.size();
    }
}
