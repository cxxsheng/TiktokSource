package X;

import com.xiaomi.mipush.sdk.Constants;

/* renamed from: X.0iq4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public class C1262090iq4 implements InterfaceC1262200iqF {
    public final StringBuilder LIZ = new StringBuilder();
    public final char[] LIZIZ = new char[4096];
    public int LIZJ = 0;

    @Override // X.InterfaceC1262200iqF
    public final void LIZ(int i, byte[] bArr, int i2, byte[] bArr2, int i3) {
        int i4 = this.LIZJ;
        if (i4 < 40) {
            this.LIZJ = i4 + 1;
            StringBuilder sb = this.LIZ;
            sb.append("\tat ");
            char[] cArr = this.LIZIZ;
            C1262080iq3.LIZ(cArr, i, bArr);
            sb.append(cArr, 0, i);
            sb.append("(");
            char[] cArr2 = this.LIZIZ;
            C1262080iq3.LIZ(cArr2, i2, bArr2);
            sb.append(cArr2, 0, i2);
            sb.append(Constants.COLON_SEPARATOR);
            sb.append(i3);
            sb.append(")\n");
        }
    }
}
