package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0UV8, reason: invalid class name */
/* loaded from: classes13.dex */
public final class C0UV8 {
    public final String LIZ;
    public final List<C775790UOo> LIZIZ;
    public final List<String> LIZJ;
    public final List<String> LIZLLL;
    public final String LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0UV8)) {
            return false;
        }
        C0UV8 c0uv8 = (C0UV8) obj;
        return Intrinsics.areEqual(this.LIZ, c0uv8.LIZ) && Intrinsics.areEqual(this.LIZIZ, c0uv8.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c0uv8.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c0uv8.LIZLLL) && Intrinsics.areEqual(this.LJ, c0uv8.LJ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (((((((str == null ? 0 : str.hashCode()) * 31) + this.LIZIZ.hashCode()) * 31) + this.LIZJ.hashCode()) * 31) + this.LIZLLL.hashCode()) * 31;
        String str2 = this.LJ;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DonationReportData(contentType=");
        sb.append(this.LIZ);
        sb.append(", timeSlices=");
        sb.append(this.LIZIZ);
        sb.append(", videoIds=");
        sb.append(this.LIZJ);
        sb.append(", authorIds=");
        sb.append(this.LIZLLL);
        sb.append(", donationId=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C0UV8(String str, List timeSlices, String str2, List videoIds, List authorIds) {
        Intrinsics.checkNotNullParameter(timeSlices, "timeSlices");
        Intrinsics.checkNotNullParameter(videoIds, "videoIds");
        Intrinsics.checkNotNullParameter(authorIds, "authorIds");
        this.LIZ = str;
        this.LIZIZ = timeSlices;
        this.LIZJ = videoIds;
        this.LIZLLL = authorIds;
        this.LJ = str2;
    }
}
