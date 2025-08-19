package X;

import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0iYW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1251210iYW {
    public static final Map<String, C1251250iYa<InterfaceC1251240iYZ>> LIZ = new ConcurrentHashMap();

    public static void LIZ(InterfaceC1251240iYZ interfaceC1251240iYZ) {
        List<String> listLJIIIZ = interfaceC1251240iYZ.LJIIIZ();
        Intrinsics.checkExpressionValueIsNotNull(listLJIIIZ, "listener.listenMethodName()");
        for (String methodName : listLJIIIZ) {
            ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) LIZ;
            C1251250iYa c1251250iYa = (C1251250iYa) concurrentHashMap.get(methodName);
            if (c1251250iYa == null) {
                c1251250iYa = new C1251250iYa();
                Intrinsics.checkExpressionValueIsNotNull(methodName, "methodName");
                concurrentHashMap.put(methodName, c1251250iYa);
            }
            c1251250iYa.LIZ(interfaceC1251240iYZ);
        }
    }
}
