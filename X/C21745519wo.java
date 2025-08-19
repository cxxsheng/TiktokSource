package X;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.zip.Deflater;
import java.util.zip.DeflaterOutputStream;

/* renamed from: X.19wo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes41.dex */
public final class C21745519wo {
    public int LIZIZ;
    public Deflater LIZLLL;
    public boolean LJ;
    public int LIZ = -1;
    public boolean LIZJ = true;

    public final void LIZ(InputStream inputStream, OutputStream outputStream) throws IOException {
        Deflater deflater = this.LIZLLL;
        if (deflater == null) {
            deflater = new Deflater(this.LIZ, this.LIZJ);
            deflater.setStrategy(this.LIZIZ);
            if (this.LJ) {
                this.LIZLLL = deflater;
            }
        } else {
            deflater.reset();
        }
        DeflaterOutputStream deflaterOutputStream = new DeflaterOutputStream(outputStream, deflater, 32768);
        C21745619wp.LIZ(inputStream, deflaterOutputStream);
        deflaterOutputStream.finish();
        deflaterOutputStream.flush();
    }
}
