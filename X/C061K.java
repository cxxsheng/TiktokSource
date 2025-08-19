package X;

import com.bytedance.android.livesdk.chatroom.clearscreen.ClearScreenConst$AnimType;
import com.bytedance.android.livesdk.chatroom.clearscreen.ClearScreenConst$InteractType;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.061K, reason: invalid class name */
/* loaded from: classes34.dex */
public final class C061K implements C06WK {
    public static final C061K LIZ = new C061K();
    public static final ClearScreenConst$InteractType LIZIZ = ClearScreenConst$InteractType.AUDIENCE_PS_CONFIG_DIALOG_SHOW;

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
        return LIZIZ;
    }
}
