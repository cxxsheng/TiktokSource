package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.List;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0USy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C776930USy {
    public final long LIZ;
    public final List<String> LIZIZ;
    public final String LIZJ;

    public final Object[] LIZ() {
        return new Object[]{Long.valueOf(this.LIZ), this.LIZIZ, this.LIZJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C776930USy) {
            return CheckNpe.checkEqual(((C776930USy) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("LotteryNewDrawResult:%s,%s,%s", LIZ());
    }

    public C776930USy(long j, List<String> luckyUserIds, String extra) {
        Intrinsics.checkNotNullParameter(luckyUserIds, "luckyUserIds");
        Intrinsics.checkNotNullParameter(extra, "extra");
        this.LIZ = j;
        this.LIZIZ = luckyUserIds;
        this.LIZJ = extra;
    }
}
