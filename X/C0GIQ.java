package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0GIQ, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C0GIQ {
    public final boolean LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;

    public final Object[] LIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ), this.LIZIZ, this.LIZJ, this.LIZLLL};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C0GIQ) {
            return CheckNpe.checkEqual(((C0GIQ) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("GenerateCoverResult:%s,%s,%s,%s", LIZ());
    }

    public C0GIQ(boolean z, String originPath, String draftPath, String noticePath) {
        Intrinsics.checkNotNullParameter(originPath, "originPath");
        Intrinsics.checkNotNullParameter(draftPath, "draftPath");
        Intrinsics.checkNotNullParameter(noticePath, "noticePath");
        this.LIZ = z;
        this.LIZIZ = originPath;
        this.LIZJ = draftPath;
        this.LIZLLL = noticePath;
    }
}
