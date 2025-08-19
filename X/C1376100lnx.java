package X;

import android.graphics.Matrix;
import android.graphics.Path;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0lnx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1376100lnx {
    public final Matrix LIZ;
    public final List<Path> LIZIZ;

    public C1376100lnx() {
        this(0);
    }

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1376100lnx) {
            return CheckNpe.checkEqual(((C1376100lnx) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("AigcEraseComposeRegion:%s,%s", LIZ());
    }

    public /* synthetic */ C1376100lnx(int i) {
        this(new Matrix(), new ArrayList());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C1376100lnx(Matrix matrix, List<? extends Path> paths) {
        Intrinsics.checkNotNullParameter(matrix, "matrix");
        Intrinsics.checkNotNullParameter(paths, "paths");
        this.LIZ = matrix;
        this.LIZIZ = paths;
    }
}
