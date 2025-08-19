package X;

import android.graphics.Matrix;
import android.graphics.Path;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0lo4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1376170lo4 {
    public final Path LIZ;
    public final Matrix LIZIZ;

    public C1376170lo4() {
        this(0);
    }

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1376170lo4) {
            return CheckNpe.checkEqual(((C1376170lo4) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("PathSelectRegion:%s,%s", LIZ());
    }

    public /* synthetic */ C1376170lo4(int i) {
        this(new Matrix(), new Path());
    }

    public C1376170lo4(Matrix matrix, Path path) {
        Intrinsics.checkNotNullParameter(path, "path");
        Intrinsics.checkNotNullParameter(matrix, "matrix");
        this.LIZ = path;
        this.LIZIZ = matrix;
    }
}
