package X;

/* renamed from: X.0ijJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1257900ijJ implements InterfaceC1257940ijN {
    public final StringBuilder[] LIZ = new StringBuilder[32];
    public final byte[] LIZIZ = new byte[0];
    public int LIZJ = -1;
    public boolean LIZLLL;

    @Override // X.InterfaceC1257940ijN
    public final StringBuilder get() {
        StringBuilder sb;
        synchronized (this.LIZIZ) {
            int i = this.LIZJ;
            sb = null;
            if (i >= 0 && i < 32) {
                StringBuilder[] sbArr = this.LIZ;
                StringBuilder sb2 = sbArr[i];
                sbArr[i] = null;
                this.LIZJ = i - 1;
                sb = sb2;
            }
        }
        if (sb == null) {
            return new StringBuilder();
        }
        return sb;
    }

    @Override // X.InterfaceC1257940ijN
    public final String LIZ(StringBuilder sb) {
        String string = sb.toString();
        if (sb.length() <= 4096 && !this.LIZLLL) {
            sb.setLength(0);
            synchronized (this.LIZIZ) {
                int i = this.LIZJ + 1;
                if (i < 32 && i >= 0) {
                    this.LIZJ = i;
                    this.LIZ[i] = sb;
                    return string;
                }
                return string;
            }
        }
        return string;
    }
}
