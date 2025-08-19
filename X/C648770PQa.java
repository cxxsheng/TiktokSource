package X;

import androidx.lifecycle.LifecycleOwner;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0PQa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C648770PQa {
    @JvmStatic
    public static C311420C2n LIZ() {
        C1627510sLS c1627510sLSLJFF = C183P.LJFF(C311420C2n.class);
        if (c1627510sLSLJFF instanceof C311420C2n) {
            return (C311420C2n) c1627510sLSLJFF;
        }
        return null;
    }

    @JvmStatic
    public static int LIZLLL() {
        InterfaceC648780PQb interfaceC648780PQbLIZJ = LIZJ();
        if (interfaceC648780PQbLIZJ != null) {
            return interfaceC648780PQbLIZJ.L0();
        }
        return 0;
    }

    @JvmStatic
    public static boolean LJIIIIZZ() {
        if (LIZIZ() == 2) {
            return true;
        }
        return false;
    }

    @JvmStatic
    public static int LIZIZ() {
        InterfaceC1702406ep<InterfaceC648780PQb> interfaceC1702406epZk1;
        InterfaceC648780PQb value;
        C311420C2n c311420C2nLIZ = LIZ();
        if (c311420C2nLIZ != null && (interfaceC1702406epZk1 = c311420C2nLIZ.Zk1()) != null && (value = interfaceC1702406epZk1.getValue()) != null) {
            return value.LJJJJI();
        }
        return 0;
    }

    @JvmStatic
    public static InterfaceC648780PQb LIZJ() {
        InterfaceC1702406ep<InterfaceC648780PQb> interfaceC1702406epZk1;
        C311420C2n c311420C2nLIZ = LIZ();
        if (c311420C2nLIZ != null && (interfaceC1702406epZk1 = c311420C2nLIZ.Zk1()) != null) {
            return interfaceC1702406epZk1.getValue();
        }
        return null;
    }

    @JvmStatic
    public static boolean LJ() {
        InterfaceC1702406ep<InterfaceC648780PQb> interfaceC1702406epZk1;
        InterfaceC648780PQb value;
        C311420C2n c311420C2nLIZ = LIZ();
        if (c311420C2nLIZ != null && (interfaceC1702406epZk1 = c311420C2nLIZ.Zk1()) != null && (value = interfaceC1702406epZk1.getValue()) != null) {
            return value.B6();
        }
        return false;
    }

    @JvmStatic
    public static boolean LJFF() {
        if (LJIIIIZZ()) {
            if (LIZLLL() == 3 || LIZLLL() == 4) {
                return true;
            }
            return false;
        }
        return false;
    }

    @JvmStatic
    public static boolean LJII() {
        if (C0PQX.LIZ.getValue().LIZ() == 0) {
            return true;
        }
        return false;
    }

    @JvmStatic
    public static boolean LJI() {
        Integer numValueOf;
        InterfaceC1702406ep<InterfaceC312270C5u> interfaceC1702406epLJJ;
        InterfaceC312270C5u value;
        C312290C5w c312290C5wLJJIII;
        InterfaceC1702406ep<InterfaceC312270C5u> interfaceC1702406epLJJ2;
        InterfaceC312270C5u value2;
        C312290C5w c312290C5wLJJIII2;
        C0C62 c0c62LIZJ = C313670CBe.LIZJ();
        Integer numValueOf2 = null;
        if (c0c62LIZJ != null && (interfaceC1702406epLJJ2 = c0c62LIZJ.LJJ()) != null && (value2 = interfaceC1702406epLJJ2.getValue()) != null && (c312290C5wLJJIII2 = value2.LJJIII()) != null) {
            numValueOf = Integer.valueOf(c312290C5wLJJIII2.LIZ);
        } else {
            numValueOf = null;
        }
        C0C62 c0c62LIZJ2 = C313670CBe.LIZJ();
        if (c0c62LIZJ2 != null && (interfaceC1702406epLJJ = c0c62LIZJ2.LJJ()) != null && (value = interfaceC1702406epLJJ.getValue()) != null && (c312290C5wLJJIII = value.LJJIII()) != null) {
            numValueOf2 = Integer.valueOf(c312290C5wLJJIII.LIZIZ);
        }
        if (numValueOf != null && numValueOf.intValue() == 9 && numValueOf2 != null && numValueOf2.intValue() == 61) {
            return true;
        }
        return false;
    }

    @JvmStatic
    public static void LJIIIZ(LifecycleOwner lifecycleOwner, Observer observer) {
        InterfaceC1702406ep<InterfaceC648780PQb> interfaceC1702406epZk1;
        InterfaceC648780PQb value;
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(observer, "observer");
        C311420C2n c311420C2nLIZ = LIZ();
        if (c311420C2nLIZ != null && (interfaceC1702406epZk1 = c311420C2nLIZ.Zk1()) != null && (value = interfaceC1702406epZk1.getValue()) != null) {
            value.pg(lifecycleOwner, observer);
        }
    }
}
