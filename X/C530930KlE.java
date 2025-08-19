package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0KlE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C530930KlE {
    public final String LIZ;
    public final String LIZIZ;
    public final long LIZJ;
    public final long LIZLLL;
    public final boolean LJ;
    public final String LJFF;
    public final boolean LJI;
    public final long LJII;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, Long.valueOf(this.LIZJ), Long.valueOf(this.LIZLLL), Boolean.valueOf(this.LJ), this.LJFF, Boolean.valueOf(this.LJI), Long.valueOf(this.LJII)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C530930KlE) {
            return CheckNpe.checkEqual(((C530930KlE) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("CopyImageInfo:%s,%s,%s,%s,%s,%s,%s,%s", LIZ());
    }

    public C530930KlE(long j, long j2, long j3, String suffix, String path, String compressFailMsg, boolean z, boolean z2) {
        Intrinsics.checkNotNullParameter(suffix, "suffix");
        Intrinsics.checkNotNullParameter(path, "path");
        Intrinsics.checkNotNullParameter(compressFailMsg, "compressFailMsg");
        this.LIZ = suffix;
        this.LIZIZ = path;
        this.LIZJ = j;
        this.LIZLLL = j2;
        this.LJ = z;
        this.LJFF = compressFailMsg;
        this.LJI = z2;
        this.LJII = j3;
    }
}
