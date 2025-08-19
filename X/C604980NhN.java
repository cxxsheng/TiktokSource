package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0NhN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C604980NhN {

    @SerializedName("client_tag_list_map")
    public String LIZ;

    @SerializedName("is_not_need_change_detail_url")
    public Integer LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C604980NhN)) {
            return false;
        }
        C604980NhN c604980NhN = (C604980NhN) obj;
        return Intrinsics.areEqual(this.LIZ, c604980NhN.LIZ) && Intrinsics.areEqual(this.LIZIZ, c604980NhN.LIZIZ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Integer num = this.LIZIZ;
        return iHashCode + (num != null ? num.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ExtendInfo(clientTagListMap=");
        sb.append(this.LIZ);
        sb.append(", isNotNeedChangeDetailUrl=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Integer LIZ() {
        return this.LIZIZ;
    }

    public C604980NhN() {
        this(null, 0);
    }

    public C604980NhN(String str, Integer num) {
        this.LIZ = str;
        this.LIZIZ = num;
    }
}
