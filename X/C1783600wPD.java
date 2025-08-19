package X;

import java.io.ByteArrayOutputStream;
import java.io.IOException;

/* renamed from: X.0wPD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1783600wPD {
    public static final char[] LJIIIZ = {'R', 'I', 'F', 'F'};
    public static final char[] LJIIJ = {'W', 'A', 'V', 'E'};
    public static final char[] LJIIJJI = {'f', 'm', 't', ' '};
    public static final char[] LJIIL = {'d', 'a', 't', 'a'};
    public int LIZ;
    public int LIZIZ;
    public int LIZJ;
    public short LIZLLL;
    public short LJ;
    public short LJFF;
    public int LJI;
    public int LJII;
    public short LJIIIIZZ;

    public final byte[] LIZLLL() throws IOException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        LIZ(byteArrayOutputStream, LJIIIZ);
        LIZIZ(byteArrayOutputStream, this.LIZ);
        LIZ(byteArrayOutputStream, LJIIJ);
        LIZ(byteArrayOutputStream, LJIIJJI);
        LIZIZ(byteArrayOutputStream, this.LIZIZ);
        LIZJ(byteArrayOutputStream, this.LIZLLL);
        LIZJ(byteArrayOutputStream, this.LJFF);
        LIZIZ(byteArrayOutputStream, this.LIZJ);
        LIZIZ(byteArrayOutputStream, this.LJII);
        LIZJ(byteArrayOutputStream, this.LJ);
        LIZJ(byteArrayOutputStream, this.LJIIIIZZ);
        LIZ(byteArrayOutputStream, LJIIL);
        LIZIZ(byteArrayOutputStream, this.LJI);
        byteArrayOutputStream.flush();
        byte[] byteArray = byteArrayOutputStream.toByteArray();
        byteArrayOutputStream.close();
        return byteArray;
    }

    public static void LIZ(ByteArrayOutputStream byteArrayOutputStream, char[] cArr) {
        for (char c : cArr) {
            byteArrayOutputStream.write(c);
        }
    }

    public static void LIZJ(ByteArrayOutputStream byteArrayOutputStream, int i) throws IOException {
        byteArrayOutputStream.write(new byte[]{(byte) ((i << 24) >> 24), (byte) ((i << 16) >> 24)});
    }

    public static void LIZIZ(ByteArrayOutputStream byteArrayOutputStream, int i) throws IOException {
        byteArrayOutputStream.write(new byte[]{(byte) ((i << 24) >> 24), (byte) ((i << 16) >> 24), (byte) ((i << 8) >> 24), (byte) (i >> 24)});
    }
}
