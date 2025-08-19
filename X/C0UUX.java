package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0UUX, reason: invalid class name */
/* loaded from: classes13.dex */
public final class C0UUX {

    @SerializedName("message_info_list")
    public final List<C1723290upw> LIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C0UUX) && Intrinsics.areEqual(this.LIZ, ((C0UUX) obj).LIZ);
    }

    public final int hashCode() {
        List<C1723290upw> list = this.LIZ;
        if (list == null) {
            return 0;
        }
        return list.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TotalMessageInfo(messageInfoList=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<C1723290upw> LIZ() {
        return this.LIZ;
    }

    public C0UUX() {
        this(null);
    }

    public C0UUX(List<C1723290upw> list) {
        this.LIZ = list;
    }
}
