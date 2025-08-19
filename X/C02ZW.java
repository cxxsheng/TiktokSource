package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.02ZW, reason: invalid class name */
/* loaded from: classes.dex */
public final class C02ZW {

    @SerializedName("activity_id")
    public final long LIZ;

    @SerializedName("start_time")
    public final long LIZIZ;

    @SerializedName("end_time")
    public final long LIZJ;

    @SerializedName("url")
    public final UrlModel LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C02ZW)) {
            return false;
        }
        C02ZW c02zw = (C02ZW) obj;
        return this.LIZ == c02zw.LIZ && this.LIZIZ == c02zw.LIZIZ && this.LIZJ == c02zw.LIZJ && Intrinsics.areEqual(this.LIZLLL, c02zw.LIZLLL);
    }

    public final int hashCode() {
        long j = this.LIZ;
        int i = ((int) (j ^ (j >>> 32))) * 31;
        long j2 = this.LIZIZ;
        long j3 = this.LIZJ;
        int i2 = (((i + ((int) (j2 ^ (j2 >>> 32)))) * 31) + ((int) ((j3 >>> 32) ^ j3))) * 31;
        UrlModel urlModel = this.LIZLLL;
        return i2 + (urlModel == null ? 0 : urlModel.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("NearbyFeedBackgroundResource(activityId=");
        sb.append(this.LIZ);
        sb.append(", startTime=");
        sb.append(this.LIZIZ);
        sb.append(", endTime=");
        sb.append(this.LIZJ);
        sb.append(", url=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C02ZW() {
        this(0L, 0L, 0L, null);
    }

    public C02ZW(long j, long j2, long j3, UrlModel urlModel) {
        this.LIZ = j;
        this.LIZIZ = j2;
        this.LIZJ = j3;
        this.LIZLLL = urlModel;
    }
}
