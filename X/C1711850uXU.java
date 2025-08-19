package X;

import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0uXU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1711850uXU extends AbstractC1727340uwT {
    public final String LIZ;

    public C1711850uXU(String str) {
        this.LIZ = str;
    }

    @Override // X.AbstractC1727340uwT
    public final Map<String, String> LIZJ(C1727330uwS engine, Map<String, String> params) {
        Intrinsics.checkNotNullParameter(engine, "engine");
        Intrinsics.checkNotNullParameter(params, "params");
        if (this.LIZ == null) {
            return MapsKt__MapsKt.emptyMap();
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Map<String, String> mapLJIILIIL = C20553215Nv.LIZIZ.LJIJJLI().LJIILIIL(this.LIZ);
        if (mapLJIILIIL != null) {
            linkedHashMap.putAll(mapLJIILIIL);
        }
        return linkedHashMap;
    }
}
