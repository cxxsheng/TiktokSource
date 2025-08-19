package X;

import com.adobe.xmp.XMPException;

/* renamed from: X.1Hna, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes49.dex */
public final class C2372671Hna {
    public final String LIZ;
    public int LIZIZ;

    public C2372671Hna(String str) {
        this.LIZ = str;
    }

    public final char LIZ() {
        if (this.LIZIZ < this.LIZ.length()) {
            return this.LIZ.charAt(this.LIZIZ);
        }
        return (char) 0;
    }

    public final char LIZIZ(int i) {
        if (i < this.LIZ.length()) {
            return this.LIZ.charAt(i);
        }
        return (char) 0;
    }

    public final int LIZJ(int i, String str) throws XMPException {
        char cLIZIZ = LIZIZ(this.LIZIZ);
        int i2 = 0;
        boolean z = false;
        while ('0' <= cLIZIZ && cLIZIZ <= '9') {
            i2 = (i2 * 10) + (cLIZIZ - '0');
            z = true;
            int i3 = this.LIZIZ + 1;
            this.LIZIZ = i3;
            cLIZIZ = LIZIZ(i3);
        }
        if (!z) {
            throw new XMPException(str, 5);
        }
        if (i2 > i) {
            return i;
        }
        if (i2 < 0) {
            return 0;
        }
        return i2;
    }

    public final boolean LIZLLL() {
        return this.LIZIZ < this.LIZ.length();
    }

    public final void LJ() {
        this.LIZIZ++;
    }
}
