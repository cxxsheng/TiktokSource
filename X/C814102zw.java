package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.02zw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class C814102zw {

    @SerializedName("remove_wechat_entrance")
    public final Integer LIZ;

    @SerializedName("remove_share_group_create_type")
    public final List<Integer> LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C814102zw)) {
            return false;
        }
        C814102zw c814102zw = (C814102zw) obj;
        return Intrinsics.areEqual(this.LIZ, c814102zw.LIZ) && Intrinsics.areEqual(this.LIZIZ, c814102zw.LIZIZ);
    }

    public final int hashCode() {
        Integer num = this.LIZ;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        List<Integer> list = this.LIZIZ;
        return iHashCode + (list != null ? list.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RemoveConfig(wechatRecall=");
        sb.append(this.LIZ);
        sb.append(", list=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<Integer> LIZ() {
        return this.LIZIZ;
    }

    public C814102zw() {
        this(null, null);
    }

    public C814102zw(Integer num, List<Integer> list) {
        this.LIZ = num;
        this.LIZIZ = list;
    }
}
