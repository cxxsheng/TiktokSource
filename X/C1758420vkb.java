package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0vkb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1758420vkb extends AbstractC1758430vkc {
    public final boolean LIZ;
    public final Throwable LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ), this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1758420vkb) {
            return CheckNpe.checkEqual(((C1758420vkb) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("NoticeResultState$Error:%s,%s", LIZ());
    }

    public C1758420vkb(Throwable throwable, boolean z) {
        Intrinsics.checkNotNullParameter(throwable, "throwable");
        this.LIZ = z;
        this.LIZIZ = throwable;
    }
}
