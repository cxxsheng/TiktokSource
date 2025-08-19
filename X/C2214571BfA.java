package X;

/* renamed from: X.1BfA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes43.dex */
public final class C2214571BfA implements InterfaceC2214581BfB {
    public static final C2214571BfA LIZJ;
    public static final C2214571BfA LIZLLL;
    public final String LIZ;
    public final byte LIZIZ;

    public final String toString() {
        return this.LIZ;
    }

    static {
        C2214571BfA[] c2214571BfAArr = new C2214571BfA[256];
        int i = 0;
        do {
            c2214571BfAArr[i] = new C2214571BfA((byte) i);
            i++;
        } while (i < 256);
        LIZJ = c2214571BfAArr[0];
        LIZLLL = c2214571BfAArr[1];
    }

    public C2214571BfA(byte b) {
        char[] cArr = new char[2];
        C2214501Bf3.LIZ(b, 0, cArr);
        this.LIZ = new String(cArr);
        this.LIZIZ = b;
    }
}
