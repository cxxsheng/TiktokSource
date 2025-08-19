package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0ZGt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C901160ZGt {
    public final boolean LIZ;

    public final Object[] LIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C901160ZGt) {
            return CheckNpe.checkEqual(((C901160ZGt) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("AiQueryViewModuleConfig:%s", LIZ());
    }

    public C901160ZGt() {
        this(false);
    }

    public C901160ZGt(boolean z) {
        this.LIZ = z;
    }
}
