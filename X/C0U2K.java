package X;

import com.ss.android.ugc.aweme.tools.infini.core.preview.ScaleFrom;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0U2K, reason: invalid class name */
/* loaded from: classes11.dex */
public final class C0U2K {
    public final boolean LIZ;
    public final float LIZIZ;
    public final float LIZJ;
    public final ScaleFrom LIZLLL;

    public final Object[] LIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ), Float.valueOf(this.LIZIZ), Float.valueOf(this.LIZJ), this.LIZLLL};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C0U2K) {
            return CheckNpe.checkEqual(((C0U2K) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("PreviewScaleUpdateParams:%s,%s,%s,%s", LIZ());
    }

    public C0U2K(boolean z, float f, float f2, ScaleFrom from) {
        Intrinsics.checkNotNullParameter(from, "from");
        this.LIZ = z;
        this.LIZIZ = f;
        this.LIZJ = f2;
        this.LIZLLL = from;
    }
}
