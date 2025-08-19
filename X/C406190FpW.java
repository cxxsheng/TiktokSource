package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0FpW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C406190FpW {

    @SerializedName("timestamp")
    public final Long LIZ;

    @SerializedName("rendering")
    public final Integer LIZIZ;

    @SerializedName("chest_position")
    public final String LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C406190FpW)) {
            return false;
        }
        C406190FpW c406190FpW = (C406190FpW) obj;
        return Intrinsics.areEqual(this.LIZ, c406190FpW.LIZ) && Intrinsics.areEqual(this.LIZIZ, c406190FpW.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c406190FpW.LIZJ);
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
        sb.append("HamletSeiModel(timestamp=");
        sb.append(this.LIZ);
        sb.append(", rendering=");
        sb.append(this.LIZIZ);
        sb.append(", chestPosition=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZJ;
    }

    public final Integer LIZIZ() {
        return this.LIZIZ;
    }

    public final Long LIZJ() {
        return this.LIZ;
    }

    public C406190FpW() {
        this(null, null, null);
    }

    public C406190FpW(Long l, Integer num, String str) {
        this.LIZ = l;
        this.LIZIZ = num;
        this.LIZJ = str;
    }
}
