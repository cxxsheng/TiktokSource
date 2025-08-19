package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Jko, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C505190Jko {

    @SerializedName("msg_id")
    public final long LIZ;

    @SerializedName("conv_short_id")
    public final long LIZIZ;

    @SerializedName("conv_id")
    public final String LIZJ;

    @SerializedName("err_code")
    public final int LIZLLL;

    @SerializedName("on")
    public final List<Long> LJ;

    @SerializedName("off")
    public final List<Long> LJFF;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C505190Jko)) {
            return false;
        }
        C505190Jko c505190Jko = (C505190Jko) obj;
        return this.LIZ == c505190Jko.LIZ && this.LIZIZ == c505190Jko.LIZIZ && Intrinsics.areEqual(this.LIZJ, c505190Jko.LIZJ) && this.LIZLLL == c505190Jko.LIZLLL && Intrinsics.areEqual(this.LJ, c505190Jko.LJ) && Intrinsics.areEqual(this.LJFF, c505190Jko.LJFF);
    }

    public final int hashCode() {
        long j = this.LIZ;
        int i = ((int) (j ^ (j >>> 32))) * 31;
        long j2 = this.LIZIZ;
        int i2 = (i + ((int) ((j2 >>> 32) ^ j2))) * 31;
        String str = this.LIZJ;
        int iHashCode = (((i2 + (str == null ? 0 : str.hashCode())) * 31) + this.LIZLLL) * 31;
        List<Long> list = this.LJ;
        int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
        List<Long> list2 = this.LJFF;
        return iHashCode2 + (list2 != null ? list2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ReadSwitchStateListModel(msgId=");
        sb.append(this.LIZ);
        sb.append(", convShortId=");
        sb.append(this.LIZIZ);
        sb.append(", convId=");
        sb.append(this.LIZJ);
        sb.append(", errCode=");
        sb.append(this.LIZLLL);
        sb.append(", onSwitchList=");
        sb.append(this.LJ);
        sb.append(", offSwitchList=");
        sb.append(this.LJFF);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZJ;
    }

    public final int LIZIZ() {
        return this.LIZLLL;
    }

    public final long LIZJ() {
        return this.LIZ;
    }

    public final List<Long> LIZLLL() {
        return this.LJFF;
    }

    public final List<Long> LJ() {
        return this.LJ;
    }

    public C505190Jko(long j, long j2, String str, int i, List<Long> list, List<Long> list2) {
        this.LIZ = j;
        this.LIZIZ = j2;
        this.LIZJ = str;
        this.LIZLLL = i;
        this.LJ = list;
        this.LJFF = list2;
    }
}
