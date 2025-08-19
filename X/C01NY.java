package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.01NY, reason: invalid class name */
/* loaded from: classes.dex */
public final class C01NY {

    @SerializedName("relative_msg_list")
    public final List<Long> LIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C01NY) && Intrinsics.areEqual(this.LIZ, ((C01NY) obj).LIZ);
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
        sb.append("FoldRelativeMsgListInfo(msgList=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C01NY() {
        this(null);
    }

    public C01NY(List<Long> list) {
        this.LIZ = list;
    }
}
