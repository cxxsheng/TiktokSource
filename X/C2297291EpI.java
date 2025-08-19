package X;

import java.nio.ByteBuffer;

/* renamed from: X.1EpI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public class C2297291EpI {
    public int LIZ;
    public ByteBuffer LIZIZ;
    public int LIZJ;
    public int LIZLLL;

    /* JADX WARN: Type inference failed for: r0v1, types: [X.1EpM] */
    public C2297291EpI() {
        if (AbstractC2297341EpN.LIZ == null) {
            AbstractC2297341EpN.LIZ = new AbstractC2297341EpN() { // from class: X.1EpM
            };
        }
    }

    public final int LIZ(int i) {
        if (i < this.LIZLLL) {
            return this.LIZIZ.getShort(this.LIZJ + i);
        }
        return 0;
    }

    public final void LIZIZ(int i, ByteBuffer byteBuffer) {
        this.LIZIZ = byteBuffer;
        if (byteBuffer != null) {
            this.LIZ = i;
            int i2 = i - byteBuffer.getInt(i);
            this.LIZJ = i2;
            this.LIZLLL = this.LIZIZ.getShort(i2);
            return;
        }
        this.LIZ = 0;
        this.LIZJ = 0;
        this.LIZLLL = 0;
    }
}
