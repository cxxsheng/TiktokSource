package X;

import java.io.IOException;
import java.io.StringWriter;
import java.io.Writer;

/* renamed from: X.0jEi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1277370jEi {
    public final Writer LIZ;
    public final int LIZIZ;
    public final StringBuffer LIZJ;
    public final StringBuffer LIZLLL;
    public final C1268200izv LJ;
    public final C1268200izv LJFF;

    public final void LIZIZ() {
        try {
            LIZ(this.LIZJ, this.LJ);
            LIZ(this.LIZLLL, this.LJFF);
            LIZJ();
            LIZ(this.LIZJ, this.LJ);
            while (this.LIZJ.length() != 0) {
                this.LJFF.write(10);
                LIZJ();
            }
            LIZ(this.LIZLLL, this.LJFF);
            while (this.LIZLLL.length() != 0) {
                this.LJ.write(10);
                LIZJ();
            }
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    public final void LIZJ() throws IOException {
        int iIndexOf;
        while (true) {
            int iIndexOf2 = this.LIZJ.indexOf("\n");
            if (iIndexOf2 < 0 || (iIndexOf = this.LIZLLL.indexOf("\n")) < 0) {
                return;
            }
            if (iIndexOf2 != 0) {
                this.LIZ.write(this.LIZJ.substring(0, iIndexOf2));
            }
            if (iIndexOf != 0) {
                Writer writer = this.LIZ;
                for (int i = this.LIZIZ - iIndexOf2; i > 0; i--) {
                    writer.write(32);
                }
                this.LIZ.write(this.LIZLLL.substring(0, iIndexOf));
            }
            this.LIZ.write(10);
            this.LIZJ.delete(0, iIndexOf2 + 1);
            this.LIZLLL.delete(0, iIndexOf + 1);
        }
    }

    public static void LIZ(StringBuffer stringBuffer, C1268200izv c1268200izv) {
        int length = stringBuffer.length();
        if (length != 0 && stringBuffer.charAt(length - 1) != '\n') {
            c1268200izv.write(10);
        }
    }

    public C1277370jEi(Writer writer, int i, int i2, String str) {
        if (writer != null) {
            if (i >= 1) {
                if (i2 >= 1) {
                    StringWriter stringWriter = new StringWriter(1000);
                    StringWriter stringWriter2 = new StringWriter(1000);
                    this.LIZ = writer;
                    this.LIZIZ = i;
                    this.LIZJ = stringWriter.getBuffer();
                    this.LIZLLL = stringWriter2.getBuffer();
                    this.LJ = new C1268200izv(stringWriter, i, "");
                    this.LJFF = new C1268200izv(stringWriter2, i2, str);
                    return;
                }
                throw new IllegalArgumentException("rightWidth < 1");
            }
            throw new IllegalArgumentException("leftWidth < 1");
        }
        throw new NullPointerException("out == null");
    }
}
