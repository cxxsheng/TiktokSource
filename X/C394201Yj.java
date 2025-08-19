package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.01Yj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C394201Yj {

    @SerializedName("tab_list")
    public final List<C19658011ot> LIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C394201Yj) && Intrinsics.areEqual(this.LIZ, ((C394201Yj) obj).LIZ);
    }

    public final int hashCode() {
        List<C19658011ot> list = this.LIZ;
        if (list == null) {
            return 0;
        }
        return list.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("GameNavInfoList(tabList=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<C19658011ot> LIZ() {
        return this.LIZ;
    }

    public C394201Yj() {
        this(null);
    }

    public C394201Yj(List<C19658011ot> list) {
        this.LIZ = list;
    }
}
