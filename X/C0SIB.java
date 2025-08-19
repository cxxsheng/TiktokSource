package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0SIB, reason: invalid class name */
/* loaded from: classes10.dex */
public final class C0SIB {
    public final float LIZ;
    public final C0SGY LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{Float.valueOf(this.LIZ), this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C0SIB) {
            return CheckNpe.checkEqual(((C0SIB) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("VolumeInfo:%s,%s", LIZ());
    }

    public C0SIB(float f, C0SGY bizExtra) {
        Intrinsics.checkNotNullParameter(bizExtra, "bizExtra");
        this.LIZ = f;
        this.LIZIZ = bizExtra;
    }
}
