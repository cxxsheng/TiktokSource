package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.15b5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20591615b5 {
    public final String LIZ;
    public final String LIZIZ;
    public final long LIZJ;
    public final String LIZLLL;
    public final String LJ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, Long.valueOf(this.LIZJ), this.LIZLLL, this.LJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C20591615b5) {
            return CheckNpe.checkEqual(((C20591615b5) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("AuctionOfferRecordItem:%s,%s,%s,%s,%s", LIZ());
    }

    public C20591615b5(String userName, String avatar, long j, String time, String status) {
        Intrinsics.checkNotNullParameter(userName, "userName");
        Intrinsics.checkNotNullParameter(avatar, "avatar");
        Intrinsics.checkNotNullParameter(time, "time");
        Intrinsics.checkNotNullParameter(status, "status");
        this.LIZ = userName;
        this.LIZIZ = avatar;
        this.LIZJ = j;
        this.LIZLLL = time;
        this.LJ = status;
    }
}
