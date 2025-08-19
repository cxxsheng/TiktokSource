package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0SSS, reason: invalid class name */
/* loaded from: classes10.dex */
public final class C0SSS {
    public final int LIZ;
    public final C0STW LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C0SSS) {
            return CheckNpe.checkEqual(((C0SSS) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("TrackParams:%s,%s", LIZ());
    }

    public C0SSS(int i, C0STW holder) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        this.LIZ = i;
        this.LIZIZ = holder;
    }
}
