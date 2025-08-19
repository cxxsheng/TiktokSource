package X;

import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.chatroom.clearscreen.ClearScreenConst$AnimType;
import com.bytedance.android.livesdk.chatroom.clearscreen.ClearScreenConst$InteractType;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.067u, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C15991067u implements C06WK {
    @Override // X.C06WK
    public final void LIZJ() {
    }

    @Override // X.C06WK
    public final long LIZLLL() {
        return 200L;
    }

    @Override // X.C06WK
    public final boolean isGlobal() {
        return false;
    }

    @Override // X.C06WK
    public final ClearScreenConst$AnimType LJFF() {
        return ClearScreenConst$AnimType.ALPHA;
    }

    @Override // X.C06WK
    public final ClearScreenConst$InteractType getInteractType() {
        return ClearScreenConst$InteractType.PINCH_CLEAR;
    }

    @Override // X.C06WK
    public final void LJ() {
        C06WE.LIZ.LIZ(ClearScreenConst$InteractType.PINCH_CLEAR);
    }

    @Override // X.C06WK
    public final boolean LIZ() {
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtRm1;
        RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, null, 0L, 3);
        if (roomContextLIZLLL != null && (interfaceC1162204ZtRm1 = roomContextLIZLLL.rm1()) != null && interfaceC1162204ZtRm1.getValue().booleanValue()) {
            return true;
        }
        return false;
    }

    @Override // X.C06WK
    public final boolean LIZIZ(C1552205vh param) {
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtRm1;
        Intrinsics.checkNotNullParameter(param, "param");
        RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, null, 0L, 3);
        if (roomContextLIZLLL != null && (interfaceC1162204ZtRm1 = roomContextLIZLLL.rm1()) != null && interfaceC1162204ZtRm1.getValue().booleanValue()) {
            return true;
        }
        return false;
    }
}
