package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0RvC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C715470RvC {
    public final String LIZ;
    public final long LIZIZ;
    public final long LIZJ;
    public final int LIZLLL;
    public final int LJ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, Long.valueOf(this.LIZIZ), Long.valueOf(this.LIZJ), Integer.valueOf(this.LIZLLL), Integer.valueOf(this.LJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C715470RvC) {
            return CheckNpe.checkEqual(((C715470RvC) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("RecommendFrameSourceInfo:%s,%s,%s,%s,%s", LIZ());
    }

    public /* synthetic */ C715470RvC(String str, long j, long j2) {
        this(str, j, j2, 0, 0);
    }

    public C715470RvC(String path, long j, long j2, int i, int i2) {
        Intrinsics.checkNotNullParameter(path, "path");
        this.LIZ = path;
        this.LIZIZ = j;
        this.LIZJ = j2;
        this.LIZLLL = i;
        this.LJ = i2;
    }
}
