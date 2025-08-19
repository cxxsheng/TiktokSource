package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0UXZ, reason: invalid class name */
/* loaded from: classes13.dex */
public final class C0UXZ {

    @SerializedName("check_show")
    public final Boolean LIZ;

    @SerializedName("enter_from")
    public final List<C1111820evh> LIZIZ;

    public C0UXZ() {
        this(null, null, 3, null);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0UXZ)) {
            return false;
        }
        C0UXZ c0uxz = (C0UXZ) obj;
        return Intrinsics.areEqual(this.LIZ, c0uxz.LIZ) && Intrinsics.areEqual(this.LIZIZ, c0uxz.LIZIZ);
    }

    public final int hashCode() {
        Boolean bool = this.LIZ;
        int iHashCode = (bool == null ? 0 : bool.hashCode()) * 31;
        List<C1111820evh> list = this.LIZIZ;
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

    public final Boolean LIZ() {
        return this.LIZ;
    }

    public final List<C1111820evh> LIZIZ() {
        return this.LIZIZ;
    }

    public C0UXZ(Boolean bool, List<C1111820evh> list) {
        this.LIZ = bool;
        this.LIZIZ = list;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C0UXZ(Boolean bool, List list, int i, DefaultConstructorMarker defaultConstructorMarker) {
        bool = (i & 1) != 0 ? Boolean.TRUE : bool;
        if ((i & 2) != 0) {
            C783920UiJ.LIZ.getClass();
            list = C783920UiJ.LIZIZ;
        }
        this(bool, list);
    }
}
