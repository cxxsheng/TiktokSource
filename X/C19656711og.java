package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.11og, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19656711og {
    public final boolean LIZ;

    public final Object[] LIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C19656711og) {
            return CheckNpe.checkEqual(((C19656711og) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("GameDetailInfoTabUIStyle:%s", LIZ());
    }

    public C19656711og() {
        this(false);
    }

    public C19656711og(boolean z) {
        this.LIZ = z;
    }
}
