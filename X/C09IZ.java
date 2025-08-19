package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.ugc.aweme.SeriesStructV2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.09IZ, reason: invalid class name */
/* loaded from: classes45.dex */
public final class C09IZ {

    @SerializedName("author_id")
    public final String LIZ;

    @SerializedName("author_name")
    public final String LIZIZ;

    @SerializedName("series_info")
    public final SeriesStructV2 LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C09IZ)) {
            return false;
        }
        C09IZ c09iz = (C09IZ) obj;
        return Intrinsics.areEqual(this.LIZ, c09iz.LIZ) && Intrinsics.areEqual(this.LIZIZ, c09iz.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c09iz.LIZJ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        SeriesStructV2 seriesStructV2 = this.LIZJ;
        return iHashCode2 + (seriesStructV2 != null ? seriesStructV2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("EntSeriesInfoStruct(authorId=");
        sb.append(this.LIZ);
        sb.append(", authorName=");
        sb.append(this.LIZIZ);
        sb.append(", seriesInfo=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final SeriesStructV2 LIZ() {
        return this.LIZJ;
    }

    public C09IZ() {
        this(null, null, null);
    }

    public C09IZ(String str) {
        this(str, null, null);
    }

    public C09IZ(String str, String str2) {
        this(str, str2, null);
    }

    public C09IZ(String str, String str2, SeriesStructV2 seriesStructV2) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = seriesStructV2;
    }
}
