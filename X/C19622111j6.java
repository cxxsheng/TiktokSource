package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.11j6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19622111j6 implements InterfaceC19626311jm {
    public static final /* synthetic */ int LIZIZ = 0;
    public final boolean LIZ;

    public final Object[] LIZJ() {
        return new Object[]{Boolean.valueOf(this.LIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C19622111j6) {
            return CheckNpe.checkEqual(((C19622111j6) obj).LIZJ(), LIZJ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZJ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("BetaApplySignUpState:%s", LIZJ());
    }

    public C19622111j6(boolean z) {
        this.LIZ = z;
    }
}
