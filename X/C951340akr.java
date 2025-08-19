package X;

import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.IRoomAuthStatus;

/* renamed from: X.0akr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C951340akr extends C951210ake {
    public final boolean LIZLLL;

    public C951340akr() {
        this(false, false, false, 7);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C951340akr(boolean z, boolean z2, boolean z3, int i) {
        String str;
        InterfaceC1162204Zt<IRoom> room;
        IRoom value;
        IRoomAuthStatus roomAuthStatus;
        z = (i & 1) != 0 ? false : z;
        z2 = (i & 2) != 0 ? false : z2;
        z3 = (i & 4) != 0 ? false : z3;
        InterfaceC1591810rPs interfaceC1591810rPsLIZ = C0BZY.LIZ();
        if (interfaceC1591810rPsLIZ != null && (room = interfaceC1591810rPsLIZ.getRoom()) != null && (value = room.getValue()) != null && (roomAuthStatus = value.getRoomAuthStatus()) != null && roomAuthStatus.isShopFansClubMode()) {
            if (z3) {
                str = "购物粉丝团&会员";
            } else {
                str = "购物粉丝团";
            }
        } else if (z3) {
            str = "粉丝团&会员";
        } else {
            str = "粉丝团";
        }
        super(1, str, z);
        this.LIZLLL = z2;
    }
}
