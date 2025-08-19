package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Fsi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C408170Fsi {

    @SerializedName("conv_short_id")
    public final Long LIZ;

    @SerializedName("conv_type")
    public final Integer LIZIZ;

    @SerializedName("conv_id")
    public final String LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C408170Fsi)) {
            return false;
        }
        C408170Fsi c408170Fsi = (C408170Fsi) obj;
        return Intrinsics.areEqual(this.LIZ, c408170Fsi.LIZ) && Intrinsics.areEqual(this.LIZIZ, c408170Fsi.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c408170Fsi.LIZJ);
    }

    public final int hashCode() {
        Long l = this.LIZ;
        int iHashCode = (l == null ? 0 : l.hashCode()) * 31;
        Integer num = this.LIZIZ;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        String str = this.LIZJ;
        return iHashCode2 + (str != null ? str.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ConvInfo(convShortId=");
        sb.append(this.LIZ);
        sb.append(", convType=");
        sb.append(this.LIZIZ);
        sb.append(", convId=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C408170Fsi(Long l, Integer num, String str) {
        this.LIZ = l;
        this.LIZIZ = num;
        this.LIZJ = str;
    }
}
