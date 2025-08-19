package com.bytedance.android.live.profile.model;

import X.C0BZY;
import X.InterfaceC955840as7;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.IRoomOthersData;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS853S0100000_22;

/* loaded from: classes16.dex */
public final class ProfileRoomProxy implements InterfaceC955840as7 {
    public final IRoom LIZ;
    public final Lazy LIZIZ;

    @Override // X.InterfaceC955840as7
    public final IRoom LIZIZ() {
        return this.LIZ;
    }

    @Override // X.InterfaceC955840as7
    public final boolean LIZ() {
        return C0BZY.LIZJ().getIMicRoomService().isMicRoom(this.LIZ);
    }

    public final int LIZJ() {
        IRoom iRoom = this.LIZ;
        if (iRoom != null) {
            return iRoom.getRoomLayout();
        }
        return 0;
    }

    @Override // X.InterfaceC955840as7
    public final boolean LLFZ() {
        IRoom iRoom = this.LIZ;
        if (iRoom == null || !iRoom.isMergeVSRoom()) {
            return false;
        }
        return true;
    }

    @Override // X.InterfaceC955840as7
    public final Long getAutoCover() {
        IRoom iRoom = this.LIZ;
        if (iRoom != null) {
            return Long.valueOf(iRoom.getAutoCover());
        }
        return null;
    }

    @Override // X.InterfaceC955840as7
    public final long getId() {
        return ((Number) this.LIZIZ.getValue()).longValue();
    }

    @Override // X.InterfaceC955840as7
    public final String getLabels() {
        String labels;
        IRoom iRoom = this.LIZ;
        if (iRoom == null || (labels = iRoom.getLabels()) == null) {
            return "";
        }
        return labels;
    }

    @Override // X.InterfaceC955840as7
    public final IBaseUser getOwner() {
        IRoom iRoom = this.LIZ;
        if (iRoom != null) {
            return iRoom.getOwner();
        }
        return null;
    }

    @Override // X.InterfaceC955840as7
    public final String getOwnerUserIdStr() {
        String ownerUserIdString;
        IRoom iRoom = this.LIZ;
        if (iRoom == null || (ownerUserIdString = iRoom.getOwnerUserIdString()) == null) {
            return "0";
        }
        return ownerUserIdString;
    }

    @Override // X.InterfaceC955840as7
    public final String getRequestId() {
        String requestId;
        IRoom iRoom = this.LIZ;
        if (iRoom == null || (requestId = iRoom.getRequestId()) == null) {
            return "";
        }
        return requestId;
    }

    @Override // X.InterfaceC955840as7
    public final IRoomOthersData getRoomExtra() {
        IRoom iRoom = this.LIZ;
        if (iRoom != null) {
            return iRoom.getRoomOthers();
        }
        return null;
    }

    @Override // X.InterfaceC955840as7
    public final LiveMode getStreamType() {
        IRoom iRoom = this.LIZ;
        if (iRoom != null) {
            return iRoom.getStreamType();
        }
        return null;
    }

    @Override // X.InterfaceC955840as7
    public final boolean isMediaRoom() {
        IRoom iRoom = this.LIZ;
        if (iRoom != null) {
            return iRoom.isMediaRoom();
        }
        return false;
    }

    public ProfileRoomProxy() {
        this.LIZIZ = LazyKt__LazyJVMKt.lazy(new ALambdaS853S0100000_22(this, 297));
    }

    public ProfileRoomProxy(IRoom iRoom) {
        this();
        this.LIZ = iRoom;
    }
}
