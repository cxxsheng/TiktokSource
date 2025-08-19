package X;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;

/* renamed from: X.1Fx7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2327621Fx7 extends AbstractC2327761FxL {
    public final Map<String, AbstractC2327651FxA> LIZ;

    public C2327621Fx7(Map map) {
        this.LIZ = map;
    }

    public final AbstractC2327651FxA LIZIZ(String str) {
        return this.LIZ.get(str);
    }

    /* JADX WARN: Type inference failed for: r2v0, types: [X.1FxE] */
    /* JADX WARN: Type inference failed for: r2v1, types: [X.1FxD] */
    @Override // X.AbstractC2327761FxL
    public final void LIZ(final InterfaceC2299621Et3 interfaceC2299621Et3, C2327601Fx5 c2327601Fx5) {
        ?? r2 = new Object() { // from class: X.1FxE
            public final void LIZ(List<InterfaceC2327791FxO> list) {
                AbstractC2327651FxA abstractC2327651FxALIZIZ;
                for (InterfaceC2327791FxO interfaceC2327791FxO : list) {
                    if (interfaceC2327791FxO.isClosed() && (abstractC2327651FxALIZIZ = this.LIZIZ.LIZIZ(interfaceC2327791FxO.name())) != null) {
                        abstractC2327651FxALIZIZ.LIZ(interfaceC2299621Et3, this.LIZIZ, interfaceC2327791FxO);
                    }
                }
            }
        };
        if (((ArrayList) c2327601Fx5.LJFF).size() > 0) {
            ArrayList arrayList = new ArrayList(c2327601Fx5.LJFF);
            Collections.reverse(arrayList);
            r2.LIZ(arrayList);
            ((ArrayList) c2327601Fx5.LJFF).clear();
        } else {
            r2.LIZ(Collections.emptyList());
        }
        ?? r22 = new Object() { // from class: X.1FxD
            public final void LIZ(List<InterfaceC2327751FxK> list) {
                for (InterfaceC2327751FxK interfaceC2327751FxK : list) {
                    if (interfaceC2327751FxK.isClosed()) {
                        AbstractC2327651FxA abstractC2327651FxALIZIZ = this.LIZIZ.LIZIZ(interfaceC2327751FxK.name());
                        if (abstractC2327651FxALIZIZ != null) {
                            abstractC2327651FxALIZIZ.LIZ(interfaceC2299621Et3, this.LIZIZ, interfaceC2327751FxK);
                        } else {
                            LIZ(interfaceC2327751FxK.children());
                        }
                    }
                }
            }
        };
        C2327611Fx6 c2327611Fx6 = c2327601Fx5.LJI;
        while (true) {
            C2327611Fx6 c2327611Fx62 = c2327611Fx6.LJFF;
            if (c2327611Fx62 == null) {
                break;
            } else {
                c2327611Fx6 = c2327611Fx62;
            }
        }
        List<InterfaceC2327751FxK> listChildren = c2327611Fx6.children();
        if (listChildren.size() > 0) {
            r22.LIZ(listChildren);
        } else {
            r22.LIZ(Collections.emptyList());
        }
        c2327601Fx5.LJI = new C2327611Fx6("", 0, Collections.emptyMap(), null);
        ((ArrayList) c2327601Fx5.LJFF).clear();
        c2327601Fx5.LJI = new C2327611Fx6("", 0, Collections.emptyMap(), null);
    }
}
