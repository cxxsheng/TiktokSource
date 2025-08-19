package X;

import com.bytedance.android.live.base.model.user.IBaseUser;

/* renamed from: X.0oeX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1485580oeX {
    public final IBaseUser.Status LIZ;
    public final IBaseUser LIZIZ;

    public final boolean LIZ() {
        if (this.LIZ == IBaseUser.Status.Login) {
            return true;
        }
        return false;
    }

    public C1485580oeX(IBaseUser.Status status, IBaseUser iBaseUser) {
        this.LIZ = status;
        this.LIZIZ = iBaseUser;
    }
}
