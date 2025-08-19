package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.17xm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21241917xm {
    public final long LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final long LIZLLL;
    public long LJ;

    public final Object[] LIZ() {
        return new Object[]{Long.valueOf(this.LIZ), this.LIZIZ, this.LIZJ, Long.valueOf(this.LIZLLL), Long.valueOf(this.LJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C21241917xm) {
            return CheckNpe.checkEqual(((C21241917xm) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("GiftInfo:%s,%s,%s,%s,%s", LIZ());
    }

    public C21241917xm(long j, long j2, String giftName, String giftIconUrl) {
        Intrinsics.checkNotNullParameter(giftName, "giftName");
        Intrinsics.checkNotNullParameter(giftIconUrl, "giftIconUrl");
        this.LIZ = j;
        this.LIZIZ = giftName;
        this.LIZJ = giftIconUrl;
        this.LIZLLL = j2;
        this.LJ = 0L;
    }
}
