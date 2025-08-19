package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bd0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C984910bd0 {
    public final long LIZ;
    public final long LIZIZ;
    public final long LIZJ;
    public final String LIZLLL;

    public final Object[] LIZ() {
        return new Object[]{Long.valueOf(this.LIZ), Long.valueOf(this.LIZIZ), Long.valueOf(this.LIZJ), this.LIZLLL};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C984910bd0) {
            return CheckNpe.checkEqual(((C984910bd0) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("OneTimeColorAnimationConfig:%s,%s,%s,%s", LIZ());
    }

    public C984910bd0(long j, String color) {
        Intrinsics.checkNotNullParameter(color, "color");
        this.LIZ = 300L;
        this.LIZIZ = j;
        this.LIZJ = 300L;
        this.LIZLLL = color;
    }
}
