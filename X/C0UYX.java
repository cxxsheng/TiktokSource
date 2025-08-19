package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0UYX, reason: invalid class name */
/* loaded from: classes13.dex */
public final class C0UYX {

    @SerializedName("id")
    public List<Long> LIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C0UYX) && Intrinsics.areEqual(this.LIZ, ((C0UYX) obj).LIZ);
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
        sb.append("Ids(idList=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<Long> LIZ() {
        return this.LIZ;
    }

    public C0UYX() {
        this(null);
    }

    public final void LIZIZ(List<Long> list) {
        this.LIZ = list;
    }

    public C0UYX(List<Long> list) {
        this.LIZ = list;
    }
}
