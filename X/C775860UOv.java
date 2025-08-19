package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0UOv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C775860UOv {
    public final boolean LIZ;
    public final int LIZIZ;

    public C775860UOv() {
        this(0);
    }

    public final Object[] LIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C775860UOv) {
            return CheckNpe.checkEqual(((C775860UOv) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("InsertFindMoreConfig:%s,%s", LIZ());
    }

    public C775860UOv(int i) {
        this.LIZ = false;
        this.LIZIZ = 0;
    }
}
