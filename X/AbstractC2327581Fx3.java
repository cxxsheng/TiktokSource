package X;

import io.noties.markwon.MarkwonConfiguration;
import io.noties.markwon.RenderProps;

/* renamed from: X.1Fx3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public abstract class AbstractC2327581Fx3 extends AbstractC2327651FxA {
    public abstract Object LJ(MarkwonConfiguration markwonConfiguration, RenderProps renderProps, InterfaceC2327701FxF interfaceC2327701FxF);

    @Override // X.AbstractC2327651FxA
    public final void LIZ(InterfaceC2299621Et3 interfaceC2299621Et3, C2327621Fx7 c2327621Fx7, InterfaceC2327701FxF interfaceC2327701FxF) {
        if (interfaceC2327701FxF.LIZ()) {
            AbstractC2327651FxA.LIZLLL(interfaceC2299621Et3, c2327621Fx7, interfaceC2327701FxF.LIZJ());
        }
        Object objLJ = LJ(interfaceC2299621Et3.LJJIIZI(), interfaceC2299621Et3.LJJI(), interfaceC2327701FxF);
        if (objLJ != null) {
            C2299081EsB.LJFF(interfaceC2299621Et3.builder(), objLJ, interfaceC2327701FxF.start(), interfaceC2327701FxF.end());
        }
    }
}
