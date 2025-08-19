package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0b01, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C960740b01 {
    public C958800awt LIZ;
    public C958800awt LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C960740b01) {
            return CheckNpe.checkEqual(((C960740b01) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("CardFmpResult:%s,%s", LIZ());
    }

    public C960740b01(C958800awt sizeStable, C958800awt positionStable) {
        Intrinsics.checkNotNullParameter(sizeStable, "sizeStable");
        Intrinsics.checkNotNullParameter(positionStable, "positionStable");
        this.LIZ = sizeStable;
        this.LIZIZ = positionStable;
    }
}
