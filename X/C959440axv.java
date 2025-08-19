package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0axv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C959440axv {
    public final int LIZ;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C959440axv) {
            return CheckNpe.checkEqual(((C959440axv) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("CommonCardCycleDisplayEvent:%s", LIZ());
    }

    public C959440axv(int i) {
        this.LIZ = i;
    }
}
