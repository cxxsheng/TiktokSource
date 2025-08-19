package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.02ZZ, reason: invalid class name */
/* loaded from: classes.dex */
public final class C02ZZ {

    @SerializedName("activity_id")
    public final long LIZ;

    @SerializedName("start_time")
    public final long LIZIZ;

    @SerializedName("end_time")
    public final long LIZJ;

    @SerializedName("text")
    public final String LIZLLL;

    @SerializedName("url")
    public final UrlModel LJ;

    @SerializedName("text_style")
    public final C650702Za LJFF;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C02ZZ)) {
            return false;
        }
        C02ZZ c02zz = (C02ZZ) obj;
        return this.LIZ == c02zz.LIZ && this.LIZIZ == c02zz.LIZIZ && this.LIZJ == c02zz.LIZJ && Intrinsics.areEqual(this.LIZLLL, c02zz.LIZLLL) && Intrinsics.areEqual(this.LJ, c02zz.LJ) && Intrinsics.areEqual(this.LJFF, c02zz.LJFF);
    }

    public final int hashCode() {
        long j = this.LIZ;
        int i = ((int) (j ^ (j >>> 32))) * 31;
        long j2 = this.LIZIZ;
        long j3 = this.LIZJ;
        int i2 = (((i + ((int) (j2 ^ (j2 >>> 32)))) * 31) + ((int) ((j3 >>> 32) ^ j3))) * 31;
        String str = this.LIZLLL;
        int iHashCode = (i2 + (str == null ? 0 : str.hashCode())) * 31;
        UrlModel urlModel = this.LJ;
        int iHashCode2 = (iHashCode + (urlModel == null ? 0 : urlModel.hashCode())) * 31;
        C650702Za c650702Za = this.LJFF;
        return iHashCode2 + (c650702Za != null ? c650702Za.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("NearbyFeedTabResource(activityId=");
        sb.append(this.LIZ);
        sb.append(", startTime=");
        sb.append(this.LIZIZ);
        sb.append(", endTime=");
        sb.append(this.LIZJ);
        sb.append(", text=");
        sb.append(this.LIZLLL);
        sb.append(", url=");
        sb.append(this.LJ);
        sb.append(", textStruct=");
        sb.append(this.LJFF);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C02ZZ() {
        this(0L, 0L, 0L, "", null, null);
    }

    public C02ZZ(long j, long j2, long j3, String str, UrlModel urlModel, C650702Za c650702Za) {
        this.LIZ = j;
        this.LIZIZ = j2;
        this.LIZJ = j3;
        this.LIZLLL = str;
        this.LJ = urlModel;
        this.LJFF = c650702Za;
    }
}
