package X;

import com.oplus.gallery.olive_decoder.reader.a;
import java.io.InputStream;
import java.util.logging.Logger;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1HVp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public final class C2363101HVp implements InterfaceC1784730wR2 {
    public final InterfaceC2338801Ga3 LIZIZ;
    public final a LIZJ;
    public C2363121HVr LIZLLL;
    public C2363141HVt LJ;
    public C2363111HVq LJFF;
    public final Logger LJI;

    public C2363101HVp(InterfaceC2338801Ga3 decodeSource) {
        Intrinsics.checkNotNullParameter(decodeSource, "decodeSource");
        this.LIZIZ = decodeSource;
        this.LIZJ = new a(decodeSource);
        this.LJI = Logger.getLogger("OLIVE.OLiveDecodeImpl");
    }

    @Override // X.InterfaceC1784730wR2
    public final boolean LIZIZ() {
        return this.LIZJ.LIZ();
    }

    @Override // X.InterfaceC1784730wR2
    public final InputStream LIZJ() {
        C2363111HVq c2363111HVq;
        C2363181HVx c2363181HVx;
        InputStream inputStreamB = this.LIZIZ.b();
        if (inputStreamB == null || (c2363111HVq = this.LJFF) == null || (c2363181HVx = c2363111HVq.LJI) == null || inputStreamB.skip(c2363181HVx.LIZIZ) != c2363181HVx.LIZIZ) {
            return null;
        }
        return inputStreamB;
    }

    /* JADX WARN: Removed duplicated region for block: B:45:0x0092  */
    @Override // X.InterfaceC1784730wR2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.io.InputStream LIZLLL() {
        /*
            Method dump skipped, instructions count: 235
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C2363101HVp.LIZLLL():java.io.InputStream");
    }

    /* JADX WARN: Removed duplicated region for block: B:222:0x0415  */
    @Override // X.InterfaceC1784730wR2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final X.C2363111HVq LIZ() throws com.adobe.xmp.XMPException, java.lang.NumberFormatException {
        /*
            Method dump skipped, instructions count: 1060
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C2363101HVp.LIZ():X.1HVq");
    }
}
