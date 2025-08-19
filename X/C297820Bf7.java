package X;

import com.bytedance.android.livesdk.chatroom.interact.model.LinkMicPlayMode;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import java.util.List;
import java.util.Map;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Bf7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C297820Bf7 {
    public static final boolean LIZ = ((Boolean) C0Q6W.LLJZIJLIL.getValue(null, C0Q6W.LIZ[156])).booleanValue();

    @JvmStatic
    public static final boolean LIZJ() {
        IRoom value;
        Map<String, String> anchorABMap;
        InterfaceC1162204Zt<IRoom> room = C309360Bxj.LJIIJ().getRoom();
        if (room != null && (value = room.getValue()) != null && (anchorABMap = value.getAnchorABMap()) != null) {
            anchorABMap.get("live_anchor_enable_custom_position");
        }
        int iLJ = C309430Bxq.LJ();
        if (iLJ != 8 && iLJ != 12 && iLJ != 5 && iLJ != 16) {
            return false;
        }
        return true;
    }

    @JvmStatic
    public static final boolean LIZ() {
        boolean z;
        int iIntValue;
        boolean z2;
        IRoom value;
        Map<String, String> anchorABMap;
        C0CCE value2;
        C0C5M c0c5mLJJIII;
        List<Integer> list;
        InterfaceC1702406ep<C0CCE> interfaceC1702406epLLIIZ = C309360Bxj.LJFF().LLIIZ();
        if (interfaceC1702406epLLIIZ != null && (value2 = interfaceC1702406epLLIIZ.getValue()) != null && (c0c5mLJJIII = value2.LJJIII()) != null && (list = c0c5mLJJIII.LIZIZ) != null && list.contains(4)) {
            z = true;
        } else {
            z = false;
        }
        InterfaceC1162204Zt<IRoom> room = C309360Bxj.LJIIJ().getRoom();
        if (room != null && (value = room.getValue()) != null && (anchorABMap = value.getAnchorABMap()) != null) {
            anchorABMap.get("live_anchor_enable_custom_position");
        }
        int iLJ = C309430Bxq.LJ();
        Integer numLJI = C309430Bxq.LJI();
        C315230CHe c315230CHe = C0C3A.LIZ;
        Integer numValueOf = Integer.valueOf(iLJ);
        if (numLJI != null) {
            iIntValue = numLJI.intValue();
        } else {
            iIntValue = 0;
        }
        if (C0C3A.LJIIIIZZ(numValueOf, 0, Integer.valueOf(iIntValue))) {
            z = false;
        }
        if (iLJ != 8 && iLJ != 12 && iLJ != 5 && iLJ != 16) {
            z2 = false;
        } else {
            z2 = true;
        }
        if (!z && z2) {
            return true;
        }
        return false;
    }

    @JvmStatic
    public static final boolean LIZIZ(int i, List<Integer> playModes, boolean z, boolean z2) {
        boolean z3;
        Intrinsics.checkNotNullParameter(playModes, "playModes");
        if (!LinkMicPlayMode.haveDynamicLayoutPlayMode(playModes) && i != 2 && i != 7 && i != 11 && i != 12) {
            z3 = false;
        } else {
            z3 = true;
        }
        if (z2) {
            return true;
        }
        if ((!LIZ && z) || z3 || !z) {
            return false;
        }
        return true;
    }
}
