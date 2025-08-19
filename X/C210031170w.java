package X;

import com.bytedance.tools.kcp.spongepreference.runtime.Preference;
import java.util.HashMap;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KProperty;

/* renamed from: X.170w, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C210031170w {
    @JvmStatic
    public static C210030170v LIZ() {
        C1627510sLS c1627510sLSLJFF = C183P.LJFF("random_check_data_context");
        if (c1627510sLSLJFF instanceof C210030170v) {
            return (C210030170v) c1627510sLSLJFF;
        }
        return null;
    }

    @JvmStatic
    public static boolean LIZIZ() {
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtZk1;
        C210030170v c210030170vLIZ = LIZ();
        if (c210030170vLIZ != null && (interfaceC1162204ZtZk1 = c210030170vLIZ.Zk1()) != null) {
            return interfaceC1162204ZtZk1.getValue().booleanValue();
        }
        return false;
    }

    @JvmStatic
    public static void LIZLLL(String source) {
        InterfaceC1616790s4A<String> interfaceC1616790s4AAl1;
        Intrinsics.checkNotNullParameter(source, "source");
        C210030170v c210030170vLIZ = LIZ();
        if (c210030170vLIZ != null && (interfaceC1616790s4AAl1 = c210030170vLIZ.al1()) != null) {
            interfaceC1616790s4AAl1.LIZ(source);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @JvmStatic
    public static void LIZJ(boolean z, boolean z2) {
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtZk1;
        AnonymousClass1768.LJIJJLI(z);
        C210030170v c210030170vLIZ = LIZ();
        if (c210030170vLIZ != null && (interfaceC1162204ZtZk1 = c210030170vLIZ.Zk1()) != null) {
            interfaceC1162204ZtZk1.setValue(Boolean.valueOf(z));
        }
        if (z && z2) {
            String currentUserId = ((C17PT) C658270Pl8.LIZ(C17PT.class)).getCurrentUserId();
            if (currentUserId == null) {
                currentUserId = "0";
            }
            Preference preference = AnonymousClass1768.LJJLIIIJLLLLLLLZ;
            KProperty<?>[] kPropertyArr = AnonymousClass1768.LIZ;
            HashMap map = (HashMap) preference.getValue(null, kPropertyArr[65]);
            map.put(currentUserId, Boolean.TRUE);
            preference.setValue(null, kPropertyArr[65], map);
        }
    }
}
