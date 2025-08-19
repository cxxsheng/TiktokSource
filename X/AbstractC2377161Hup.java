package X;

import java.util.List;

/* renamed from: X.1Hup, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes49.dex */
public abstract class AbstractC2377161Hup {
    public final void LIZ(List<? extends InterfaceC2377111Huk> list) {
        for (InterfaceC2377111Huk interfaceC2377111Huk : list) {
            if (interfaceC2377111Huk.LIZLLL()) {
                InterfaceC2377151Huo interfaceC2377151Huo = (InterfaceC2377151Huo) interfaceC2377111Huk;
                C2377181Hur c2377181Hur = (C2377181Hur) this;
                int length = c2377181Hur.LIZJ.length();
                c2377181Hur.LIZ(interfaceC2377151Huo.children());
                int length2 = c2377181Hur.LIZJ.length();
                if (length2 != length) {
                    c2377181Hur.LIZIZ.LIZIZ(c2377181Hur.LIZ, interfaceC2377151Huo, c2377181Hur.LIZJ, length, length2);
                }
            } else {
                ((C2377181Hur) this).LIZJ.append((CharSequence) ((InterfaceC2377121Hul) interfaceC2377111Huk).LIZIZ());
            }
        }
    }
}
