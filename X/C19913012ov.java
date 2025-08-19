package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.12ov, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C19913012ov {
    public final boolean LIZ;

    public final Object[] LIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C19913012ov) {
            return CheckNpe.checkEqual(((C19913012ov) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("NetShowInfo:%s", LIZ());
    }

    public C19913012ov() {
        this(false);
    }

    public C19913012ov(boolean z) {
        this.LIZ = z;
    }
}
