package X;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Jhm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C503310Jhm implements InterfaceC1208980hSP {
    public final Map<Integer, List<InterfaceC1210350hUc>> LIZ = new LinkedHashMap();

    public final List<InterfaceC1210350hUc> LIZJ(int i) {
        return (List) ((LinkedHashMap) this.LIZ).get(Integer.valueOf(i));
    }

    @Override // X.InterfaceC1208980hSP
    public final void LIZ(int i, C1208930hSK listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        List list = (List) ((LinkedHashMap) this.LIZ).get(Integer.valueOf(i));
        if (list != null) {
            list.remove(listener);
        }
    }

    @Override // X.InterfaceC1208980hSP
    public final void LIZIZ(int i, C1208930hSK listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        Map<Integer, List<InterfaceC1210350hUc>> map = this.LIZ;
        Integer numValueOf = Integer.valueOf(i);
        LinkedHashMap linkedHashMap = (LinkedHashMap) map;
        Object arrayList = linkedHashMap.get(numValueOf);
        if (arrayList == null) {
            arrayList = new ArrayList();
            linkedHashMap.put(numValueOf, arrayList);
        }
        List list = (List) arrayList;
        if (list.contains(listener)) {
            return;
        }
        list.add(listener);
    }
}
