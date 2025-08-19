package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.14Pu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes37.dex */
public final class C20303514Pu {
    public static final /* synthetic */ int LIZLLL = 0;

    @SerializedName("rit")
    public final int LIZ;

    @SerializedName("ad_coin_award_task_value")
    public final String LIZIZ;

    @SerializedName("pigeonNum")
    public final long LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C20303514Pu)) {
            return false;
        }
        C20303514Pu c20303514Pu = (C20303514Pu) obj;
        return this.LIZ == c20303514Pu.LIZ && Intrinsics.areEqual(this.LIZIZ, c20303514Pu.LIZIZ) && this.LIZJ == c20303514Pu.LIZJ;
    }

    public final int hashCode() {
        int i = this.LIZ * 31;
        String str = this.LIZIZ;
        int iHashCode = str == null ? 0 : str.hashCode();
        long j = this.LIZJ;
        return ((i + iHashCode) * 31) + ((int) (j ^ (j >>> 32)));
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LogExtra(rit=");
        sb.append(this.LIZ);
        sb.append(", adCoinAwardTaskKey=");
        sb.append(this.LIZIZ);
        sb.append(", pigeonNum=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZIZ;
    }

    public final long LIZIZ() {
        return this.LIZJ;
    }

    public final int LIZJ() {
        return this.LIZ;
    }

    public C20303514Pu() {
        this(0, null, 0L);
    }

    public C20303514Pu(int i, String str, long j) {
        this.LIZ = i;
        this.LIZIZ = str;
        this.LIZJ = j;
    }
}
