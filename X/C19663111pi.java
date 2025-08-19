package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.11pi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19663111pi implements InterfaceC673990QPa {
    public final boolean LIZ;
    public final int LIZIZ;

    public final Object[] LIZJ() {
        return new Object[]{Boolean.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C19663111pi) {
            return CheckNpe.checkEqual(((C19663111pi) obj).LIZJ(), LIZJ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZJ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("LoadingProps:%s,%s", LIZJ());
    }

    public C19663111pi(boolean z, int i) {
        this.LIZ = z;
        this.LIZIZ = i;
    }
}
