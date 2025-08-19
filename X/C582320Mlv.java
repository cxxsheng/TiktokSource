package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Mlv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C582320Mlv {

    @SerializedName("first_native_total_count")
    public final Integer LIZ;

    @SerializedName("first_native_preload_success_count")
    public final Integer LIZIZ;

    @SerializedName("first_native_preload_xml_count")
    public final Integer LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C582320Mlv)) {
            return false;
        }
        C582320Mlv c582320Mlv = (C582320Mlv) obj;
        return Intrinsics.areEqual(this.LIZ, c582320Mlv.LIZ) && Intrinsics.areEqual(this.LIZIZ, c582320Mlv.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c582320Mlv.LIZJ);
    }

    public final int hashCode() {
        Integer num = this.LIZ;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        Integer num2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (num2 == null ? 0 : num2.hashCode())) * 31;
        Integer num3 = this.LIZJ;
        return iHashCode2 + (num3 != null ? num3.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PreloadNativeBean(totalCount=");
        sb.append(this.LIZ);
        sb.append(", successCount=");
        sb.append(this.LIZIZ);
        sb.append(", xmlPreloadCount=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Integer LIZ() {
        return this.LIZIZ;
    }

    public final Integer LIZIZ() {
        return this.LIZ;
    }

    public final Integer LIZJ() {
        return this.LIZJ;
    }

    public C582320Mlv() {
        this(null, null, null);
    }

    public C582320Mlv(Integer num, Integer num2, Integer num3) {
        this.LIZ = num;
        this.LIZIZ = num2;
        this.LIZJ = num3;
    }
}
