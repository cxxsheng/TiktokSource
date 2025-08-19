package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0PB5, reason: invalid class name */
/* loaded from: classes8.dex */
public final class C0PB5 {
    public final boolean LIZ;
    public final float LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;

    public final Object[] LIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ), Float.valueOf(this.LIZIZ), this.LIZJ, this.LIZLLL};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C0PB5) {
            return CheckNpe.checkEqual(((C0PB5) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("MiniPlayPlayerLayoutManager$SeiData:%s,%s,%s,%s", LIZ());
    }

    public C0PB5(String renderMode, float f, String wtnStreamId, boolean z) {
        Intrinsics.checkNotNullParameter(renderMode, "renderMode");
        Intrinsics.checkNotNullParameter(wtnStreamId, "wtnStreamId");
        this.LIZ = z;
        this.LIZIZ = f;
        this.LIZJ = renderMode;
        this.LIZLLL = wtnStreamId;
    }
}
