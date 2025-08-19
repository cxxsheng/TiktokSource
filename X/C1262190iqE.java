package X;

import java.nio.ByteBuffer;

/* renamed from: X.0iqE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public class C1262190iqE {
    public ByteBuffer LIZ;
    public int LIZIZ;
    public final byte[] LIZJ = new byte[4096];
    public final byte[] LIZLLL = new byte[4096];

    public final void LIZ(InterfaceC1262200iqF interfaceC1262200iqF) {
        if (interfaceC1262200iqF == null) {
            return;
        }
        this.LIZ.position(this.LIZIZ);
        int i = this.LIZ.getInt();
        for (int i2 = 0; i2 < i; i2++) {
            interfaceC1262200iqF.LIZ(C1262180iqD.LIZ(this.LIZ, this.LIZJ), this.LIZJ, C1262180iqD.LIZ(this.LIZ, this.LIZLLL), this.LIZLLL, this.LIZ.getInt());
        }
    }
}
