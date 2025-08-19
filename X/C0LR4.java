package X;

import com.bytedance.dux.window.bean.BreakPointUpdate;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0LR4, reason: invalid class name */
/* loaded from: classes6.dex */
public final class C0LR4 {
    public final BreakPointUpdate LIZ;
    public final int LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, Integer.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C0LR4) {
            return CheckNpe.checkEqual(((C0LR4) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("WindowSizeWithState:%s,%s", LIZ());
    }

    public C0LR4(BreakPointUpdate windowSizeWithPageSize, int i) {
        Intrinsics.checkNotNullParameter(windowSizeWithPageSize, "windowSizeWithPageSize");
        this.LIZ = windowSizeWithPageSize;
        this.LIZIZ = i;
    }
}
