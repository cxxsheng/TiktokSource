package X;

import com.ss.android.ugc.aweme.profile.model.User;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0EYy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C370810EYy implements InterfaceC375120EgV {
    public final int LIZ;

    @Override // X.InterfaceC375120EgV
    public final User user() {
        return null;
    }

    public C370810EYy(int i) {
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
        if ((other instanceof C370810EYy) && this.LIZ == ((C370810EYy) other).LIZ) {
            return true;
        }
        return false;
    }
}
