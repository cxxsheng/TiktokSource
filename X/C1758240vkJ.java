package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0vkJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1758240vkJ {
    public final int LIZ;
    public final int LIZIZ;

    public C1758240vkJ() {
        this(0);
    }

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1758240vkJ) {
            return CheckNpe.checkEqual(((C1758240vkJ) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("LabelUIConfig:%s,%s", LIZ());
    }

    public C1758240vkJ(int i) {
        this.LIZ = -2;
        this.LIZIZ = -2;
    }
}
