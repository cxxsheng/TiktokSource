package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import com.ss.ugc.aweme.creative.ChapterDetail;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0zNf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1897960zNf {
    public final ChapterDetail LIZ;
    public boolean LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, Boolean.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1897960zNf) {
            return CheckNpe.checkEqual(((C1897960zNf) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ChapterItemBean:%s,%s", LIZ());
    }

    public C1897960zNf(ChapterDetail detail, boolean z) {
        Intrinsics.checkNotNullParameter(detail, "detail");
        this.LIZ = detail;
        this.LIZIZ = z;
    }
}
