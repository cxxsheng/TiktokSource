package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.01OV, reason: invalid class name */
/* loaded from: classes.dex */
public final class C01OV {

    @SerializedName("banners")
    public final List<Object> LIZ;

    @SerializedName("status_code")
    public final Integer LIZIZ;

    @SerializedName("status_msg")
    public final String LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C01OV)) {
            return false;
        }
        C01OV c01ov = (C01OV) obj;
        return Intrinsics.areEqual(this.LIZ, c01ov.LIZ) && Intrinsics.areEqual(this.LIZIZ, c01ov.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c01ov.LIZJ);
    }

    public final int hashCode() {
        List<Object> list = this.LIZ;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        Integer num = this.LIZIZ;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        String str = this.LIZJ;
        return iHashCode2 + (str != null ? str.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FollowerListBannerResponse(banners=");
        sb.append(this.LIZ);
        sb.append(", statusCode=");
        sb.append(this.LIZIZ);
        sb.append(", statusMsg=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<Object> LIZ() {
        return this.LIZ;
    }

    public final Integer LIZIZ() {
        return this.LIZIZ;
    }

    public C01OV() {
        this(null, null, null);
    }

    public C01OV(List<Object> list, Integer num, String str) {
        this.LIZ = list;
        this.LIZIZ = num;
        this.LIZJ = str;
    }
}
