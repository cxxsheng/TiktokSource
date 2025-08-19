package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0e7L, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1080600e7L {
    public final String LIZ;
    public final String LIZIZ;
    public final int LIZJ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, Integer.valueOf(this.LIZJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1080600e7L) {
            return CheckNpe.checkEqual(((C1080600e7L) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("SchoolServiceImpl$SchoolDetailMsg:%s,%s,%s", LIZ());
    }

    public C1080600e7L(String schoolId, String schoolName, int i) {
        Intrinsics.checkNotNullParameter(schoolId, "schoolId");
        Intrinsics.checkNotNullParameter(schoolName, "schoolName");
        this.LIZ = schoolId;
        this.LIZIZ = schoolName;
        this.LIZJ = i;
    }
}
