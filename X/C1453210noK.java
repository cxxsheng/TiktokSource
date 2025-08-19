package X;

import java.util.ArrayList;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0noK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1453210noK {
    public final C1453030no2 LIZ;

    public C1453210noK(C1453030no2 scene) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        this.LIZ = scene;
    }

    public static void LIZ(InterfaceC1447060neP interfaceC1447060neP, HashMap map, InterfaceC1447060neP... interfaceC1447060nePArr) {
        ArrayList arrayList = (ArrayList) map.get(interfaceC1447060neP);
        if (arrayList == null) {
            arrayList = new ArrayList();
        }
        for (InterfaceC1447060neP interfaceC1447060neP2 : interfaceC1447060nePArr) {
            arrayList.add(interfaceC1447060neP2.getName());
        }
        map.put(interfaceC1447060neP, arrayList);
    }
}
