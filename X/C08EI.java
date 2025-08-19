package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.08EI, reason: invalid class name */
/* loaded from: classes45.dex */
public final class C08EI {

    @SerializedName("page_list")
    public final List<C779002uH> LIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C08EI) && Intrinsics.areEqual(this.LIZ, ((C08EI) obj).LIZ);
    }

    public final int hashCode() {
        List<C779002uH> list = this.LIZ;
        if (list == null) {
            return 0;
        }
        return list.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("GuideData(pageList=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<C779002uH> LIZ() {
        return this.LIZ;
    }

    public C08EI() {
        this(null);
    }

    public C08EI(List<C779002uH> list) {
        this.LIZ = list;
    }
}
