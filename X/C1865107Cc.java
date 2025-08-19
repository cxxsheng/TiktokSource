package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.07Cc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1865107Cc {
    public final boolean LIZ;
    public final String LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ), this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1865107Cc) {
            return CheckNpe.checkEqual(((C1865107Cc) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ToolbarDisableController$ToolbarStatus:%s,%s", LIZ());
    }

    public C1865107Cc(boolean z, String prompt) {
        Intrinsics.checkNotNullParameter(prompt, "prompt");
        this.LIZ = z;
        this.LIZIZ = prompt;
    }
}
