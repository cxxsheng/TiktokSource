package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.07mI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2003507mI {

    @SerializedName("color_list")
    public final List<String> LIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C2003507mI) && Intrinsics.areEqual(this.LIZ, ((C2003507mI) obj).LIZ);
    }

    public final int hashCode() {
        List<String> list = this.LIZ;
        if (list == null) {
            return 0;
        }
        return list.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ColorList(colors=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<String> LIZ() {
        return this.LIZ;
    }

    public C2003507mI() {
        this(CollectionsKt__CollectionsKt.emptyList());
    }

    public C2003507mI(List<String> list) {
        this.LIZ = list;
    }
}
