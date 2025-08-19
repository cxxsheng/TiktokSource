package X;

import java.lang.ref.Reference;
import java.lang.ref.WeakReference;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0kPR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1322460kPR {
    public static final Map<String, WeakReference<InterfaceC1662260tFV>> LIZ = new LinkedHashMap();
    public static final Map<String, InterfaceC20076613aD> LIZIZ = new LinkedHashMap();
    public static final Map<String, List<WeakReference<InterfaceC20091213cZ>>> LIZJ = new LinkedHashMap();
    public static final Map<String, List<InterfaceC1319360kKR>> LIZLLL = new LinkedHashMap();

    public static void LIZIZ(String playerKey) {
        InterfaceC1662260tFV interfaceC1662260tFV;
        Intrinsics.checkNotNullParameter(playerKey, "playerKey");
        Reference reference = (Reference) ((LinkedHashMap) LIZ).get(playerKey);
        if (reference != null && (interfaceC1662260tFV = (InterfaceC1662260tFV) reference.get()) != null) {
            interfaceC1662260tFV.resume();
        }
    }

    public static void LIZ(String playerKey) {
        InterfaceC1662260tFV interfaceC1662260tFV;
        Intrinsics.checkNotNullParameter(playerKey, "playerKey");
        Map<String, WeakReference<InterfaceC1662260tFV>> map = LIZ;
        Reference reference = (Reference) ((LinkedHashMap) map).get(playerKey);
        if (reference != null && (interfaceC1662260tFV = (InterfaceC1662260tFV) reference.get()) != null) {
            interfaceC1662260tFV.release();
        }
        map.remove(playerKey);
        LIZIZ.remove(playerKey);
        LIZJ.remove(playerKey);
        LIZLLL.remove(playerKey);
    }

    public static void LIZJ(String playerKey) {
        Reference reference;
        InterfaceC1662260tFV interfaceC1662260tFV;
        Intrinsics.checkNotNullParameter(playerKey, "playerKey");
        InterfaceC20076613aD interfaceC20076613aD = (InterfaceC20076613aD) ((LinkedHashMap) LIZIZ).get(playerKey);
        if (interfaceC20076613aD != null && (reference = (Reference) ((LinkedHashMap) LIZ).get(playerKey)) != null && (interfaceC1662260tFV = (InterfaceC1662260tFV) reference.get()) != null) {
            interfaceC1662260tFV.LIZ(interfaceC20076613aD);
        }
    }
}
