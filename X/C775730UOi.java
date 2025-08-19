package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0UOi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C775730UOi {
    public final boolean LIZ;

    public final Object[] LIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C775730UOi) {
            return CheckNpe.checkEqual(((C775730UOi) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("FansNoticeUIConfig:%s", LIZ());
    }

    public C775730UOi() {
        this(true);
    }

    public C775730UOi(boolean z) {
        this.LIZ = z;
    }
}
