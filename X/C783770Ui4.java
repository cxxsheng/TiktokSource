package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Ui4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C783770Ui4 {
    public final String LIZ;
    public final long LIZIZ;
    public final float LIZJ;
    public final int LIZLLL;
    public final int LJ;
    public final boolean LJFF;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, Long.valueOf(this.LIZIZ), Float.valueOf(this.LIZJ), Integer.valueOf(this.LIZLLL), Integer.valueOf(this.LJ), Boolean.valueOf(this.LJFF)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C783770Ui4) {
            return CheckNpe.checkEqual(((C783770Ui4) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("FrameItemV2:%s,%s,%s,%s,%s,%s", LIZ());
    }

    public C783770Ui4(float f, int i, int i2, long j, String path, boolean z) {
        Intrinsics.checkNotNullParameter(path, "path");
        this.LIZ = path;
        this.LIZIZ = j;
        this.LIZJ = f;
        this.LIZLLL = i;
        this.LJ = i2;
        this.LJFF = z;
    }
}
