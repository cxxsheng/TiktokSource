package X;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.zip.InflaterInputStream;

/* renamed from: X.19xG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes41.dex */
public final class C21748319xG {
    public boolean LIZ = true;
    public C21749119xO LIZIZ;
    public boolean LIZJ;

    public final void LIZ(InputStream inputStream, OutputStream outputStream) throws IOException {
        C21749119xO c21749119xO;
        C21749119xO c21749119xO2 = this.LIZIZ;
        if (c21749119xO2 == null) {
            c21749119xO2 = new C21749119xO(this.LIZ);
            if (this.LIZJ) {
                this.LIZIZ = c21749119xO2;
            }
        } else {
            c21749119xO2.reset();
        }
        C21745619wp.LIZ(new InflaterInputStream(inputStream, c21749119xO2, 32768), outputStream);
        if (!this.LIZJ && (c21749119xO = this.LIZIZ) != null) {
            c21749119xO.LIZ();
            this.LIZIZ = null;
        }
    }
}
