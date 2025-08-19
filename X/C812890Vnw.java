package X;

import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.ranges.RangesKt___RangesKt;

/* renamed from: X.0Vnw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C812890Vnw {
    public static final InterfaceC812900Vnx[] LIZ;
    public static final Map<Integer, InterfaceC812900Vnx> LIZIZ;
    public static final /* synthetic */ C812890Vnw LIZJ = new C812890Vnw();

    static {
        InterfaceC812900Vnx[] interfaceC812900VnxArr = {C812850Vns.LIZIZ, C812860Vnt.LIZIZ, C812840Vnr.LIZIZ, C812870Vnu.LIZIZ};
        LIZ = interfaceC812900VnxArr;
        LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt___RangesKt.coerceAtLeast(MapsKt__MapsJVMKt.mapCapacity(interfaceC812900VnxArr.length), 16));
        for (InterfaceC812900Vnx interfaceC812900Vnx : interfaceC812900VnxArr) {
            linkedHashMap.put(Integer.valueOf(interfaceC812900Vnx.LIZ()), interfaceC812900Vnx);
        }
        LIZIZ = linkedHashMap;
    }
}
