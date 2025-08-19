package X;

import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;

/* renamed from: X.0u6Z, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1695160u6Z {
    public final InterfaceC1694180u4z LIZ;
    public final InterfaceC1695210u6e LIZIZ;

    public final Map<String, String> LIZ() {
        String type;
        Map<String, String> mapEmptyMap;
        Map<String, String> mapEmptyMap2;
        Pair[] pairArr = new Pair[1];
        InterfaceC1694180u4z interfaceC1694180u4z = this.LIZ;
        if (interfaceC1694180u4z == null || (type = interfaceC1694180u4z.getType()) == null) {
            type = "";
        }
        pairArr[0] = TuplesKt.to("ce_content_pany_type", type);
        Map<String, String> mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(pairArr);
        InterfaceC1694180u4z interfaceC1694180u4z2 = this.LIZ;
        if (interfaceC1694180u4z2 == null || (mapEmptyMap = interfaceC1694180u4z2.getParamsMap()) == null) {
            mapEmptyMap = MapsKt__MapsKt.emptyMap();
        }
        mapMutableMapOf.putAll(mapEmptyMap);
        InterfaceC1695210u6e interfaceC1695210u6e = this.LIZIZ;
        if (interfaceC1695210u6e == null || (mapEmptyMap2 = interfaceC1695210u6e.LIZ()) == null) {
            mapEmptyMap2 = MapsKt__MapsKt.emptyMap();
        }
        mapMutableMapOf.putAll(mapEmptyMap2);
        return mapMutableMapOf;
    }

    public C1695160u6Z(AbstractC1694160u4x abstractC1694160u4x, InterfaceC1695210u6e interfaceC1695210u6e) {
        this.LIZ = abstractC1694160u4x;
        this.LIZIZ = interfaceC1695210u6e;
    }
}
