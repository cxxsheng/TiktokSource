package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0vlL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1758880vlL {
    public final int LIZ;
    public final boolean LIZIZ;

    /* JADX WARN: Multi-variable type inference failed */
    public C1758880vlL() {
        this(0, 0 == true ? 1 : 0, 3);
    }

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), Boolean.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1758880vlL) {
            return CheckNpe.checkEqual(((C1758880vlL) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("HintExt:%s,%s", LIZ());
    }

    public C1758880vlL(int i, boolean z) {
        this.LIZ = i;
        this.LIZIZ = z;
    }

    public /* synthetic */ C1758880vlL(int i, boolean z, int i2) {
        this((i2 & 1) != 0 ? -1 : i, (i2 & 2) != 0 ? true : z);
    }
}
