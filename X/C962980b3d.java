package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Map;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0b3d, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C962980b3d {
    public final Map<Integer, Integer> LIZ;
    public final int LIZIZ;
    public final int LIZJ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, Integer.valueOf(this.LIZIZ), Integer.valueOf(this.LIZJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C962980b3d) {
            return CheckNpe.checkEqual(((C962980b3d) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("CodeBlockLineNumberInfo:%s,%s,%s", LIZ());
    }

    public C962980b3d(Map<Integer, Integer> startToLineNumber, int i, int i2) {
        Intrinsics.checkNotNullParameter(startToLineNumber, "startToLineNumber");
        this.LIZ = startToLineNumber;
        this.LIZIZ = i;
        this.LIZJ = i2;
    }
}
