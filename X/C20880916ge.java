package X;

import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.IRoomBase;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.16ge, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C20880916ge {
    public final InterfaceC1487320ohL LIZ;
    public final C17PT LIZIZ;
    public final C17G4 LIZJ;

    public final IRoom LIZ() {
        IRoomBase iRoomBaseSF0;
        C17G4 c17g4 = this.LIZJ;
        if (c17g4 != null) {
            iRoomBaseSF0 = c17g4.sF0();
        } else {
            iRoomBaseSF0 = null;
        }
        return (IRoom) iRoomBaseSF0;
    }

    public final boolean LIZIZ() {
        String idString;
        IRoomBase iRoomBaseSF0;
        IBaseUser owner;
        String strLJ = LJ();
        C17G4 c17g4 = this.LIZJ;
        if (c17g4 != null && (iRoomBaseSF0 = c17g4.sF0()) != null && (owner = iRoomBaseSF0.getOwner()) != null) {
            idString = owner.getIdString();
        } else {
            idString = null;
        }
        return Intrinsics.areEqual(strLJ, idString);
    }

    public final String LIZJ() {
        IRoomBase iRoomBaseSF0;
        IBaseUser owner;
        C17G4 c17g4 = this.LIZJ;
        if (c17g4 != null && (iRoomBaseSF0 = c17g4.sF0()) != null && (owner = iRoomBaseSF0.getOwner()) != null) {
            return owner.getIdString();
        }
        return null;
    }

    public final long LIZLLL() {
        IRoomBase iRoomBaseSF0;
        C17G4 c17g4 = this.LIZJ;
        if (c17g4 != null && (iRoomBaseSF0 = c17g4.sF0()) != null) {
            return C20880316gY.LIZ(iRoomBaseSF0);
        }
        return 0L;
    }

    public final String LJ() {
        IBaseUser currentUser;
        C17PT c17pt = this.LIZIZ;
        if (c17pt != null && (currentUser = c17pt.getCurrentUser()) != null) {
            return currentUser.getIdString();
        }
        return null;
    }

    public C20880916ge(InterfaceC1487320ohL interfaceC1487320ohL, C17PT c17pt) {
        C17G4 roomContext;
        this.LIZ = interfaceC1487320ohL;
        this.LIZIZ = c17pt;
        if (interfaceC1487320ohL != null) {
            roomContext = interfaceC1487320ohL.getRoomContext();
        } else {
            roomContext = null;
        }
        this.LIZJ = roomContext;
    }
}
