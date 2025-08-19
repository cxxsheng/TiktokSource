package X;

import java.io.IOException;

/* renamed from: X.19sV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes41.dex */
public final class C21718819sV extends AbstractC21718619sT {
    public C21718819sV(C21718719sU c21718719sU) {
        super(c21718719sU);
    }

    @Override // X.AbstractC21718619sT, java.io.DataInput
    public final int skipBytes(int i) {
        int i2 = 0;
        while (i2 < i) {
            int iSkipBytes = super.skipBytes(i - i2);
            if (iSkipBytes <= 0) {
                break;
            }
            i2 += iSkipBytes;
        }
        return i2;
    }

    public final void LIZ(int i) throws IOException {
        int i2 = readInt();
        if (i2 != i && i2 >= 1835009) {
            if (i2 != 1835009) {
                throw new IOException(String.format("Expected: 0x%08x, got: 0x%08x", 1835009, Integer.valueOf(i2)));
            }
        } else {
            LIZ(-1);
        }
    }
}
