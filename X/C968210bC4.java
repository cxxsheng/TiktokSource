package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bC4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C968210bC4 {

    @SerializedName("user_basic_info")
    public final C968200bC3 LIZ;

    @SerializedName("user_tags_v2")
    public final List<C791010Utk> LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C968210bC4)) {
            return false;
        }
        C968210bC4 c968210bC4 = (C968210bC4) obj;
        return Intrinsics.areEqual(this.LIZ, c968210bC4.LIZ) && Intrinsics.areEqual(this.LIZIZ, c968210bC4.LIZIZ);
    }

    public final int hashCode() {
        C968200bC3 c968200bC3 = this.LIZ;
        int iHashCode = (c968200bC3 == null ? 0 : c968200bC3.hashCode()) * 31;
        List<C791010Utk> list = this.LIZIZ;
        return iHashCode + (list != null ? list.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("UserInfo(userBasicInfo=");
        sb.append(this.LIZ);
        sb.append(", userTagList=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final C968200bC3 LIZ() {
        return this.LIZ;
    }

    public final List<C791010Utk> LIZIZ() {
        return this.LIZIZ;
    }

    public C968210bC4() {
        this(null, null);
    }

    public C968210bC4(C968200bC3 c968200bC3, List<C791010Utk> list) {
        this.LIZ = c968200bC3;
        this.LIZIZ = list;
    }
}
