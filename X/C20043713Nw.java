package X;

import com.ss.android.ugc.lib.video.bitrate.regulator.Shift;
import java.util.List;

/* renamed from: X.13Nw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public class C20043713Nw extends AbstractC20044013Nz {
    public InterfaceC20042713Nm LIZ() {
        C20043113Nq c20043113Nq = new C20043113Nq(this.LIZ);
        List<? extends C13O0> list = this.LIZIZ;
        c20043113Nq.LIZIZ = list;
        c20043113Nq.LIZJ = this.LIZJ;
        c20043113Nq.LIZLLL = this.LIZLLL;
        if (list != null && !list.isEmpty()) {
            c20043113Nq.LJ = new Shift[list.size()];
            for (int i = 0; i < list.size(); i++) {
                C13O0 c13o0 = list.get(i);
                c20043113Nq.LJ[i] = new Shift(c13o0.getBitRate(), c13o0.getNetworkLower() * 8000.0d, 8000.0d * c13o0.getNetworkUpper());
            }
        }
        return c20043113Nq;
    }

    public C20043713Nw(InterfaceC20043213Nr interfaceC20043213Nr) {
        super(interfaceC20043213Nr);
    }
}
