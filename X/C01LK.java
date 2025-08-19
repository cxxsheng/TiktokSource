package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.01LK, reason: invalid class name */
/* loaded from: classes.dex */
public final class C01LK {

    @SerializedName("completed_chat_id_list")
    public final List<Long> LIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C01LK) && Intrinsics.areEqual(this.LIZ, ((C01LK) obj).LIZ);
    }

    public final int hashCode() {
        List<Long> list = this.LIZ;
        if (list == null) {
            return 0;
        }
        return list.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("IncentiveTaskExtra(completedChatIdList=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<Long> LIZ() {
        return this.LIZ;
    }

    public C01LK() {
        this(null);
    }

    public C01LK(List<Long> list) {
        this.LIZ = list;
    }
}
