package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.01PX, reason: invalid class name */
/* loaded from: classes.dex */
public final class C01PX {

    @SerializedName("offset_info")
    public final List<C20050713Qo> LIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C01PX) && Intrinsics.areEqual(this.LIZ, ((C01PX) obj).LIZ);
    }

    public final int hashCode() {
        List<C20050713Qo> list = this.LIZ;
        if (list == null) {
            return 0;
        }
        return list.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PosOffsetInfoList(offsetInfo=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<C20050713Qo> LIZ() {
        return this.LIZ;
    }

    public C01PX() {
        this(null);
    }

    public C01PX(List<C20050713Qo> list) {
        this.LIZ = list;
    }
}
