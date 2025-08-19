package X;

import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;

/* renamed from: X.0BaR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C294920BaR {
    @JvmStatic
    public static C294930BaS LIZIZ() {
        C294930BaS c294930BaSL4;
        InterfaceC294690Ba4 interfaceC294690Ba4PaidLinkMicService = ((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).paidLinkMicService();
        if (interfaceC294690Ba4PaidLinkMicService == null || (c294930BaSL4 = interfaceC294690Ba4PaidLinkMicService.L4()) == null) {
            return new C294930BaS(0);
        }
        return c294930BaSL4;
    }

    @JvmStatic
    public static int LIZJ() {
        if (C0BSG.LIZ()) {
            return (int) LIZIZ().LIZJ;
        }
        if (LJ()) {
            Integer numLIZ = C0C07.LJJIJIIJI.LIZ();
            Intrinsics.checkNotNull(numLIZ);
            return numLIZ.intValue();
        }
        Integer numLIZ2 = C0C07.LLIIIL.LIZ();
        Intrinsics.checkNotNull(numLIZ2);
        return numLIZ2.intValue();
    }

    @JvmStatic
    public static int LIZLLL() {
        if (C0BSG.LIZ()) {
            return (int) LIZIZ().LIZIZ;
        }
        if (LJ()) {
            Integer numLIZ = C0C07.LJJIJ.LIZ();
            Intrinsics.checkNotNull(numLIZ);
            return numLIZ.intValue();
        }
        Integer numLIZ2 = C0C07.LJLILLLLZI.LIZ();
        Intrinsics.checkNotNull(numLIZ2);
        return numLIZ2.intValue();
    }

    public static boolean LJ() {
        IRoom value;
        Map<String, String> anchorABMap;
        String str;
        Integer intOrNull;
        InterfaceC1162204Zt<IRoom> room = C309360Bxj.LJIIJ().getRoom();
        if ((room != null && (value = room.getValue()) != null && (anchorABMap = value.getAnchorABMap()) != null && (str = anchorABMap.get("opt_paid_link_feature_switch")) != null && (intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull(str)) != null && intOrNull.intValue() == 1) || C0BSG.LIZ()) {
            return true;
        }
        return false;
    }

    @JvmStatic
    public static int LJFF() {
        if (C0BSG.LIZ()) {
            return (int) LIZIZ().LIZJ;
        }
        if (LJ()) {
            Integer numLIZ = C0C07.LJJIFFI.LIZ();
            Intrinsics.checkNotNull(numLIZ);
            return numLIZ.intValue();
        }
        Integer numLIZ2 = C0C07.LJJIIJ.LIZ();
        Intrinsics.checkNotNull(numLIZ2);
        return numLIZ2.intValue();
    }

    @JvmStatic
    public static int LJI() {
        if (C0BSG.LIZ()) {
            return (int) LIZIZ().LIZIZ;
        }
        if (LJ()) {
            Integer numLIZ = C0C07.LJJI.LIZ();
            Intrinsics.checkNotNull(numLIZ);
            return numLIZ.intValue();
        }
        Integer numLIZ2 = C0C07.LJJII.LIZ();
        Intrinsics.checkNotNull(numLIZ2);
        return numLIZ2.intValue();
    }

    @JvmStatic
    public static boolean LJIIIIZZ() {
        if (!C0BSG.LIZ()) {
            if (LJ()) {
                Boolean boolLIZ = C0C07.LJJIIZI.LIZ();
                Intrinsics.checkNotNull(boolLIZ);
                if (!boolLIZ.booleanValue()) {
                    return false;
                }
            } else {
                Integer numLIZ = C0C07.LJJII.LIZ();
                if (numLIZ == null || numLIZ.intValue() != -1) {
                    return true;
                }
                return false;
            }
        }
        return true;
    }

    @JvmStatic
    public static boolean LJIIIZ() {
        if (C0BSG.LIZ()) {
            InterfaceC294690Ba4 interfaceC294690Ba4PaidLinkMicService = ((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).paidLinkMicService();
            if (interfaceC294690Ba4PaidLinkMicService != null && interfaceC294690Ba4PaidLinkMicService.Cf()) {
                return true;
            }
            return false;
        }
        int iLJI = LJI();
        if (iLJI != -1 && iLJI != 0) {
            return true;
        }
        return false;
    }

    @JvmStatic
    public static C294900BaP LJIIJ() {
        if (C0BSG.LIZ()) {
            C294930BaS c294930BaSLIZIZ = LIZIZ();
            return new C294900BaP(c294930BaSLIZIZ.LIZ, true, (int) c294930BaSLIZIZ.LIZIZ, (int) c294930BaSLIZIZ.LIZJ);
        }
        return new C294900BaP(LJIIIZ(), true, LJI(), LJFF());
    }

    @JvmStatic
    public static C294900BaP LIZ() {
        boolean zContains;
        C310440BzT value;
        InterfaceC1162204Zt<Set<Integer>> interfaceC1162204ZtBl1;
        Set<Integer> value2;
        if (C0BSG.LIZ()) {
            C294930BaS c294930BaSLIZIZ = LIZIZ();
            return new C294900BaP(c294930BaSLIZIZ.LIZ, false, (int) c294930BaSLIZIZ.LIZIZ, (int) c294930BaSLIZIZ.LIZJ);
        }
        Integer numLIZ = C0C07.LJJI.LIZ();
        Intrinsics.checkNotNullExpressionValue(numLIZ, "getValue(...)");
        int iIntValue = numLIZ.intValue();
        Integer numLIZ2 = C0C07.LJJIFFI.LIZ();
        Intrinsics.checkNotNullExpressionValue(numLIZ2, "getValue(...)");
        int iIntValue2 = numLIZ2.intValue();
        InterfaceC1702406ep<C310440BzT> interfaceC1702406epLJIJ = C309360Bxj.LJFF().LJIJ();
        if (interfaceC1702406epLJIJ != null && (value = interfaceC1702406epLJIJ.getValue()) != null && (interfaceC1162204ZtBl1 = value.bl1()) != null && (value2 = interfaceC1162204ZtBl1.getValue()) != null) {
            zContains = value2.contains(11);
        } else {
            zContains = false;
        }
        return new C294900BaP(zContains, false, iIntValue, iIntValue2);
    }

    @JvmStatic
    public static C294900BaP LJII() {
        int iLIZLLL;
        boolean z;
        boolean z2;
        InterfaceC294690Ba4 interfaceC294690Ba4PaidLinkMicService;
        boolean z3;
        if (C0BSG.LIZ()) {
            C294930BaS c294930BaSLIZIZ = LIZIZ();
            int i = (int) c294930BaSLIZIZ.LIZIZ;
            int i2 = (int) c294930BaSLIZIZ.LIZJ;
            boolean z4 = c294930BaSLIZIZ.LIZ;
            Integer numLIZ = C0C07.LJIJJLI.LIZ();
            if (numLIZ != null && numLIZ.intValue() == 2) {
                z3 = false;
            } else {
                z3 = true;
            }
            String strLIZ = C0C07.LJIL.LIZ();
            Intrinsics.checkNotNullExpressionValue(strLIZ, "getValue(...)");
            String strLIZ2 = C0C07.LJJ.LIZ();
            Intrinsics.checkNotNullExpressionValue(strLIZ2, "getValue(...)");
            return new C294900BaP(strLIZ, z4, strLIZ2, false, z3, i, i2);
        }
        int iLIZLLL2 = LIZLLL();
        int iLIZJ = LIZJ();
        if (!C0BSG.LIZ() ? !((iLIZLLL = LIZLLL()) == -1 || iLIZLLL == 0) : !((interfaceC294690Ba4PaidLinkMicService = ((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).paidLinkMicService()) == null || !interfaceC294690Ba4PaidLinkMicService.Cf())) {
            z = true;
        } else {
            z = false;
        }
        Integer numLIZ2 = C0C07.LJIJJLI.LIZ();
        if (numLIZ2 != null && numLIZ2.intValue() == 2) {
            z2 = false;
        } else {
            z2 = true;
        }
        String strLIZ3 = C0C07.LJIL.LIZ();
        Intrinsics.checkNotNullExpressionValue(strLIZ3, "getValue(...)");
        String strLIZ4 = C0C07.LJJ.LIZ();
        Intrinsics.checkNotNullExpressionValue(strLIZ4, "getValue(...)");
        return new C294900BaP(strLIZ3, z, strLIZ4, false, z2, iLIZLLL2, iLIZJ);
    }
}
