package X;

import com.bytedance.android.livesdk.chatroom.interact.model.LinkMicPlayMode;
import java.util.List;

/* renamed from: X.060n, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C15802060n {
    public static final boolean LIZJ() {
        InterfaceC1702406ep<C0CCE> interfaceC1702406epLLIIZ;
        C0CCE value;
        C0C5M c0c5mLJJIII;
        InterfaceC1591810rPs interfaceC1591810rPsLJ = C313670CBe.LJ();
        if (interfaceC1591810rPsLJ == null || (interfaceC1702406epLLIIZ = interfaceC1591810rPsLJ.LLIIZ()) == null || (value = interfaceC1702406epLLIIZ.getValue()) == null || (c0c5mLJJIII = value.LJJIII()) == null || c0c5mLJJIII.LIZ != 12) {
            return false;
        }
        return true;
    }

    public static final boolean LIZLLL() {
        InterfaceC1702406ep<C0CCE> interfaceC1702406epLLIIZ;
        C0CCE value;
        C0C5M c0c5mLJJIII;
        InterfaceC1591810rPs interfaceC1591810rPsLJ = C313670CBe.LJ();
        if (interfaceC1591810rPsLJ == null || (interfaceC1702406epLLIIZ = interfaceC1591810rPsLJ.LLIIZ()) == null || (value = interfaceC1702406epLLIIZ.getValue()) == null || (c0c5mLJJIII = value.LJJIII()) == null || c0c5mLJJIII.LIZ != 16) {
            return false;
        }
        return true;
    }

    public static final boolean LIZ() {
        Integer numValueOf;
        C0CCE value;
        C0C5M c0c5mLJJIII;
        C0CCE value2;
        C0C5M c0c5mLJJIII2;
        InterfaceC1591810rPs interfaceC1591810rPsLJ = C313670CBe.LJ();
        List<Integer> list = null;
        if (interfaceC1591810rPsLJ != null) {
            InterfaceC1702406ep<C0CCE> interfaceC1702406epLLIIZ = interfaceC1591810rPsLJ.LLIIZ();
            if (interfaceC1702406epLLIIZ != null && (value2 = interfaceC1702406epLLIIZ.getValue()) != null && (c0c5mLJJIII2 = value2.LJJIII()) != null) {
                numValueOf = Integer.valueOf(c0c5mLJJIII2.LIZ);
            } else {
                numValueOf = null;
                if (interfaceC1591810rPsLJ != null) {
                }
                if (numValueOf == null && numValueOf.intValue() == 8 && LinkMicPlayMode.haveCPositionPlayModeVideo(list)) {
                    return true;
                }
                return false;
            }
            InterfaceC1702406ep<C0CCE> interfaceC1702406epLLIIZ2 = interfaceC1591810rPsLJ.LLIIZ();
            if (interfaceC1702406epLLIIZ2 != null && (value = interfaceC1702406epLLIIZ2.getValue()) != null && (c0c5mLJJIII = value.LJJIII()) != null) {
                list = c0c5mLJJIII.LIZIZ;
            }
            return numValueOf == null ? false : false;
        }
        return false;
    }

    public static final boolean LIZIZ() {
        Integer numValueOf;
        C0CCE value;
        C0C5M c0c5mLJJIII;
        C0CCE value2;
        C0C5M c0c5mLJJIII2;
        InterfaceC1591810rPs interfaceC1591810rPsLJ = C313670CBe.LJ();
        List<Integer> list = null;
        if (interfaceC1591810rPsLJ != null) {
            InterfaceC1702406ep<C0CCE> interfaceC1702406epLLIIZ = interfaceC1591810rPsLJ.LLIIZ();
            if (interfaceC1702406epLLIIZ != null && (value2 = interfaceC1702406epLLIIZ.getValue()) != null && (c0c5mLJJIII2 = value2.LJJIII()) != null) {
                numValueOf = Integer.valueOf(c0c5mLJJIII2.LIZ);
            } else {
                numValueOf = null;
                if (interfaceC1591810rPsLJ != null) {
                }
                if (numValueOf == null && numValueOf.intValue() == 8 && LinkMicPlayMode.haveKtvChallengePlayMode(list)) {
                    return true;
                }
                return false;
            }
            InterfaceC1702406ep<C0CCE> interfaceC1702406epLLIIZ2 = interfaceC1591810rPsLJ.LLIIZ();
            if (interfaceC1702406epLLIIZ2 != null && (value = interfaceC1702406epLLIIZ2.getValue()) != null && (c0c5mLJJIII = value.LJJIII()) != null) {
                list = c0c5mLJJIII.LIZIZ;
            }
            return numValueOf == null ? false : false;
        }
        return false;
    }
}
