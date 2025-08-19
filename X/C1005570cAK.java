package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0cAK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1005570cAK {

    @SerializedName("log_id")
    public final String LIZ;

    @SerializedName("notice_type")
    public final int LIZIZ;

    @SerializedName("biz_id")
    public final int LIZJ;

    @SerializedName("received_time")
    public long LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1005570cAK)) {
            return false;
        }
        C1005570cAK c1005570cAK = (C1005570cAK) obj;
        return Intrinsics.areEqual(this.LIZ, c1005570cAK.LIZ) && this.LIZIZ == c1005570cAK.LIZIZ && this.LIZJ == c1005570cAK.LIZJ && this.LIZLLL == c1005570cAK.LIZLLL;
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (((((str == null ? 0 : str.hashCode()) * 31) + this.LIZIZ) * 31) + this.LIZJ) * 31;
        long j = this.LIZLLL;
        return iHashCode + ((int) (j ^ (j >>> 32)));
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SimpleMessage(logId=");
        sb.append(this.LIZ);
        sb.append(", noticeType=");
        sb.append(this.LIZIZ);
        sb.append(", bizId=");
        sb.append(this.LIZJ);
        sb.append(", receivedTime=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final int LIZ() {
        return this.LIZJ;
    }

    public final String LIZIZ() {
        return this.LIZ;
    }

    public final int LIZJ() {
        return this.LIZIZ;
    }

    public final long LIZLLL() {
        return this.LIZLLL;
    }

    public C1005570cAK() {
        this(null, -1, -1, 0L);
    }

    public C1005570cAK(String str, int i, int i2, long j) {
        this.LIZ = str;
        this.LIZIZ = i;
        this.LIZJ = i2;
        this.LIZLLL = j;
    }
}
