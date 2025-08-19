package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0DX7, reason: invalid class name */
/* loaded from: classes53.dex */
public final class C0DX7 {
    public final String LIZ;
    public final long LIZIZ;
    public final long LIZJ;
    public final String LIZLLL;
    public final boolean LJ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, Long.valueOf(this.LIZIZ), Long.valueOf(this.LIZJ), this.LIZLLL, Boolean.valueOf(this.LJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C0DX7) {
            return CheckNpe.checkEqual(((C0DX7) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("CommentListRequestParam:%s,%s,%s,%s,%s", LIZ());
    }

    public C0DX7() {
        this(0L, 0L, "", "", false);
    }

    public C0DX7(long j, long j2, String productId, String entrance, boolean z) {
        Intrinsics.checkNotNullParameter(productId, "productId");
        Intrinsics.checkNotNullParameter(entrance, "entrance");
        this.LIZ = productId;
        this.LIZIZ = j;
        this.LIZJ = j2;
        this.LIZLLL = entrance;
        this.LJ = z;
    }
}
