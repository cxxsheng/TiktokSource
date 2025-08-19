package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import com.ss.ugc.aweme.ImageUrlStruct;
import java.util.List;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Ft0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C408350Ft0 {
    public final int LIZ;
    public final int LIZIZ;
    public final List<ImageUrlStruct> LIZJ;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ), this.LIZJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C408350Ft0) {
            return CheckNpe.checkEqual(((C408350Ft0) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("EffectInfo:%s,%s,%s", LIZ());
    }

    public C408350Ft0(int i, int i2, List<ImageUrlStruct> covers) {
        Intrinsics.checkNotNullParameter(covers, "covers");
        this.LIZ = i;
        this.LIZIZ = i2;
        this.LIZJ = covers;
    }
}
