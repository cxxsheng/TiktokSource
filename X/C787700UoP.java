package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0UoP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C787700UoP {

    @SerializedName("first_show_in_days")
    public final long LIZ;

    @SerializedName("show_interval")
    public final long LIZIZ;

    @SerializedName("user_active_level")
    public final Integer[] LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C787700UoP)) {
            return false;
        }
        C787700UoP c787700UoP = (C787700UoP) obj;
        return this.LIZ == c787700UoP.LIZ && this.LIZIZ == c787700UoP.LIZIZ && Intrinsics.areEqual(this.LIZJ, c787700UoP.LIZJ);
    }

    public final int hashCode() {
        long j = this.LIZ;
        int i = ((int) (j ^ (j >>> 32))) * 31;
        long j2 = this.LIZIZ;
        int i2 = (i + ((int) ((j2 >>> 32) ^ j2))) * 31;
        Integer[] numArr = this.LIZJ;
        return i2 + (numArr == null ? 0 : Arrays.hashCode(numArr));
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("OpenPushPopupWindowSettingData(firstShowInDays=");
        sb.append(this.LIZ);
        sb.append(", showInterval=");
        sb.append(this.LIZIZ);
        sb.append(", userActiveLevel=");
        sb.append(Arrays.toString(this.LIZJ));
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final long LIZ() {
        return this.LIZ;
    }

    public final long LIZIZ() {
        return this.LIZIZ;
    }

    public final Integer[] LIZJ() {
        return this.LIZJ;
    }

    public C787700UoP() {
        this(1L, 12L, new Integer[]{3, 4});
    }

    public C787700UoP(long j, long j2, Integer[] numArr) {
        this.LIZ = j;
        this.LIZIZ = j2;
        this.LIZJ = numArr;
    }
}
