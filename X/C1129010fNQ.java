package X;

import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0fNQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1129010fNQ {
    public static final Map<String, InterfaceC1129150fNe> LIZ = new LinkedHashMap();
    public static final Map<String, Function1<InterfaceC1129060fNV, InterfaceC1129150fNe>> LIZIZ = new LinkedHashMap();

    public static InterfaceC1129150fNe LIZ(C1129130fNc layerInfo) {
        Intrinsics.checkNotNullParameter(layerInfo, "layerInfo");
        layerInfo.LIZIZ.getType();
        String strLIZ = C1129030fNS.LIZ("pendant", layerInfo.LIZIZ.getName());
        Map<String, InterfaceC1129150fNe> map = LIZ;
        if (map.containsKey(strLIZ)) {
            return (InterfaceC1129150fNe) ((LinkedHashMap) map).get(strLIZ);
        }
        InterfaceC1129060fNV interfaceC1129060fNV = layerInfo.LIZIZ;
        Function1 function1 = (Function1) ((LinkedHashMap) LIZIZ).get(strLIZ);
        if (function1 == null) {
            return null;
        }
        InterfaceC1129150fNe interfaceC1129150fNe = (InterfaceC1129150fNe) function1.invoke(interfaceC1129060fNV);
        Map mapLIZ = C1129000fNP.LIZ();
        mapLIZ.putAll(C1129000fNP.LIZJ(interfaceC1129060fNV));
        C1121410fBA.LIZ("ug_pendant_create", mapLIZ);
        interfaceC1129150fNe.LLLIIL(layerInfo);
        return interfaceC1129150fNe;
    }
}
