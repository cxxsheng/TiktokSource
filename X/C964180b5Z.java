package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0b5Z, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C964180b5Z {

    @SerializedName("tools")
    public final List<C1018870cVm> LIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C964180b5Z) && Intrinsics.areEqual(this.LIZ, ((C964180b5Z) obj).LIZ);
    }

    public final int hashCode() {
        List<C1018870cVm> list = this.LIZ;
        if (list == null) {
            return 0;
        }
        return list.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ToolbarConfig(tools=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<C1018870cVm> LIZ() {
        return this.LIZ;
    }

    public C964180b5Z() {
        this(null);
    }

    public C964180b5Z(List<C1018870cVm> list) {
        this.LIZ = list;
    }
}
