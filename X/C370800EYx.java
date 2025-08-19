package X;

import com.ss.android.ugc.aweme.profile.model.User;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0EYx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C370800EYx implements InterfaceC375120EgV {
    public final int LIZ;

    @Override // X.InterfaceC375120EgV
    public final User user() {
        return null;
    }

    public C370800EYx(int i) {
        this.LIZ = i;
    }

    @Override // X.InterfaceC375120EgV
    public final boolean LIZIZ(InterfaceC375120EgV other) {
        Intrinsics.checkNotNullParameter(other, "other");
        return LIZ(other);
    }

    @Override // X.InterfaceC375120EgV
    public final boolean LIZ(InterfaceC375120EgV other) {
        Intrinsics.checkNotNullParameter(other, "other");
        if ((other instanceof C370800EYx) && this.LIZ == ((C370800EYx) other).LIZ) {
            return true;
        }
        return false;
    }
}
