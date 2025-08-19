package X;

import com.bytedance.android.live.revenue.model.extension.IMainRoom;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.IRoomBase;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;

/* renamed from: X.16yb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C20992216yb {
    public final InterfaceC1487320ohL LIZ;
    public final InterfaceC20901816k1 LIZIZ;

    public final C20992516ye LIZ() {
        InterfaceC20901816k1 interfaceC20901816k1 = this.LIZIZ;
        if (interfaceC20901816k1 != null) {
            return interfaceC20901816k1.U0();
        }
        return null;
    }

    public final boolean LJ() {
        C17G4 roomContext;
        IRoomBase iRoomBaseSF0;
        IMainRoom iMainRoom;
        Map<String, String> anchorAbMap;
        String str;
        C20992316yc c20992316yc = C20992316yc.LIZ;
        c20992316yc.getClass();
        int iIntValue = ((Number) C20992316yc.LJFF.getValue(c20992316yc, C20992316yc.LIZIZ[3])).intValue();
        if (iIntValue != 0) {
            if (iIntValue != 2) {
                return false;
            }
            return true;
        }
        InterfaceC1487320ohL interfaceC1487320ohL = this.LIZ;
        if (interfaceC1487320ohL == null || (roomContext = interfaceC1487320ohL.getRoomContext()) == null || (iRoomBaseSF0 = roomContext.sF0()) == null || (iMainRoom = (IMainRoom) ((IRoom) iRoomBaseSF0).castTo(IMainRoom.class)) == null || (anchorAbMap = iMainRoom.getAnchorAbMap()) == null || (str = anchorAbMap.get("live_revenue_link_spatial_enable")) == null || Integer.parseInt(str) != 1) {
            return false;
        }
        return true;
    }

    public static Object LIZLLL(int i) {
        HashMap<Integer, HashMap<Integer, C0P9U>> mapLIZ;
        C20992316yc c20992316yc = C20992316yc.LIZ;
        c20992316yc.getClass();
        ReadOnlyProperty readOnlyProperty = C20992316yc.LIZLLL;
        KProperty<?>[] kPropertyArr = C20992316yc.LIZIZ;
        C20993216yl c20993216yl = (C20993216yl) readOnlyProperty.getValue(c20992316yc, kPropertyArr[1]);
        if (i == 2) {
            C319360CXb c319360CXbLIZ = c20993216yl.LIZ();
            if (c319360CXbLIZ == null) {
                return null;
            }
            return c319360CXbLIZ.LIZ();
        }
        C319370CXc c319370CXcLIZIZ = ((C20993216yl) readOnlyProperty.getValue(c20992316yc, kPropertyArr[1])).LIZIZ();
        if (c319370CXcLIZIZ == null || (mapLIZ = c319370CXcLIZIZ.LIZ()) == null) {
            return null;
        }
        return mapLIZ.get(Integer.valueOf(i));
    }

    public static C0P9U LIZJ(int i) {
        C0P9U c0p9u;
        C0PPD c0ppd;
        C20992316yc c20992316yc = C20992316yc.LIZ;
        c20992316yc.getClass();
        HashMap<Integer, C0PPD> mapLIZ = ((C0PPC) C20992316yc.LIZJ.getValue(c20992316yc, C20992316yc.LIZIZ[0])).LIZ();
        if (mapLIZ == null || (c0ppd = mapLIZ.get(Integer.valueOf(i))) == null || (c0p9u = c0ppd.LIZIZ()) == null) {
            c0p9u = new C0P9U(0, 0, 100);
        }
        return new C0P9U(c0p9u.LJ(), c0p9u.LJFF(), c0p9u.LJI());
    }

    public static InterfaceC20993016yj LIZIZ(int i) {
        C0PPE c0ppe;
        float fLIZIZ;
        float fLIZJ;
        float fLIZLLL;
        float fLIZIZ2;
        float fLIZJ2;
        float fLIZLLL2;
        float fLIZJ3;
        C0PPD c0ppd;
        C20992316yc c20992316yc = C20992316yc.LIZ;
        c20992316yc.getClass();
        HashMap<Integer, C0PPD> mapLIZ = ((C0PPC) C20992316yc.LIZJ.getValue(c20992316yc, C20992316yc.LIZIZ[0])).LIZ();
        if (mapLIZ == null || (c0ppd = mapLIZ.get(Integer.valueOf(i))) == null || (c0ppe = c0ppd.LIZ()) == null) {
            c0ppe = new C0PPE(new C0PPF(1.0f, 0.0f, 0.0f), new C0PPF(0.0f, 1.0f, 0.0f), new C0PPF(0.0f, 0.0f, 1.0f));
        }
        Object obj = null;
        Object objLIZJ = ((InterfaceC20871816fB) C658270Pl8.LIZ(InterfaceC20871816fB.class)).getFactory().LIZJ(Reflection.getOrCreateKotlinClass(InterfaceC20993016yj.class), null);
        if (!(objLIZJ instanceof InterfaceC20993016yj)) {
            objLIZJ = null;
        }
        InterfaceC20993016yj interfaceC20993016yj = (InterfaceC20993016yj) objLIZJ;
        if (interfaceC20993016yj == null) {
            return null;
        }
        C0PPF c0ppfLIZ = c0ppe.LIZ();
        float fLIZLLL3 = 0.0f;
        if (c0ppfLIZ != null) {
            fLIZIZ = c0ppfLIZ.LIZIZ();
        } else {
            fLIZIZ = 0.0f;
        }
        C0PPF c0ppfLIZ2 = c0ppe.LIZ();
        if (c0ppfLIZ2 != null) {
            fLIZJ = c0ppfLIZ2.LIZJ();
        } else {
            fLIZJ = 0.0f;
        }
        C0PPF c0ppfLIZ3 = c0ppe.LIZ();
        if (c0ppfLIZ3 != null) {
            fLIZLLL = c0ppfLIZ3.LIZLLL();
        } else {
            fLIZLLL = -1.0f;
        }
        Object objLIZJ2 = ((InterfaceC20871816fB) C658270Pl8.LIZ(InterfaceC20871816fB.class)).getFactory().LIZJ(Reflection.getOrCreateKotlinClass(C0P7I.class), new C0P6R(fLIZIZ, fLIZJ, fLIZLLL));
        if (!(objLIZJ2 instanceof C0P7I)) {
            objLIZJ2 = null;
        }
        interfaceC20993016yj.LLLFFI((C0P7I) objLIZJ2);
        C0PPF c0ppfLIZIZ = c0ppe.LIZIZ();
        if (c0ppfLIZIZ != null) {
            fLIZIZ2 = c0ppfLIZIZ.LIZIZ();
        } else {
            fLIZIZ2 = 0.0f;
        }
        C0PPF c0ppfLIZIZ2 = c0ppe.LIZIZ();
        float fLIZIZ3 = 1.0f;
        if (c0ppfLIZIZ2 != null) {
            fLIZJ2 = c0ppfLIZIZ2.LIZJ();
        } else {
            fLIZJ2 = 1.0f;
        }
        C0PPF c0ppfLIZIZ3 = c0ppe.LIZIZ();
        if (c0ppfLIZIZ3 != null) {
            fLIZLLL2 = c0ppfLIZIZ3.LIZLLL();
        } else {
            fLIZLLL2 = 0.0f;
        }
        Object objLIZJ3 = ((InterfaceC20871816fB) C658270Pl8.LIZ(InterfaceC20871816fB.class)).getFactory().LIZJ(Reflection.getOrCreateKotlinClass(C0P7I.class), new C0P6R(fLIZIZ2, fLIZJ2, fLIZLLL2));
        if (!(objLIZJ3 instanceof C0P7I)) {
            objLIZJ3 = null;
        }
        interfaceC20993016yj.LJJIJIIJI((C0P7I) objLIZJ3);
        C0PPF c0ppfLIZJ = c0ppe.LIZJ();
        if (c0ppfLIZJ != null) {
            fLIZIZ3 = c0ppfLIZJ.LIZIZ();
        }
        C0PPF c0ppfLIZJ2 = c0ppe.LIZJ();
        if (c0ppfLIZJ2 != null) {
            fLIZJ3 = c0ppfLIZJ2.LIZJ();
        } else {
            fLIZJ3 = 0.0f;
        }
        C0PPF c0ppfLIZJ3 = c0ppe.LIZJ();
        if (c0ppfLIZJ3 != null) {
            fLIZLLL3 = c0ppfLIZJ3.LIZLLL();
        }
        Object objLIZJ4 = ((InterfaceC20871816fB) C658270Pl8.LIZ(InterfaceC20871816fB.class)).getFactory().LIZJ(Reflection.getOrCreateKotlinClass(C0P7I.class), new C0P6R(fLIZIZ3, fLIZJ3, fLIZLLL3));
        if (objLIZJ4 instanceof C0P7I) {
            obj = objLIZJ4;
        }
        interfaceC20993016yj.LLLF((C0P7I) obj);
        return interfaceC20993016yj;
    }

    public C20992216yb(C20900616jp c20900616jp, InterfaceC1487320ohL interfaceC1487320ohL) {
        this.LIZ = interfaceC1487320ohL;
        this.LIZIZ = c20900616jp;
    }

    public final void LJFF(String interactId, String tag) {
        C20991216yR c20991216yRLJLJLJ;
        InterfaceC643860P7d interfaceC643860P7dLIZIZ;
        InterfaceC20993016yj interfaceC20993016yjLIZ;
        InterfaceC643860P7d interfaceC643860P7dLIZIZ2;
        InterfaceC20993016yj interfaceC20993016yjLIZ2;
        C0P9U c0p9uLIZJ;
        C20993716yq c20993716yq;
        C0P9U c0p9uLIZIZ;
        InterfaceC20862716di interfaceC20862716diLJJZZIII;
        Intrinsics.checkNotNullParameter(interactId, "interactId");
        Intrinsics.checkNotNullParameter(tag, "tag");
        if (!LJ()) {
            return;
        }
        InterfaceC20901816k1 interfaceC20901816k1 = this.LIZIZ;
        C20993716yq c20993716yq2 = null;
        if (interfaceC20901816k1 != null && (interfaceC20862716diLJJZZIII = interfaceC20901816k1.LJJZZIII()) != null) {
            c20991216yRLJLJLJ = interfaceC20862716diLJJZZIII.LJLJLJ();
        } else {
            c20991216yRLJLJLJ = null;
        }
        C20992516ye c20992516yeLIZ = LIZ();
        if (c20992516yeLIZ != null && (c0p9uLIZIZ = c20992516yeLIZ.LIZIZ(1)) != null) {
            interfaceC643860P7dLIZIZ = C0P9T.LIZIZ(c0p9uLIZIZ);
        } else {
            interfaceC643860P7dLIZIZ = null;
        }
        C20992516ye c20992516yeLIZ2 = LIZ();
        if (c20992516yeLIZ2 != null) {
            interfaceC20993016yjLIZ = c20992516yeLIZ2.LIZ(1);
        } else {
            interfaceC20993016yjLIZ = null;
        }
        Object objLIZJ = ((InterfaceC20871816fB) C658270Pl8.LIZ(InterfaceC20871816fB.class)).getFactory().LIZJ(Reflection.getOrCreateKotlinClass(C0P7N.class), new C0P6O(interfaceC643860P7dLIZIZ, interfaceC20993016yjLIZ));
        if (!(objLIZJ instanceof C0P7N)) {
            objLIZJ = null;
        }
        if (c20991216yRLJLJLJ != null) {
            if (objLIZJ != null) {
                c20993716yq = new C20993716yq(objLIZJ);
            } else {
                c20993716yq = null;
            }
            c20991216yRLJLJLJ.LLIIII(c20993716yq);
        }
        C20992516ye c20992516yeLIZ3 = LIZ();
        if (c20992516yeLIZ3 != null && (c0p9uLIZJ = c20992516yeLIZ3.LIZJ(1, 1, 2)) != null) {
            interfaceC643860P7dLIZIZ2 = C0P9T.LIZIZ(c0p9uLIZJ);
        } else {
            interfaceC643860P7dLIZIZ2 = null;
        }
        C20992516ye c20992516yeLIZ4 = LIZ();
        if (c20992516yeLIZ4 != null) {
            interfaceC20993016yjLIZ2 = c20992516yeLIZ4.LIZ(1);
        } else {
            interfaceC20993016yjLIZ2 = null;
        }
        Object objLIZJ2 = ((InterfaceC20871816fB) C658270Pl8.LIZ(InterfaceC20871816fB.class)).getFactory().LIZJ(Reflection.getOrCreateKotlinClass(C0P7N.class), new C0P6O(interfaceC643860P7dLIZIZ2, interfaceC20993016yjLIZ2));
        if (!(objLIZJ2 instanceof C0P7N)) {
            objLIZJ2 = null;
        }
        if (c20991216yRLJLJLJ != null) {
            if (objLIZJ2 != null) {
                c20993716yq2 = new C20993716yq(objLIZJ2);
            }
            c20991216yRLJLJLJ.LLJJL(interactId, c20993716yq2);
            c20991216yRLJLJLJ.LIZLLL();
        }
        C0P9T.LIZ(tag, "updateSpatialAudioPosition4NormalPk selfPosition = " + objLIZJ + ", updateRemotePosition interactId " + interactId + ", guestPosition : " + objLIZJ2);
    }
}
