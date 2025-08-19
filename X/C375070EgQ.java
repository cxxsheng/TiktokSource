package X;

import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.profile.model.User;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0EgQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C375070EgQ implements InterfaceC375080EgR, InterfaceC375120EgV {
    public final User LIZ;
    public IMUser LIZIZ;
    public String LIZJ;

    @Override // X.InterfaceC375080EgR
    public final User getUser() {
        return this.LIZ;
    }

    @Override // X.InterfaceC375120EgV
    public final User user() {
        return this.LIZ;
    }

    public C375070EgQ(User _user) {
        Intrinsics.checkNotNullParameter(_user, "_user");
        this.LIZ = _user;
        this.LIZJ = "";
    }

    @Override // X.InterfaceC375120EgV
    public final boolean LIZIZ(InterfaceC375120EgV other) {
        Intrinsics.checkNotNullParameter(other, "other");
        if ((other instanceof C375070EgQ) && Intrinsics.areEqual(this.LIZ, ((C375070EgQ) other).LIZ)) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC375120EgV
    public final boolean LIZ(InterfaceC375120EgV other) {
        Intrinsics.checkNotNullParameter(other, "other");
        if ((other instanceof C375070EgQ) && Intrinsics.areEqual(this.LIZ.getUid(), ((C375070EgQ) other).LIZ.getUid())) {
            return true;
        }
        return false;
    }
}
