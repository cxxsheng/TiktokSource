package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0IQX, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C0IQX {
    public final int LIZ;
    public final String LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C0IQX) {
            return CheckNpe.checkEqual(((C0IQX) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("WaterFile:%s,%s", LIZ());
    }

    public C0IQX(int i, String path) {
        Intrinsics.checkNotNullParameter(path, "path");
        this.LIZ = i;
        this.LIZIZ = path;
    }
}
