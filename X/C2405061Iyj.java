package X;

import java.io.IOException;
import java.io.OutputStream;

/* renamed from: X.1Iyj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes50.dex */
public final class C2405061Iyj {
    public byte[] LIZ;
    public int LIZIZ;
    public int LIZJ;
    public int LIZLLL;
    public OutputStream LJ;

    public final void LIZ() throws IOException {
        int i = this.LIZIZ;
        int i2 = this.LIZLLL;
        int i3 = i - i2;
        if (i3 == 0) {
            return;
        }
        this.LJ.write(this.LIZ, i2, i3);
        if (this.LIZIZ >= this.LIZJ) {
            this.LIZIZ = 0;
        }
        this.LIZLLL = this.LIZIZ;
    }
}
