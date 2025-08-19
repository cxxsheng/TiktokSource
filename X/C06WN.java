package X;

import com.bytedance.android.livesdk.chatroom.clearscreen.ClearScreenConst$AnimType;
import com.bytedance.android.livesdk.chatroom.clearscreen.ClearScreenConst$InteractType;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.06WN, reason: invalid class name */
/* loaded from: classes34.dex */
public final class C06WN implements C06WK {
    public final ClearScreenConst$InteractType LIZ = ClearScreenConst$InteractType.GAME_PANEL_CLEAR;

    @Override // X.C06WK
    public final boolean LIZ() {
        return false;
    }

    @Override // X.C06WK
    public final boolean LIZIZ(C1552205vh param) {
        Intrinsics.checkNotNullParameter(param, "param");
        return true;
    }

    @Override // X.C06WK
    public final void LIZJ() {
    }

    @Override // X.C06WK
    public final long LIZLLL() {
        return 300L;
    }

    @Override // X.C06WK
    public final void LJ() {
    }

    @Override // X.C06WK
    public final boolean isGlobal() {
        return false;
    }

    @Override // X.C06WK
    public final ClearScreenConst$AnimType LJFF() {
        return ClearScreenConst$AnimType.TRANS;
    }

    @Override // X.C06WK
    public final ClearScreenConst$InteractType getInteractType() {
        return this.LIZ;
    }
}
