package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.16Q5, reason: invalid class name */
/* loaded from: classes38.dex */
public final class C16Q5 {
    public final String LIZ;
    public final String LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C16Q5) {
            return CheckNpe.checkEqual(((C16Q5) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("CJCallState:%s,%s", LIZ());
    }

    public C16Q5(String cjError, String cjDuration) {
        Intrinsics.checkNotNullParameter(cjError, "cjError");
        Intrinsics.checkNotNullParameter(cjDuration, "cjDuration");
        this.LIZ = cjError;
        this.LIZIZ = cjDuration;
    }
}
