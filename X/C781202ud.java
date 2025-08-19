package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.02ud, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class C781202ud {

    @SerializedName("data_params")
    public final List<C979350bU2> LIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C781202ud) && Intrinsics.areEqual(this.LIZ, ((C781202ud) obj).LIZ);
    }

    public final int hashCode() {
        List<C979350bU2> list = this.LIZ;
        if (list == null) {
            return 0;
        }
        return list.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TaskDataConfig(dataParams=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<C979350bU2> LIZ() {
        return this.LIZ;
    }

    public C781202ud() {
        this(null);
    }

    public C781202ud(List<C979350bU2> list) {
        this.LIZ = list;
    }
}
