package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.07mF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2003207mF {

    @SerializedName("ids")
    public final List<String> LIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C2003207mF) && Intrinsics.areEqual(this.LIZ, ((C2003207mF) obj).LIZ);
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
        sb.append("SideBarEntranceOffline(ids=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<String> LIZ() {
        return this.LIZ;
    }

    public C2003207mF() {
        this(CollectionsKt__CollectionsKt.emptyList());
    }

    public C2003207mF(List<String> list) {
        this.LIZ = list;
    }
}
