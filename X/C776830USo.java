package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0USo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C776830USo {
    public final int LIZ;
    public final int LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C776830USo) {
            return CheckNpe.checkEqual(((C776830USo) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("DropFrameConfig:%s,%s", LIZ());
    }

    public C776830USo(int i, int i2) {
        this.LIZ = i;
        this.LIZIZ = i2;
    }
}
