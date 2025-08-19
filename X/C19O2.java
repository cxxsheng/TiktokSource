package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.19O2, reason: invalid class name */
/* loaded from: classes40.dex */
public final class C19O2 {

    @SerializedName("rit")
    public final int LIZ;

    @SerializedName("rt")
    public final int LIZIZ;

    @SerializedName("ad_count")
    public final int LIZJ;

    @SerializedName("pre_send_cnt")
    public final int LIZLLL;

    @SerializedName("channel_id")
    public final long LJ;

    @SerializedName("creator_id")
    public final String LJFF;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C19O2)) {
            return false;
        }
        C19O2 c19o2 = (C19O2) obj;
        return this.LIZ == c19o2.LIZ && this.LIZIZ == c19o2.LIZIZ && this.LIZJ == c19o2.LIZJ && this.LIZLLL == c19o2.LIZLLL && this.LJ == c19o2.LJ && Intrinsics.areEqual(this.LJFF, c19o2.LJFF);
    }

    public final int hashCode() {
        int i = ((((((this.LIZ * 31) + this.LIZIZ) * 31) + this.LIZJ) * 31) + this.LIZLLL) * 31;
        long j = this.LJ;
        int i2 = (i + ((int) (j ^ (j >>> 32)))) * 31;
        String str = this.LJFF;
        return i2 + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DrawApiAdInfo(rit=");
        sb.append(this.LIZ);
        sb.append(", rt=");
        sb.append(this.LIZIZ);
        sb.append(", adCount=");
        sb.append(this.LIZJ);
        sb.append(", preSendCount=");
        sb.append(this.LIZLLL);
        sb.append(", channelId=");
        sb.append(this.LJ);
        sb.append(", creatorId=");
        sb.append(this.LJFF);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C19O2() {
        this(28069, 0, 4, 0, 94349566656L, "");
    }

    public C19O2(int i, int i2, int i3, int i4, long j, String str) {
        this.LIZ = i;
        this.LIZIZ = i2;
        this.LIZJ = i3;
        this.LIZLLL = i4;
        this.LJ = j;
        this.LJFF = str;
    }
}
