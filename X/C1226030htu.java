package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0htu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1226030htu {

    @SerializedName("colors")
    public final List<String> LIZ;

    @SerializedName("locations")
    public final List<Float> LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1226030htu)) {
            return false;
        }
        C1226030htu c1226030htu = (C1226030htu) obj;
        return Intrinsics.areEqual(this.LIZ, c1226030htu.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1226030htu.LIZIZ);
    }

    public final int hashCode() {
        List<String> list = this.LIZ;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        List<Float> list2 = this.LIZIZ;
        return iHashCode + (list2 != null ? list2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("UIInfoData(colors=");
        sb.append(this.LIZ);
        sb.append(", locations=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<String> LIZ() {
        return this.LIZ;
    }

    public final List<Float> LIZIZ() {
        return this.LIZIZ;
    }

    public C1226030htu() {
        this(CollectionsKt__CollectionsKt.emptyList(), CollectionsKt__CollectionsKt.emptyList());
    }

    public C1226030htu(List<String> list, List<Float> list2) {
        this.LIZ = list;
        this.LIZIZ = list2;
    }
}
