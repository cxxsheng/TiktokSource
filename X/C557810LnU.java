package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.R;
import kotlin.Triple;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0LnU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C557810LnU {

    @SerializedName("key")
    public final int LIZ;

    @SerializedName("name")
    public final String LIZIZ;

    @SerializedName("value")
    public final String LIZJ;

    @SerializedName("tag")
    public final Integer LIZLLL;

    @SerializedName("bubble_notice")
    public final String LJ;

    @SerializedName("bubble_notice_jump_schema")
    public final String LJFF;

    @SerializedName("bubble_notice_interval_days")
    public final Integer LJI;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C557810LnU)) {
            return false;
        }
        C557810LnU c557810LnU = (C557810LnU) obj;
        return this.LIZ == c557810LnU.LIZ && Intrinsics.areEqual(this.LIZIZ, c557810LnU.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c557810LnU.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c557810LnU.LIZLLL) && Intrinsics.areEqual(this.LJ, c557810LnU.LJ) && Intrinsics.areEqual(this.LJFF, c557810LnU.LJFF) && Intrinsics.areEqual(this.LJI, c557810LnU.LJI);
    }

    public final int hashCode() {
        int i = this.LIZ * 31;
        String str = this.LIZIZ;
        int iHashCode = (i + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LIZJ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        Integer num = this.LIZLLL;
        int iHashCode3 = (iHashCode2 + (num == null ? 0 : num.hashCode())) * 31;
        String str3 = this.LJ;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.LJFF;
        int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        Integer num2 = this.LJI;
        return iHashCode5 + (num2 != null ? num2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ConsultingModeStatisticItem(key=");
        sb.append(this.LIZ);
        sb.append(", name=");
        sb.append(this.LIZIZ);
        sb.append(", value=");
        sb.append(this.LIZJ);
        sb.append(", tag=");
        sb.append(this.LIZLLL);
        sb.append(", bubbleNotice=");
        sb.append(this.LJ);
        sb.append(", bubbleSchema=");
        sb.append(this.LJFF);
        sb.append(", bubbleShowIntervalDays=");
        sb.append(this.LJI);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZIZ() {
        return this.LJ;
    }

    public final String LIZJ() {
        return this.LJFF;
    }

    public final Integer LIZLLL() {
        return this.LJI;
    }

    public final int LJ() {
        return this.LIZ;
    }

    public final String LJFF() {
        return this.LIZIZ;
    }

    public final Integer LJI() {
        return this.LIZLLL;
    }

    public final String LJIIIIZZ() {
        return this.LIZJ;
    }

    public C557810LnU() {
        this(0, null, null, null, null, null, null);
    }

    public final Integer LIZ() {
        Integer num = this.LIZLLL;
        if (num != null) {
            if (num.intValue() == 2) {
                return Integer.valueOf(R.drawable.__res_0x7f082d5c);
            }
            if (num.intValue() == 3) {
                return Integer.valueOf(R.drawable.__res_0x7f08300a);
            }
            if (num.intValue() == 4) {
                return Integer.valueOf(R.drawable.__res_0x7f082b93);
            }
            return null;
        }
        return null;
    }

    public final Triple<Integer, Integer, Integer> LJII() {
        Integer num = this.LIZLLL;
        Integer numValueOf = Integer.valueOf(R.color.__res_0x7f060136);
        Integer numValueOf2 = Integer.valueOf(R.color.__res_0x7f060180);
        if (num != null) {
            if (num.intValue() == 1) {
                return new Triple<>(Integer.valueOf(R.string.__res_0x7f113ed9), numValueOf2, numValueOf);
            }
            if (num.intValue() == 2) {
                return new Triple<>(Integer.valueOf(R.string.__res_0x7f113eda), numValueOf2, numValueOf);
            }
            if (num.intValue() == 3) {
                return new Triple<>(Integer.valueOf(R.string.__res_0x7f113ed7), Integer.valueOf(R.color.__res_0x7f060015), Integer.valueOf(R.color.__res_0x7f0600fe));
            }
            if (num.intValue() == 4) {
                return new Triple<>(Integer.valueOf(R.string.__res_0x7f113ed8), Integer.valueOf(R.color.__res_0x7f060153), Integer.valueOf(R.color.__res_0x7f06012c));
            }
            return null;
        }
        return null;
    }

    public C557810LnU(int i, String str, String str2, Integer num, String str3, String str4, Integer num2) {
        this.LIZ = i;
        this.LIZIZ = str;
        this.LIZJ = str2;
        this.LIZLLL = num;
        this.LJ = str3;
        this.LJFF = str4;
        this.LJI = num2;
    }
}
