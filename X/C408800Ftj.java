package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Ftj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C408800Ftj {

    @SerializedName("block_switch")
    public final int LIZ;

    @SerializedName("block_duration")
    public final long LIZIZ;

    @SerializedName("smart_block_type")
    public final List<String> LIZJ;

    @SerializedName("self_define_block_words")
    public final List<String> LIZLLL;

    @SerializedName("smart_block_switch")
    public final int LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C408800Ftj)) {
            return false;
        }
        C408800Ftj c408800Ftj = (C408800Ftj) obj;
        return this.LIZ == c408800Ftj.LIZ && this.LIZIZ == c408800Ftj.LIZIZ && Intrinsics.areEqual(this.LIZJ, c408800Ftj.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c408800Ftj.LIZLLL) && this.LJ == c408800Ftj.LJ;
    }

    public final int hashCode() {
        int i = this.LIZ * 31;
        long j = this.LIZIZ;
        int i2 = (i + ((int) (j ^ (j >>> 32)))) * 31;
        List<String> list = this.LIZJ;
        int iHashCode = (i2 + (list == null ? 0 : list.hashCode())) * 31;
        List<String> list2 = this.LIZLLL;
        return ((iHashCode + (list2 != null ? list2.hashCode() : 0)) * 31) + this.LJ;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ChatBlockRequestBody(globalSwitch=");
        sb.append(this.LIZ);
        sb.append(", duration=");
        sb.append(this.LIZIZ);
        sb.append(", smartTypes=");
        sb.append(this.LIZJ);
        sb.append(", words=");
        sb.append(this.LIZLLL);
        sb.append(", smartBlockSwitch=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C408800Ftj() {
        this(0, 0L, null, null, 0);
    }

    public C408800Ftj(int i, long j, List<String> list, List<String> list2, int i2) {
        this.LIZ = i;
        this.LIZIZ = j;
        this.LIZJ = list;
        this.LIZLLL = list2;
        this.LJ = i2;
    }
}
