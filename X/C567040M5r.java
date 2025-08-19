package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.R;
import com.xiaomi.mipush.sdk.Constants;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0M5r, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C567040M5r {

    @SerializedName("over_size_tips_for_android")
    public final String LIZ;

    @SerializedName("duration")
    public final long LIZIZ;

    @SerializedName("file_size")
    public final long LIZJ;

    @SerializedName("min_duration")
    public final long LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C567040M5r)) {
            return false;
        }
        C567040M5r c567040M5r = (C567040M5r) obj;
        return Intrinsics.areEqual(this.LIZ, c567040M5r.LIZ) && this.LIZIZ == c567040M5r.LIZIZ && this.LIZJ == c567040M5r.LIZJ && this.LIZLLL == c567040M5r.LIZLLL;
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = str == null ? 0 : str.hashCode();
        long j = this.LIZIZ;
        int i = ((iHashCode * 31) + ((int) (j ^ (j >>> 32)))) * 31;
        long j2 = this.LIZJ;
        int i2 = (i + ((int) (j2 ^ (j2 >>> 32)))) * 31;
        long j3 = this.LIZLLL;
        return i2 + ((int) (j3 ^ (j3 >>> 32)));
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("VideoSizeLimit(overSizeTips=");
        sb.append(this.LIZ);
        sb.append(", duration=");
        sb.append(this.LIZIZ);
        sb.append(", fileSize=");
        sb.append(this.LIZJ);
        sb.append(", minDuration=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final long LIZ() {
        return this.LIZIZ;
    }

    public final long LIZIZ() {
        return this.LIZJ;
    }

    public final String LIZJ() {
        return this.LIZ;
    }

    public C567040M5r() {
        this(C0FEA.LIZ(R.string.__res_0x7f11428a), Constants.ASSEMBLE_PUSH_NETWORK_INTERVAL, 314572800L, 1000L);
    }

    public C567040M5r(String str, long j, long j2, long j3) {
        this.LIZ = str;
        this.LIZIZ = j;
        this.LIZJ = j2;
        this.LIZLLL = j3;
    }
}
