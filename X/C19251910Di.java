package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.10Di, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C19251910Di {

    @SerializedName("skylight_type")
    public final Integer LIZ;

    @SerializedName("hybrid_skylight_schema")
    public final String LIZIZ;

    @SerializedName("native_skylight_type")
    public final String LIZJ;

    @SerializedName("skylight_width")
    public final Integer LIZLLL;

    @SerializedName("skylight_height")
    public final Integer LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C19251910Di)) {
            return false;
        }
        C19251910Di c19251910Di = (C19251910Di) obj;
        return Intrinsics.areEqual(this.LIZ, c19251910Di.LIZ) && Intrinsics.areEqual(this.LIZIZ, c19251910Di.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c19251910Di.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c19251910Di.LIZLLL) && Intrinsics.areEqual(this.LJ, c19251910Di.LJ);
    }

    public final int hashCode() {
        Integer num = this.LIZ;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        String str = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Integer num2 = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (num2 == null ? 0 : num2.hashCode())) * 31;
        Integer num3 = this.LJ;
        return iHashCode4 + (num3 != null ? num3.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PadFullFeedSkyLightConfig(skyLightProviderType=");
        sb.append(this.LIZ);
        sb.append(", hybridSchema=");
        sb.append(this.LIZIZ);
        sb.append(", nativeType=");
        sb.append(this.LIZJ);
        sb.append(", skylightWidth=");
        sb.append(this.LIZLLL);
        sb.append(", skylightHeight=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZIZ;
    }

    public final String LIZIZ() {
        return this.LIZJ;
    }

    public final Integer LIZJ() {
        return this.LIZ;
    }

    public final Integer LIZLLL() {
        return this.LJ;
    }

    public final Integer LJ() {
        return this.LIZLLL;
    }

    public C19251910Di() {
        this(null, null, null, null, null);
    }

    public C19251910Di(Integer num, String str, String str2, Integer num2, Integer num3) {
        this.LIZ = num;
        this.LIZIZ = str;
        this.LIZJ = str2;
        this.LIZLLL = num2;
        this.LJ = num3;
    }
}
