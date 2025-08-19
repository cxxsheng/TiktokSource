package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.10jr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C19372010jr implements InterfaceC19346010ff {
    public final boolean LIZ;

    public C19372010jr() {
        this(0);
    }

    public final Object[] LIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C19372010jr) {
            return CheckNpe.checkEqual(((C19372010jr) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("UserRemarkEditConfig:%s", LIZ());
    }

    public C19372010jr(int i) {
        this.LIZ = false;
    }
}
