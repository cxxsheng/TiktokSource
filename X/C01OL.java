package X;

import com.bytedance.android.shopping.order.dto.MotivateInfo;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.01OL, reason: invalid class name */
/* loaded from: classes.dex */
public final class C01OL {

    @SerializedName("status_code")
    public final Integer LIZ;

    @SerializedName("status_msg")
    public final String LIZIZ;

    @SerializedName("motivate_info")
    public final MotivateInfo LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C01OL)) {
            return false;
        }
        C01OL c01ol = (C01OL) obj;
        return Intrinsics.areEqual(this.LIZ, c01ol.LIZ) && Intrinsics.areEqual(this.LIZIZ, c01ol.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c01ol.LIZJ);
    }

    public final int hashCode() {
        Integer num = this.LIZ;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        String str = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        MotivateInfo motivateInfo = this.LIZJ;
        return iHashCode2 + (motivateInfo != null ? motivateInfo.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CommentPublishResponseDTO(statusCode=");
        sb.append(this.LIZ);
        sb.append(", statusMsg=");
        sb.append(this.LIZIZ);
        sb.append(", motivateInfo=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C01OL() {
        this(0, "", null);
    }

    public C01OL(Integer num, String str, MotivateInfo motivateInfo) {
        this.LIZ = num;
        this.LIZIZ = str;
        this.LIZJ = motivateInfo;
    }
}
