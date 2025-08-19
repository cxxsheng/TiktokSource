package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0UYn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C778380UYn {

    @SerializedName("bottom_bar")
    public C16HE LIZ;

    @SerializedName("right_more_items")
    public List<C0CYE> LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C778380UYn)) {
            return false;
        }
        C778380UYn c778380UYn = (C778380UYn) obj;
        return Intrinsics.areEqual(this.LIZ, c778380UYn.LIZ) && Intrinsics.areEqual(this.LIZIZ, c778380UYn.LIZIZ);
    }

    public final int hashCode() {
        C16HE c16he = this.LIZ;
        int iHashCode = (c16he == null ? 0 : c16he.hashCode()) * 31;
        List<C0CYE> list = this.LIZIZ;
        return iHashCode + (list != null ? list.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("BottomAndHeadInfo(bottomBar=");
        sb.append(this.LIZ);
        sb.append(", rightMoreItems=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final C16HE LIZ() {
        return this.LIZ;
    }

    public final List<C0CYE> LIZIZ() {
        return this.LIZIZ;
    }

    public C778380UYn() {
        this(null, null);
    }

    public C778380UYn(C16HE c16he, List<C0CYE> list) {
        this.LIZ = c16he;
        this.LIZIZ = list;
    }
}
