package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0LRn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C547240LRn implements C0LRA {
    public final boolean LIZ;

    public final Object[] LIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C547240LRn) {
            return CheckNpe.checkEqual(((C547240LRn) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("NoticePageTagFilterState:%s", LIZ());
    }

    public C547240LRn() {
        this(false);
    }

    public C547240LRn(boolean z) {
        this.LIZ = z;
    }
}
