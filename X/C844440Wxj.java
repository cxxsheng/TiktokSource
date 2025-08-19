package X;

import com.bytedance.ies.ugc.aweme.classroom.outline.LoadState;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Wxj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C844440Wxj {
    public final LoadState LIZ;
    public final AbstractC844520Wxr LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C844440Wxj) {
            return CheckNpe.checkEqual(((C844440Wxj) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("CourseAndLessonLoadState:%s,%s", LIZ());
    }

    public C844440Wxj(LoadState loadState, AbstractC844520Wxr requestSourceType) {
        Intrinsics.checkNotNullParameter(loadState, "loadState");
        Intrinsics.checkNotNullParameter(requestSourceType, "requestSourceType");
        this.LIZ = loadState;
        this.LIZIZ = requestSourceType;
    }
}
