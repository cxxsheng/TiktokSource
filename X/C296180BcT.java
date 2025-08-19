package X;

import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.liveinteract.linkpanel.util.LinkPanelUtilKt;
import com.bytedance.android.livesdk.ktvimpl.base.KtvContext;
import com.bytedance.android.livesdk.ktvimpl.ktvroom.seat.AvatarType;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0BcT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C296180BcT implements InterfaceC650010PUu {
    public final InterfaceC1591810rPs LIZ;
    public final InterfaceC639450Ovs LIZIZ;
    public final IRoom LIZJ;
    public final long LIZLLL;

    @Override // X.InterfaceC650010PUu
    public final boolean LIZJ() {
        return false;
    }

    @Override // X.InterfaceC650010PUu
    public final InterfaceC639450Ovs getLiveStream() {
        return this.LIZIZ;
    }

    @Override // X.InterfaceC650010PUu
    public final long getRoomId() {
        return this.LIZLLL;
    }

    @Override // X.InterfaceC650010PUu
    public final String LIZ() {
        String ownerUserIdString;
        IRoom iRoom = this.LIZJ;
        if (iRoom == null || (ownerUserIdString = iRoom.getOwnerUserIdString()) == null) {
            return "";
        }
        return ownerUserIdString;
    }

    @Override // X.InterfaceC650010PUu
    public final Map<String, String> getAnchorAbMap() {
        IRoom iRoom = this.LIZJ;
        if (iRoom != null) {
            return iRoom.getAnchorABMap();
        }
        return null;
    }

    @Override // X.InterfaceC650010PUu
    public final IBaseUser getOwner() {
        IBaseUser owner;
        IRoom iRoom = this.LIZJ;
        if (iRoom != null) {
            owner = iRoom.getOwner();
        } else {
            owner = null;
        }
        if (!(owner instanceof IBaseUser)) {
            return null;
        }
        return owner;
    }

    @Override // X.InterfaceC650010PUu
    public final boolean isAnchor() {
        Boolean boolIsAnchor;
        InterfaceC1591810rPs interfaceC1591810rPs = this.LIZ;
        if (interfaceC1591810rPs != null && (boolIsAnchor = interfaceC1591810rPs.isAnchor()) != null) {
            return boolIsAnchor.booleanValue();
        }
        return false;
    }

    @Override // X.InterfaceC650010PUu
    public final IImageModel LIZIZ(Integer num) {
        IBaseUser owner;
        int value;
        IRoom iRoom = this.LIZJ;
        if (iRoom != null && (owner = iRoom.getOwner()) != null) {
            if (num != null) {
                value = num.intValue();
            } else {
                value = AvatarType.AVATAR_THUMB.getValue();
            }
            return LinkPanelUtilKt.LJI(value, owner);
        }
        return null;
    }

    public C296180BcT(KtvContext ktvContext, InterfaceC1591810rPs roomContext, InterfaceC639450Ovs interfaceC639450Ovs) {
        IRoom value;
        long roomId;
        Intrinsics.checkNotNullParameter(ktvContext, "ktvContext");
        Intrinsics.checkNotNullParameter(roomContext, "roomContext");
        this.LIZ = roomContext;
        this.LIZIZ = interfaceC639450Ovs;
        InterfaceC1162204Zt<IRoom> room = roomContext.getRoom();
        if (room != null) {
            value = room.getValue();
        } else {
            value = null;
        }
        this.LIZJ = value;
        if (value != null) {
            roomId = value.getRoomId();
        } else {
            roomId = 0;
        }
        this.LIZLLL = roomId;
    }
}
