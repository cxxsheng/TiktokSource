package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0RKx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C698400RKx {
    public int LIZ;
    public int LIZIZ;

    public C698400RKx() {
        this(0);
    }

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C698400RKx) {
            return CheckNpe.checkEqual(((C698400RKx) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ItemBeautyIntensity:%s,%s", LIZ());
    }

    public C698400RKx(int i) {
        this.LIZ = 0;
        this.LIZIZ = 0;
    }
}
