package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0G0k, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C412790G0k {

    @SerializedName("identity_id")
    public final String LIZ;

    @SerializedName("group_list")
    public final List<String> LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C412790G0k)) {
            return false;
        }
        C412790G0k c412790G0k = (C412790G0k) obj;
        return Intrinsics.areEqual(this.LIZ, c412790G0k.LIZ) && Intrinsics.areEqual(this.LIZIZ, c412790G0k.LIZIZ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        List<String> list = this.LIZIZ;
        return iHashCode + (list != null ? list.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("IncentiveChatGroupListUpdateRequest(identityId=");
        sb.append(this.LIZ);
        sb.append(", groupList=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C412790G0k() {
        this(null, null);
    }

    public C412790G0k(String str, List<String> list) {
        this.LIZ = str;
        this.LIZIZ = list;
    }
}
