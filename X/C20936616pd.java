package X;

import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.16pd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C20936616pd {
    public static final InterfaceC20920216mz LIZ() {
        InterfaceC20900816jr interfaceC20900816jrLJ = LJ();
        if (interfaceC20900816jrLJ != null) {
            return interfaceC20900816jrLJ.LJZ();
        }
        return null;
    }

    public static final InterfaceC20938316pu LIZIZ() {
        InterfaceC20900816jr interfaceC20900816jrLJ = LJ();
        if (interfaceC20900816jrLJ != null) {
            return interfaceC20900816jrLJ.LLILIL();
        }
        return null;
    }

    public static final InterfaceC20862716di LIZJ() {
        InterfaceC20900816jr interfaceC20900816jrLJ = LJ();
        if (interfaceC20900816jrLJ != null) {
            return interfaceC20900816jrLJ.LJJZZIII();
        }
        return null;
    }

    public static final InterfaceC20952416sB LIZLLL() {
        InterfaceC20900816jr interfaceC20900816jrLJ = LJ();
        if (interfaceC20900816jrLJ != null) {
            return interfaceC20900816jrLJ.LJLILLLLZI();
        }
        return null;
    }

    public static final InterfaceC20945216r1 LJFF() {
        InterfaceC20945216r1 interfaceC20945216r1LLFII;
        InterfaceC20900816jr interfaceC20900816jrLJ = LJ();
        if (interfaceC20900816jrLJ == null || (interfaceC20945216r1LLFII = interfaceC20900816jrLJ.LLFII()) == null) {
            return new C20990016yF() { // from class: X.16sH
            };
        }
        return interfaceC20945216r1LLFII;
    }

    public static final InterfaceC20900816jr LJ() {
        C17G4 roomContext;
        InterfaceC1162204Zt<IRoom> room;
        IRoom value;
        InterfaceC15980067j.LJJLIL.getClass();
        InterfaceC1487320ohL interfaceC1487320ohL = (InterfaceC1487320ohL) C1486680ogJ.LIZJ(C15979067i.LIZ(), InterfaceC1487320ohL.class);
        if (interfaceC1487320ohL != null && (roomContext = interfaceC1487320ohL.getRoomContext()) != null && (room = roomContext.getRoom()) != null && (value = room.getValue()) != null) {
            value.getRoomId();
            InterfaceC1936107bQ interfaceC1936107bQLIZ = C15979067i.LIZ();
            Intrinsics.checkNotNull(interfaceC1936107bQLIZ);
            return (InterfaceC20900816jr) C1486800ogV.LIZJ(interfaceC1936107bQLIZ, InterfaceC20900816jr.class);
        }
        return null;
    }
}
