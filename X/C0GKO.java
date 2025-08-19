package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0GKO, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C0GKO {
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final int LIZLLL;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ, Integer.valueOf(this.LIZLLL)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C0GKO) {
            return CheckNpe.checkEqual(((C0GKO) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("AILoraPostProcessParams:%s,%s,%s,%s", LIZ());
    }

    public C0GKO(String originalImagePath, String resultImagePath, String effectExtra, int i) {
        Intrinsics.checkNotNullParameter(originalImagePath, "originalImagePath");
        Intrinsics.checkNotNullParameter(resultImagePath, "resultImagePath");
        Intrinsics.checkNotNullParameter(effectExtra, "effectExtra");
        this.LIZ = originalImagePath;
        this.LIZIZ = resultImagePath;
        this.LIZJ = effectExtra;
        this.LIZLLL = i;
    }
}
