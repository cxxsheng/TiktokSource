package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.07m7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2002407m7 {

    @SerializedName("scene_list")
    public final List<C2002707mA> LIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C2002407m7) && Intrinsics.areEqual(this.LIZ, ((C2002407m7) obj).LIZ);
    }

    public final int hashCode() {
        List<C2002707mA> list = this.LIZ;
        if (list == null) {
            return 0;
        }
        return list.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("StopPlayerWhenPageStopWhiteListConfig(_list=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C2002407m7() {
        this(null);
    }

    public final List<C2002707mA> LIZ() {
        List<C2002707mA> listEmptyList = this.LIZ;
        if (listEmptyList == null) {
            listEmptyList = CollectionsKt__CollectionsKt.emptyList();
        }
        return CollectionsKt___CollectionsKt.filterNotNull(listEmptyList);
    }

    public C2002407m7(List<C2002707mA> list) {
        this.LIZ = list;
    }
}
