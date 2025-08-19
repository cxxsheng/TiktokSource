package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0AQ8, reason: invalid class name */
/* loaded from: classes51.dex */
public final class C0AQ8 {
    public final String LIZ;
    public final String LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C0AQ8) {
            return CheckNpe.checkEqual(((C0AQ8) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ECWindowInnerFlowCommentElementVO$ECCommentVO:%s,%s", LIZ());
    }

    public C0AQ8(String authorAvatar, String comment) {
        Intrinsics.checkNotNullParameter(authorAvatar, "authorAvatar");
        Intrinsics.checkNotNullParameter(comment, "comment");
        this.LIZ = authorAvatar;
        this.LIZIZ = comment;
    }
}
