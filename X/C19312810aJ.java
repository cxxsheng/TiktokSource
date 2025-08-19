package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.10aJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C19312810aJ {
    public final String LIZ;
    public final String LIZIZ;
    public final int LIZJ;
    public final String LIZLLL;
    public final int LJ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, Integer.valueOf(this.LIZJ), this.LIZLLL, Integer.valueOf(this.LJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C19312810aJ) {
            return CheckNpe.checkEqual(((C19312810aJ) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("FollowerStatusChangedModel:%s,%s,%s,%s,%s", LIZ());
    }

    public C19312810aJ(String userId, String secUserId, int i, int i2, int i3) {
        String followFrom;
        if ((i3 & 8) != 0) {
            followFrom = "";
        } else {
            followFrom = null;
        }
        i2 = (i3 & 16) != 0 ? -1 : i2;
        Intrinsics.checkNotNullParameter(userId, "userId");
        Intrinsics.checkNotNullParameter(secUserId, "secUserId");
        Intrinsics.checkNotNullParameter(followFrom, "followFrom");
        this.LIZ = userId;
        this.LIZIZ = secUserId;
        this.LIZJ = i;
        this.LIZLLL = followFrom;
        this.LJ = i2;
    }
}
