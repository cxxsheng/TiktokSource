package X;

import com.google.zxing.FormatException;
import com.google.zxing.NotFoundException;
import com.google.zxing.oned.rss.expanded.decoders.CurrentParsingState;

/* renamed from: X.0wJs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1780290wJs {
    public final C1779130wI0 LIZ;
    public final CurrentParsingState LIZIZ = new CurrentParsingState();
    public final StringBuilder LIZJ = new StringBuilder();

    public C1780290wJs(C1779130wI0 c1779130wI0) {
        this.LIZ = c1779130wI0;
    }

    public final boolean LJ(int i) {
        if (i + 1 > this.LIZ.b) {
            return false;
        }
        int i2 = 0;
        do {
            int i3 = i2 + i;
            C1779130wI0 c1779130wI0 = this.LIZ;
            if (i3 < c1779130wI0.b) {
                if (i2 == 2) {
                    if (!c1779130wI0.LJFF(i + 2)) {
                        return false;
                    }
                } else if (c1779130wI0.LJFF(i3)) {
                    return false;
                }
                i2++;
            } else {
                return true;
            }
        } while (i2 < 5);
        return true;
    }

    public final int LIZJ(int i, int i2) {
        return LIZLLL(i, i2, this.LIZ);
    }

    public final String LIZ(StringBuilder sb, int i) throws NotFoundException, FormatException {
        String strValueOf = null;
        while (true) {
            C1780310wJu c1780310wJuLIZIZ = LIZIZ(i, strValueOf);
            String strLIZ = C21733419ur.LIZ(c1780310wJuLIZIZ.LIZIZ);
            if (strLIZ != null) {
                sb.append(strLIZ);
            }
            if (c1780310wJuLIZIZ.LIZLLL) {
                strValueOf = String.valueOf(c1780310wJuLIZIZ.LIZJ);
            } else {
                strValueOf = null;
            }
            int i2 = c1780310wJuLIZIZ.LIZ;
            if (i != i2) {
                i = i2;
            } else {
                return sb.toString();
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:202:0x03aa, code lost:
    
        return new X.C1780310wJu(r6, r15.LIZJ.toString());
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x0088, code lost:
    
        r3 = r0.LIZ;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x008a, code lost:
    
        if (r3 == null) goto L201;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x008e, code lost:
    
        if (r3.LIZLLL == false) goto L201;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x009d, code lost:
    
        return new X.C1780310wJu(r6, r15.LIZJ.toString(), r3.LIZJ);
     */
    /* JADX WARN: Removed duplicated region for block: B:110:0x01bc  */
    /* JADX WARN: Removed duplicated region for block: B:189:0x035e  */
    /* JADX WARN: Removed duplicated region for block: B:217:0x024a A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00d9  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x016a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final X.C1780310wJu LIZIZ(int r16, java.lang.String r17) throws com.google.zxing.FormatException {
        /*
            Method dump skipped, instructions count: 1000
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1780290wJs.LIZIZ(int, java.lang.String):X.0wJu");
    }

    public static int LIZLLL(int i, int i2, C1779130wI0 c1779130wI0) {
        int i3 = 0;
        for (int i4 = 0; i4 < i2; i4++) {
            if (c1779130wI0.LJFF(i + i4)) {
                i3 |= 1 << ((i2 - i4) - 1);
            }
        }
        return i3;
    }
}
