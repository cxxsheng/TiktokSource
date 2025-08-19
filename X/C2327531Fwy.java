package X;

import android.text.style.UnderlineSpan;
import java.util.Arrays;
import java.util.Collection;

/* renamed from: X.1Fwy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public class C2327531Fwy extends AbstractC2327651FxA {
    @Override // X.AbstractC2327651FxA
    public final Collection<String> LIZJ() {
        return Arrays.asList("u", "ins");
    }

    @Override // X.AbstractC2327651FxA
    public void LIZ(InterfaceC2299621Et3 interfaceC2299621Et3, C2327621Fx7 c2327621Fx7, InterfaceC2327701FxF interfaceC2327701FxF) {
        if (interfaceC2327701FxF.LIZ()) {
            AbstractC2327651FxA.LIZLLL(interfaceC2299621Et3, c2327621Fx7, interfaceC2327701FxF.LIZJ());
        }
        C2299081EsB.LJFF(interfaceC2299621Et3.builder(), new UnderlineSpan(), interfaceC2327701FxF.start(), interfaceC2327701FxF.end());
    }
}
