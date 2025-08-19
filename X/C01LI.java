package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.01LI, reason: invalid class name */
/* loaded from: classes.dex */
public final class C01LI {

    @SerializedName("product_categorys")
    public final List<Object> LIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C01LI) && Intrinsics.areEqual(this.LIZ, ((C01LI) obj).LIZ);
    }

    public final int hashCode() {
        List<Object> list = this.LIZ;
        if (list == null) {
            return 0;
        }
        return list.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ProductCategoryResponse(productCategorys=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<Object> LIZ() {
        return this.LIZ;
    }

    public C01LI() {
        this(null);
    }

    public C01LI(List<Object> list) {
        this.LIZ = list;
    }
}
