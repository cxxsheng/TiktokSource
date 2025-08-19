package X;

import com.adobe.xmp.XMPException;
import java.io.IOException;
import java.io.OutputStream;
import java.io.OutputStreamWriter;

/* renamed from: X.1Hsu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes49.dex */
public final class C2375971Hsu {
    public static void LIZ(C2375811Hse c2375811Hse, OutputStream outputStream, C2376001Hsx c2376001Hsx) {
        if (c2376001Hsx.LIZLLL(8192)) {
            c2375811Hse.a.LJIIZILJ();
        }
        C2375911Hso c2375911Hso = new C2375911Hso();
        try {
            c2375911Hso.LIZIZ = new C2221671Bqc(outputStream);
            c2375911Hso.LIZJ = new OutputStreamWriter(c2375911Hso.LIZIZ, c2376001Hsx.LJII());
            c2375911Hso.LIZ = c2375811Hse;
            c2375911Hso.LIZLLL = c2376001Hsx;
            c2375911Hso.LJFF = c2376001Hsx.LIZJ;
            c2375911Hso.LIZJ = new OutputStreamWriter(c2375911Hso.LIZIZ, c2376001Hsx.LJII());
            c2375911Hso.LIZLLL();
            String strLJII = c2375911Hso.LJII();
            c2375911Hso.LIZJ.flush();
            c2375911Hso.LIZ(strLJII.length());
            c2375911Hso.LJIIL(strLJII);
            c2375911Hso.LIZJ.flush();
            c2375911Hso.LIZIZ.close();
        } catch (IOException unused) {
            throw new XMPException("Error writing to the OutputStream", 0);
        }
    }
}
