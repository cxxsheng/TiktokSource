package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0Txw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C768130Txw {
    public final boolean LIZ;
    public final boolean LIZIZ = true;

    public final Object[] LIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ), Boolean.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C768130Txw) {
            return CheckNpe.checkEqual(((C768130Txw) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("AIEnhanceApplyResult:%s,%s", LIZ());
    }

    public C768130Txw(boolean z) {
        this.LIZ = z;
    }
}
