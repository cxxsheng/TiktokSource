package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0vk6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1758110vk6 {
    public final int LIZ;
    public final int LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1758110vk6) {
            return CheckNpe.checkEqual(((C1758110vk6) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("StatusInfo:%s,%s", LIZ());
    }

    public C1758110vk6(int i, int i2) {
        this.LIZ = i;
        this.LIZIZ = i2;
    }
}
