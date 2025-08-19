package X;

import java.util.ArrayList;
import java.util.Iterator;

/* renamed from: X.1AmP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2193581AmP implements InterfaceC2193841Amp {
    public final ArrayList<InterfaceC2193841Amp> LIZ = new ArrayList<>();

    @Override // X.InterfaceC2193841Amp
    public final void LIZ() {
        Iterator<InterfaceC2193841Amp> it = this.LIZ.iterator();
        while (it.hasNext()) {
            it.next().LIZ();
        }
    }

    @Override // X.InterfaceC2193841Amp
    public final void LIZIZ() {
        Iterator<InterfaceC2193841Amp> it = this.LIZ.iterator();
        while (it.hasNext()) {
            it.next().LIZIZ();
        }
    }
}
