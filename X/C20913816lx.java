package X;

import com.bytedance.android.live.revlink.impl.multianchor.ui.UILayout;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;

/* renamed from: X.16lx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C20913816lx {
    public final InterfaceC20901816k1 LIZ;

    public final C20902216k5 LJ() {
        InterfaceC20901816k1 interfaceC20901816k1 = this.LIZ;
        if (interfaceC20901816k1 != null) {
            return interfaceC20901816k1.A2();
        }
        return null;
    }

    public final boolean LIZIZ() {
        C20902216k5 c20902216k5LJ;
        boolean z = C170G.LIZ;
        if (C170G.LIZJ || (c20902216k5LJ = LJ()) == null || c20902216k5LJ.LJIIIZ() <= 4) {
            return false;
        }
        return true;
    }

    public final boolean LIZJ() {
        InterfaceC20901816k1 interfaceC20901816k1;
        InterfaceC20912116lg interfaceC20912116lgU1;
        AbstractC20930516oe abstractC20930516oeOv0;
        InterfaceC20901816k1 interfaceC20901816k12 = this.LIZ;
        InterfaceC20912116lg interfaceC20912116lgU12 = null;
        if (interfaceC20901816k12 != null) {
            interfaceC20912116lgU12 = interfaceC20901816k12.U1();
        }
        if ((interfaceC20912116lgU12 == null || (abstractC20930516oeOv0 = interfaceC20912116lgU12.Ov0()) == null || !abstractC20930516oeOv0.LIZIZ()) && (interfaceC20901816k1 = this.LIZ) != null && (interfaceC20912116lgU1 = interfaceC20901816k1.U1()) != null && interfaceC20912116lgU1.hm()) {
            return true;
        }
        return false;
    }

    public final boolean LJFF() {
        int iLJIIIZ;
        C20902216k5 c20902216k5LJ = LJ();
        if (c20902216k5LJ != null) {
            iLJIIIZ = c20902216k5LJ.LJIIIZ();
        } else {
            iLJIIIZ = 0;
        }
        if (!LIZLLL(iLJIIIZ)) {
            return false;
        }
        C20952016s7 c20952016s7 = C20952016s7.LIZ;
        c20952016s7.getClass();
        if (!((Boolean) C20952016s7.LJFF.getValue(c20952016s7, C20952016s7.LIZIZ[3])).booleanValue()) {
            return false;
        }
        return true;
    }

    public C20913816lx(C20900616jp c20900616jp) {
        this.LIZ = c20900616jp;
    }

    public static boolean LIZLLL(int i) {
        C20952016s7 c20952016s7 = C20952016s7.LIZ;
        c20952016s7.getClass();
        for (Integer num : (Integer[]) C20952016s7.LJ.getValue(c20952016s7, C20952016s7.LIZIZ[2])) {
            if (num.intValue() == i) {
                return true;
            }
        }
        return false;
    }

    public final boolean LIZ(int i) {
        C20901716k0 c20901716k0I2;
        UILayout uILayoutLIZIZ;
        int iLJIIIZ;
        boolean z;
        InterfaceC20901816k1 interfaceC20901816k1 = this.LIZ;
        UILayout uILayoutLIZIZ2 = null;
        if (interfaceC20901816k1 != null) {
            c20901716k0I2 = interfaceC20901816k1.I2();
        } else {
            c20901716k0I2 = null;
        }
        if (c20901716k0I2 == null || !c20901716k0I2.LIZ(i)) {
            C20902216k5 c20902216k5LJ = LJ();
            if (c20902216k5LJ != null) {
                uILayoutLIZIZ = c20902216k5LJ.LIZIZ();
            } else {
                uILayoutLIZIZ = null;
            }
            if (uILayoutLIZIZ != UILayout.FULL) {
                C20902216k5 c20902216k5LJ2 = LJ();
                if (c20902216k5LJ2 != null) {
                    uILayoutLIZIZ2 = c20902216k5LJ2.LIZIZ();
                }
                if (uILayoutLIZIZ2 != UILayout.FULL_RECORD) {
                    C20902216k5 c20902216k5LJ3 = LJ();
                    if (c20902216k5LJ3 != null) {
                        iLJIIIZ = c20902216k5LJ3.LJIIIZ();
                    } else {
                        iLJIIIZ = 0;
                    }
                    C20952016s7 c20952016s7 = C20952016s7.LIZ;
                    c20952016s7.getClass();
                    for (Integer num : (Integer[]) C20952016s7.LIZJ.getValue(c20952016s7, C20952016s7.LIZIZ[0])) {
                        if (num.intValue() == iLJIIIZ) {
                            C20902216k5 c20902216k5LJ4 = LJ();
                            if (c20902216k5LJ4 != null && C20902216k5.LJI(c20902216k5LJ4)) {
                                z = true;
                            } else {
                                z = false;
                            }
                            if (z) {
                                C20952016s7 c20952016s72 = C20952016s7.LIZ;
                                c20952016s72.getClass();
                                ReadOnlyProperty readOnlyProperty = C20952016s7.LJFF;
                                KProperty<?>[] kPropertyArr = C20952016s7.LIZIZ;
                                if (!((Boolean) readOnlyProperty.getValue(c20952016s72, kPropertyArr[3])).booleanValue()) {
                                    c20952016s72.getClass();
                                    if (!((Boolean) C20952016s7.LJI.getValue(c20952016s72, kPropertyArr[4])).booleanValue()) {
                                        return false;
                                    }
                                }
                            } else {
                                C20952016s7 c20952016s73 = C20952016s7.LIZ;
                                c20952016s73.getClass();
                                return ((Boolean) C20952016s7.LJI.getValue(c20952016s73, C20952016s7.LIZIZ[4])).booleanValue();
                            }
                        }
                    }
                    return false;
                }
            }
        }
        return true;
    }
}
