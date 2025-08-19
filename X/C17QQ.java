package X;

import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.17QQ, reason: invalid class name */
/* loaded from: classes39.dex */
public final class C17QQ implements InterfaceC1931707ai, C07VH {
    public final C17O1 a;

    @Override // X.C07VH
    public final void onStart() {
    }

    @Override // X.C07VH
    public final void onStop() {
    }

    @Override // X.InterfaceC1931707ai
    public final boolean enableEcomFansClubReverse() {
        IBaseUser owner;
        IRoom room = this.a.getRoom();
        if (room != null && (owner = room.getOwner()) != null && owner.isEnableShowFansClubReverse() && ((Boolean) C17SV.LJIIIIZZ.getValue(null, C17SV.LIZ[7])).booleanValue()) {
            return true;
        }
        return false;
    }

    public C17QQ(C17O1 roomService) {
        Intrinsics.checkNotNullParameter(roomService, "roomService");
        this.a = roomService;
    }
}
