package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.18Su, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21330518Su {
    public final boolean LIZ;
    public final int LIZIZ;
    public final int LIZJ;
    public final String LIZLLL;
    public final String LJ;

    public final Object[] LIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ), Integer.valueOf(this.LIZJ), this.LIZLLL, this.LJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C21330518Su) {
            return CheckNpe.checkEqual(((C21330518Su) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("SplashAdInterceptResult:%s,%s,%s,%s,%s", LIZ());
    }

    public C21330518Su() {
        this(0, 0, "", "", false);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C21330518Su(int i, int i2, String interceptMsg) {
        this(i, i2, interceptMsg, interceptMsg, true);
        Intrinsics.checkNotNullParameter(interceptMsg, "interceptMsg");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C21330518Su(int i, String interceptReason, String interceptMsg) {
        this(i, 0, interceptReason, interceptMsg, true);
        Intrinsics.checkNotNullParameter(interceptReason, "interceptReason");
        Intrinsics.checkNotNullParameter(interceptMsg, "interceptMsg");
    }

    public C21330518Su(int i, int i2, String interceptReason, String interceptMsg, boolean z) {
        Intrinsics.checkNotNullParameter(interceptReason, "interceptReason");
        Intrinsics.checkNotNullParameter(interceptMsg, "interceptMsg");
        this.LIZ = z;
        this.LIZIZ = i;
        this.LIZJ = i2;
        this.LIZLLL = interceptReason;
        this.LJ = interceptMsg;
    }
}
