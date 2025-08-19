package X;

import com.ss.android.ugc.aweme.feed.pad.framework.VerticalScale;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Vr0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C814790Vr0 {
    public final C814810Vr2 LIZ;
    public final VerticalScale LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C814790Vr0) {
            return CheckNpe.checkEqual(((C814790Vr0) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("PadFeedBreakPointContent:%s,%s", LIZ());
    }

    public C814790Vr0(C814810Vr2 grid, VerticalScale verticalScale) {
        Intrinsics.checkNotNullParameter(grid, "grid");
        Intrinsics.checkNotNullParameter(verticalScale, "verticalScale");
        this.LIZ = grid;
        this.LIZIZ = verticalScale;
    }
}
