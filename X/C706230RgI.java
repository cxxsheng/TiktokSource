package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import com.ss.android.vesdk.VETouchPointer;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0RgI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C706230RgI {
    public final VETouchPointer LIZ;
    public final int LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, Integer.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C706230RgI) {
            return CheckNpe.checkEqual(((C706230RgI) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("VETouchPointerWrapper:%s,%s", LIZ());
    }

    public C706230RgI(VETouchPointer touchPointer, int i) {
        Intrinsics.checkNotNullParameter(touchPointer, "touchPointer");
        this.LIZ = touchPointer;
        this.LIZIZ = i;
    }
}
