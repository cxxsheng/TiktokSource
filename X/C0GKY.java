package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0GKY, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C0GKY extends C0GKX {
    public final boolean LIZ;
    public final boolean LIZIZ;

    public C0GKY() {
        this(0);
    }

    public final Object[] LIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ), Boolean.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C0GKY) {
            return CheckNpe.checkEqual(((C0GKY) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("AIGCTaskStatus$START:%s,%s", LIZ());
    }

    public /* synthetic */ C0GKY(int i) {
        this(false, true);
    }

    public C0GKY(boolean z, boolean z2) {
        this.LIZ = z;
        this.LIZIZ = z2;
    }
}
