package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.01MH, reason: invalid class name */
/* loaded from: classes.dex */
public final class C01MH {

    @SerializedName("rich_module_column_limit")
    public final Integer LIZ;

    @SerializedName("grid_list_module_column_limit")
    public final Integer LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C01MH)) {
            return false;
        }
        C01MH c01mh = (C01MH) obj;
        return Intrinsics.areEqual(this.LIZ, c01mh.LIZ) && Intrinsics.areEqual(this.LIZIZ, c01mh.LIZIZ);
    }

    public final int hashCode() {
        Integer num = this.LIZ;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        Integer num2 = this.LIZIZ;
        return iHashCode + (num2 != null ? num2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SideBarConfig(richModuleColumnLimit=");
        sb.append(this.LIZ);
        sb.append(", gridListModuleColumnLimit=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C01MH() {
        this(3, 3);
    }

    public C01MH(Integer num, Integer num2) {
        this.LIZ = num;
        this.LIZIZ = num2;
    }
}
