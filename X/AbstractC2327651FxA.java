package X;

import java.util.Collection;

/* renamed from: X.1FxA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public abstract class AbstractC2327651FxA {
    public abstract void LIZ(InterfaceC2299621Et3 interfaceC2299621Et3, C2327621Fx7 c2327621Fx7, InterfaceC2327701FxF interfaceC2327701FxF);

    public CharSequence LIZIZ(AbstractC2327671FxC abstractC2327671FxC, C2327521Fwx c2327521Fwx) {
        return null;
    }

    public abstract Collection<String> LIZJ();

    public static void LIZLLL(InterfaceC2299621Et3 interfaceC2299621Et3, C2327621Fx7 c2327621Fx7, InterfaceC2327751FxK interfaceC2327751FxK) {
        for (InterfaceC2327751FxK interfaceC2327751FxK2 : interfaceC2327751FxK.children()) {
            if (interfaceC2327751FxK2.isClosed()) {
                AbstractC2327651FxA abstractC2327651FxALIZIZ = c2327621Fx7.LIZIZ(interfaceC2327751FxK2.name());
                if (abstractC2327651FxALIZIZ != null) {
                    abstractC2327651FxALIZIZ.LIZ(interfaceC2299621Et3, c2327621Fx7, interfaceC2327751FxK2);
                } else {
                    LIZLLL(interfaceC2299621Et3, c2327621Fx7, interfaceC2327751FxK2);
                }
            }
        }
    }
}
