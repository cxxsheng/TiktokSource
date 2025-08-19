package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0CXj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C319440CXj {

    @SerializedName("menu_item_list")
    public List<C1726380uuv> LIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C319440CXj) && Intrinsics.areEqual(this.LIZ, ((C319440CXj) obj).LIZ);
    }

    public final int hashCode() {
        List<C1726380uuv> list = this.LIZ;
        if (list == null) {
            return 0;
        }
        return list.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MenuItemBody(menuItemList=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C319440CXj() {
        this(null);
    }

    public C319440CXj(List<C1726380uuv> list) {
        this.LIZ = list;
    }
}
