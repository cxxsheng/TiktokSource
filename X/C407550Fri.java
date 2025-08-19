package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Fri, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C407550Fri {

    @SerializedName("status_code")
    public final Integer LIZ;

    @SerializedName("status_msg")
    public final String LIZIZ;

    @SerializedName("share_info")
    public final C20589215ah LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C407550Fri)) {
            return false;
        }
        C407550Fri c407550Fri = (C407550Fri) obj;
        return Intrinsics.areEqual(this.LIZ, c407550Fri.LIZ) && Intrinsics.areEqual(this.LIZIZ, c407550Fri.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c407550Fri.LIZJ);
    }

    public final int hashCode() {
        Integer num = this.LIZ;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        String str = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        C20589215ah c20589215ah = this.LIZJ;
        return iHashCode2 + (c20589215ah != null ? c20589215ah.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ShareInfoResponseDTO(statusCode=");
        sb.append(this.LIZ);
        sb.append(", statusMsg=");
        sb.append(this.LIZIZ);
        sb.append(", shareInfo=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final C20589215ah LIZ() {
        return this.LIZJ;
    }

    public C407550Fri() {
        this(0, "", null);
    }

    public C407550Fri(Integer num, String str, C20589215ah c20589215ah) {
        this.LIZ = num;
        this.LIZIZ = str;
        this.LIZJ = c20589215ah;
    }
}
