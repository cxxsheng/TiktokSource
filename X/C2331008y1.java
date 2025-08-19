package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.08y1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2331008y1 {
    public final C2331108y2 LIZ;
    public final C2331108y2 LIZIZ;
    public final boolean LIZJ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, Boolean.valueOf(this.LIZJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C2331008y1) {
            return CheckNpe.checkEqual(((C2331008y1) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("OPhysicalChangeRecord:%s,%s,%s", LIZ());
    }

    public C2331008y1(C2331108y2 start, C2331108y2 end, boolean z) {
        Intrinsics.checkNotNullParameter(start, "start");
        Intrinsics.checkNotNullParameter(end, "end");
        this.LIZ = start;
        this.LIZIZ = end;
        this.LIZJ = z;
    }
}
