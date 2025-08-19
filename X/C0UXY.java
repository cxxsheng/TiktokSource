package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0UXY, reason: invalid class name */
/* loaded from: classes13.dex */
public final class C0UXY {

    @SerializedName("check_show")
    public final Boolean LIZ;

    @SerializedName("enter_from")
    public final List<Object> LIZIZ;

    public C0UXY() {
        this(null, null, 3, null);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0UXY)) {
            return false;
        }
        C0UXY c0uxy = (C0UXY) obj;
        return Intrinsics.areEqual(this.LIZ, c0uxy.LIZ) && Intrinsics.areEqual(this.LIZIZ, c0uxy.LIZIZ);
    }

    public final int hashCode() {
        Boolean bool = this.LIZ;
        int iHashCode = (bool == null ? 0 : bool.hashCode()) * 31;
        List<Object> list = this.LIZIZ;
        return iHashCode + (list != null ? list.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PreloadConf(checkShow=");
        sb.append(this.LIZ);
        sb.append(", enterFrom=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C0UXY(Boolean bool, List<Object> list) {
        this.LIZ = bool;
        this.LIZIZ = list;
    }

    public C0UXY(Boolean bool, List list, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? Boolean.TRUE : bool, (i & 2) != 0 ? C783970UiO.LIZ : list);
    }
}
