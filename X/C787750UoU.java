package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0UoU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C787750UoU {

    @SerializedName("enable")
    public final boolean LIZ;

    @SerializedName("enable_Ads")
    public final boolean LIZIZ;

    @SerializedName("black_type_list")
    public final Integer[] LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C787750UoU)) {
            return false;
        }
        C787750UoU c787750UoU = (C787750UoU) obj;
        return this.LIZ == c787750UoU.LIZ && this.LIZIZ == c787750UoU.LIZIZ && Intrinsics.areEqual(this.LIZJ, c787750UoU.LIZJ);
    }

    public final int hashCode() {
        return ((((this.LIZ ? 1231 : 1237) * 31) + (this.LIZIZ ? 1231 : 1237)) * 31) + Arrays.hashCode(this.LIZJ);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Config(enable=");
        sb.append(this.LIZ);
        sb.append(", enableAds=");
        sb.append(this.LIZIZ);
        sb.append(", blackTypeList=");
        sb.append(Arrays.toString(this.LIZJ));
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Integer[] LIZ() {
        return this.LIZJ;
    }

    public final boolean LIZIZ() {
        return this.LIZ;
    }

    public final boolean LIZJ() {
        return this.LIZIZ;
    }

    public C787750UoU() {
        this(false, false, new Integer[0]);
    }

    public C787750UoU(boolean z, boolean z2, Integer[] blackTypeList) {
        Intrinsics.checkNotNullParameter(blackTypeList, "blackTypeList");
        this.LIZ = z;
        this.LIZIZ = z2;
        this.LIZJ = blackTypeList;
    }
}
