package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0zxN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C1920100zxN {
    public final boolean LIZ;
    public final String LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ), this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1920100zxN) {
            return CheckNpe.checkEqual(((C1920100zxN) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("AwemeAuthFragment$FollowBean:%s,%s", LIZ());
    }

    public C1920100zxN(boolean z, String desc) {
        Intrinsics.checkNotNullParameter(desc, "desc");
        this.LIZ = z;
        this.LIZIZ = desc;
    }
}
