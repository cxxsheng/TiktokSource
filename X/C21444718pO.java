package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.18pO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21444718pO {
    public final long LIZ;
    public final String LIZIZ;
    public final boolean LIZJ;
    public final long LIZLLL;
    public final long LJ;

    public final Object[] LIZ() {
        return new Object[]{Long.valueOf(this.LIZ), this.LIZIZ, Boolean.valueOf(this.LIZJ), Long.valueOf(this.LIZLLL), Long.valueOf(this.LJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C21444718pO) {
            return CheckNpe.checkEqual(((C21444718pO) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("UploadSpeedProbe$Result:%s,%s,%s,%s,%s", LIZ());
    }

    public C21444718pO(long j, long j2, String uploadContext, long j3, boolean z) {
        Intrinsics.checkNotNullParameter(uploadContext, "uploadContext");
        this.LIZ = j;
        this.LIZIZ = uploadContext;
        this.LIZJ = z;
        this.LIZLLL = j2;
        this.LJ = j3;
    }
}
