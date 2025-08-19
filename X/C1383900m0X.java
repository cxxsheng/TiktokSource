package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0m0X, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1383900m0X {
    public static final /* synthetic */ int LIZLLL = 0;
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
        if (obj instanceof C1383900m0X) {
            return CheckNpe.checkEqual(((C1383900m0X) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("FollowRequestStatusChangedModel:%s,%s,%s", LIZ());
    }

    public C1383900m0X(String fromUserId, String toUserId, int i) {
        Intrinsics.checkNotNullParameter(fromUserId, "fromUserId");
        Intrinsics.checkNotNullParameter(toUserId, "toUserId");
        this.LIZ = fromUserId;
        this.LIZIZ = toUserId;
        this.LIZJ = i;
    }
}
