package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.07vG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2059107vG {
    public final int LIZ;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C2059107vG) {
            return CheckNpe.checkEqual(((C2059107vG) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("AnimationViewExtraInfo:%s", LIZ());
    }

    public C2059107vG(int i) {
        this.LIZ = i;
    }
}
