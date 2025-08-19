package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ayj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C959940ayj {

    @SerializedName("current_condition")
    public final String LIZ;

    @SerializedName("current_temperature")
    public final Integer LIZIZ;

    @SerializedName("high_temperature")
    public final Integer LIZJ;

    @SerializedName("low_temperature")
    public final Integer LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C959940ayj)) {
            return false;
        }
        C959940ayj c959940ayj = (C959940ayj) obj;
        return Intrinsics.areEqual(this.LIZ, c959940ayj.LIZ) && Intrinsics.areEqual(this.LIZIZ, c959940ayj.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c959940ayj.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c959940ayj.LIZLLL);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Integer num = this.LIZIZ;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (num2 == null ? 0 : num2.hashCode())) * 31;
        Integer num3 = this.LIZLLL;
        return iHashCode3 + (num3 != null ? num3.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Weather(currentCondition=");
        sb.append(this.LIZ);
        sb.append(", currentTemperature=");
        sb.append(this.LIZIZ);
        sb.append(", highTemperature=");
        sb.append(this.LIZJ);
        sb.append(", lowTemperature=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZ;
    }

    public final Integer LIZIZ() {
        return this.LIZIZ;
    }

    public final Integer LIZJ() {
        return this.LIZJ;
    }

    public final Integer LIZLLL() {
        return this.LIZLLL;
    }

    public C959940ayj() {
        this(null, null, null, null);
    }

    public C959940ayj(String str, Integer num, Integer num2, Integer num3) {
        this.LIZ = str;
        this.LIZIZ = num;
        this.LIZJ = num2;
        this.LIZLLL = num3;
    }
}
