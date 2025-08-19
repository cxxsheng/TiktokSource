package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.05Yx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes23.dex */
public final class C1414805Yx {
    public final int LIZ;
    public final boolean LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), Boolean.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1414805Yx) {
            return CheckNpe.checkEqual(((C1414805Yx) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("RecommendSwipeEvent:%s,%s", LIZ());
    }

    public C1414805Yx() {
        this(0, false);
    }

    public C1414805Yx(int i, boolean z) {
        this.LIZ = i;
        this.LIZIZ = z;
    }
}
