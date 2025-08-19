package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.01XB, reason: invalid class name */
/* loaded from: classes.dex */
public final class C01XB {

    @SerializedName("guide_mall_info")
    public final C1026790ciY LIZ;

    @SerializedName("status_msg")
    public final String LIZIZ;

    @SerializedName("status_code")
    public final Integer LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C01XB)) {
            return false;
        }
        C01XB c01xb = (C01XB) obj;
        return Intrinsics.areEqual(this.LIZ, c01xb.LIZ) && Intrinsics.areEqual(this.LIZIZ, c01xb.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c01xb.LIZJ);
    }

    public final int hashCode() {
        C1026790ciY c1026790ciY = this.LIZ;
        int iHashCode = (c1026790ciY == null ? 0 : c1026790ciY.hashCode()) * 31;
        String str = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        Integer num = this.LIZJ;
        return iHashCode2 + (num != null ? num.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("GuideMallTabResponse(guideMallInfo=");
        sb.append(this.LIZ);
        sb.append(", statusMsg=");
        sb.append(this.LIZIZ);
        sb.append(", statusCode=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final C1026790ciY LIZ() {
        return this.LIZ;
    }

    public C01XB() {
        this(null, null, null);
    }

    public C01XB(C1026790ciY c1026790ciY, String str, Integer num) {
        this.LIZ = c1026790ciY;
        this.LIZIZ = str;
        this.LIZJ = num;
    }
}
